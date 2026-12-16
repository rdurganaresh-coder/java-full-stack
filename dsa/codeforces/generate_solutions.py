import argparse
import ast
import contextlib
import ctypes
import json
import os
import re
import subprocess
import sys
import time
import traceback
from pathlib import Path
import requests
from bs4 import BeautifulSoup
from ollama import chat

# Paths
DOCS_DIR = Path(__file__).resolve().parent
PROJECT_DIR = Path(r"D:\rdurganaresh-coder_Github\java-full-stack\dsa\codeforces")
INPUT_FILE = DOCS_DIR / "all_problems.md"
# <category>/<problem>/java and python; each category also gets README, EASY/MEDIUM/HARD and _logs
BASE_PACKAGE = "codeforces"
SOLUTIONS_DIR = PROJECT_DIR / "src" / "main" / "java" / BASE_PACKAGE
TEST_DIR = PROJECT_DIR / "src" / "test"
OLD_MD_DIR = DOCS_DIR / "mdfiles"  # earlier output, reused when present
MODEL = "qwen2.5-coder:7b"
MAX_APPROACHES = 3  # best solution first, then other genuinely different ones
DRY_RUN_LIMIT = 10  # only the first 10 problems; set to None to process everything

# Codeforces tags -> topic folder; the first match wins
TOPICS = [
    ("trees", {"trees"}),
    ("graphs", {"graphs", "dfs and similar", "shortest paths", "dsu"}),
    ("dp", {"dp"}),
    ("binary_search", {"binary search", "ternary search"}),
    ("two_pointers", {"two pointers"}),
    ("data_structures", {"data structures"}),
    ("strings", {"strings", "string suffix structures", "hashing"}),
    ("math_bits", {"math", "number theory", "combinatorics", "bitmasks", "geometry"}),
    ("arrays", {"greedy", "sortings", "implementation", "constructive algorithms", "brute force"}),
]
SAMPLE_RE = re.compile(r"\*\*Example \d+ Input:\*\*\n```text\n(.*?)\n```\n\n\*\*Example \d+ Output:\*\*\n```text\n(.*?)\n```", re.S)


@contextlib.contextmanager
def keep_awake():
    """Prevent the system from sleeping or locking the display while running."""
    proc = None
    try:
        if os.name == "nt":
            # ES_CONTINUOUS | ES_SYSTEM_REQUIRED | ES_DISPLAY_REQUIRED
            ctypes.windll.kernel32.SetThreadExecutionState(0x80000000 | 0x00000001 | 0x00000002)
        elif sys.platform == "darwin":
            # Prevent display and idle sleep on macOS
            proc = subprocess.Popen(["caffeinate", "-di", "-w", str(os.getpid())])
        elif sys.platform.startswith("linux"):
            # Best-effort inhibitor for GNOME/systemd environments
            proc = subprocess.Popen(
                [
                    "systemd-inhibit",
                    "--what=idle:sleep",
                    "--who=CodeforcesGenerator",
                    "--why=Generating solutions",
                    "sleep",
                    "infinity",
                ],
                stdout=subprocess.DEVNULL,
                stderr=subprocess.DEVNULL,
            )
    except Exception as e:
        print(f"Warning: Could not enable sleep/lock prevention ({e})")

    try:
        yield
    finally:
        if os.name == "nt":
            # Reset to normal execution state (ES_CONTINUOUS)
            ctypes.windll.kernel32.SetThreadExecutionState(0x80000000)
        elif proc is not None:
            proc.terminate()


def make_slug(text: str) -> str:
    slug = re.sub(r'[\\/*?:"<>|]', "", text).strip()
    return re.sub(r"\s+", "_", slug)[:60]


def make_java_class_name(idx: int, pad_width: int, code: str, title: str) -> str:
    """Create a valid, unique Java class identifier like CF_0001_4A_Watermelon."""
    clean_code = re.sub(r"[^A-Za-z0-9]", "", code)
    clean_title = re.sub(r"[^A-Za-z0-9]+", "_", title).strip("_")[:45]
    return f"CF_{idx:0{pad_width}d}_{clean_code}_{clean_title}"


def parse_codeforces_problems(md_path: Path) -> list[dict]:
    """Parse Codeforces table rows from all_problems.md."""
    if not md_path.exists():
        raise FileNotFoundError(f"Input file not found: {md_path}")

    raw_lines = md_path.read_text(encoding="utf-8").splitlines()
    problems = []

    row_with_idx = re.compile(
        r"^\|\s*(\d+)\s*\|\s*([A-Za-z0-9]+)\s*\|\s*\[([^\]]+)\]\((https?://[^)]+)\)\s*\|\s*([^|]*)\|"
    )
    row_no_idx = re.compile(
        r"^\|\s*([A-Za-z0-9]+)\s*\|\s*\[([^\]]+)\]\((https?://[^)]+)\)\s*\|\s*([^|]*)\|"
    )

    for line in raw_lines:
        s = line.strip()
        m1 = row_with_idx.match(s)
        if m1:
            seq_idx, code, title, url, rest = m1.groups()
            rating_match = re.search(r"\b(\d{3,4})\b", rest)
            problems.append({
                "seq": int(seq_idx),
                "code": code.strip(),
                "title": title.strip(),
                "url": url.strip(),
                "rating": int(rating_match.group(1)) if rating_match else None,
            })
            continue

        m2 = row_no_idx.match(s)
        if m2:
            code, title, url, rest = m2.groups()
            rating_match = re.search(r"\b(\d{3,4})\b", rest)
            problems.append({
                "seq": len(problems) + 1,
                "code": code.strip(),
                "title": title.strip(),
                "url": url.strip(),
                "rating": int(rating_match.group(1)) if rating_match else None,
            })

    return problems


def clean_cf_math(text: str) -> str:
    """Convert Codeforces $$$...$$$ MathJax delimiters into GitHub Markdown $...$."""
    text = re.sub(r"\$\$\$(.+?)\$\$\$", r"$\1$", text)
    return text.strip()


def pre_text(pre) -> str:
    """Sample text with line breaks kept (Codeforces uses <br> or one <div> per line)."""
    lines = pre.find_all("div")
    if lines:
        return "\n".join(d.get_text() for d in lines).strip()
    for br in pre.find_all("br"):
        br.replace_with("\n")
    return pre.get_text().strip()


def fetch_statement_and_tags(session: requests.Session, url: str) -> tuple[str, list[str]]:
    """Extract the Markdown statement (with samples) and the problem's tags."""
    try:
        resp = session.get(url, timeout=15)
        if resp.status_code != 200:
            return "", []
        soup = BeautifulSoup(resp.text, "html.parser")
        stmt = soup.select_one("div.problem-statement")
        if not stmt:
            return "", []

        md_parts = []
        tags = [t.get_text(strip=True) for t in soup.select("span.tag-box")]

        # 1. Time & Memory Limits
        time_lim = stmt.select_one("div.header div.time-limit")
        mem_lim = stmt.select_one("div.header div.memory-limit")
        limits = []
        if time_lim:
            limits.append(time_lim.get_text(" ", strip=True).replace("time limit per test", "**Time Limit:**"))
        if mem_lim:
            limits.append(mem_lim.get_text(" ", strip=True).replace("memory limit per test", "**Memory Limit:**"))
        if limits:
            md_parts.append(" | ".join(limits))

        # 2. Main Problem Description
        header_div = stmt.select_one("div.header")
        if header_div:
            desc_div = header_div.find_next_sibling("div")
            if desc_div and not desc_div.get("class"):
                paragraphs = [clean_cf_math(p.get_text(" ", strip=True)) for p in desc_div.find_all(["p", "li"])]
                if paragraphs:
                    md_parts.append("### Problem Statement\n\n" + "\n\n".join(paragraphs))

        # 3. Input Specification
        inp_div = stmt.select_one("div.input-specification")
        if inp_div:
            paragraphs = [clean_cf_math(p.get_text(" ", strip=True)) for p in inp_div.find_all(["p", "li"])]
            if paragraphs:
                md_parts.append("### Input\n\n" + "\n\n".join(paragraphs))

        # 4. Output Specification
        out_div = stmt.select_one("div.output-specification")
        if out_div:
            paragraphs = [clean_cf_math(p.get_text(" ", strip=True)) for p in out_div.find_all(["p", "li"])]
            if paragraphs:
                md_parts.append("### Output\n\n" + "\n\n".join(paragraphs))

        # 5. Examples (Sample Inputs & Outputs)
        sample_div = stmt.select_one("div.sample-tests")
        if sample_div:
            inputs = sample_div.select("div.input pre")
            outputs = sample_div.select("div.output pre")
            if inputs and outputs:
                ex_lines = ["### Examples\n"]
                for i, (in_pre, out_pre) in enumerate(zip(inputs, outputs), start=1):
                    in_txt, out_txt = pre_text(in_pre), pre_text(out_pre)
                    ex_lines.append(
                        f"**Example {i} Input:**\n```text\n{in_txt}\n```\n\n"
                        f"**Example {i} Output:**\n```text\n{out_txt}\n```"
                    )
                md_parts.append("\n\n".join(ex_lines))

        # 6. Note
        note_div = stmt.select_one("div.note")
        if note_div:
            paragraphs = [clean_cf_math(p.get_text(" ", strip=True)) for p in note_div.find_all(["p", "li"])]
            if paragraphs:
                md_parts.append("### Note\n\n" + "\n\n".join(paragraphs))

        return "\n\n".join(md_parts), tags
    except Exception:
        return "", []


def build_prompt(prob: dict, statement_md: str) -> str:
    rating_str = str(prob["rating"]) if prob["rating"] else "Unrated"
    stmt_context = f"\n{statement_md}\n" if statement_md else "\n(Standard Codeforces problem.)\n"
    return f"""You are an expert competitive programmer. Write the editorial and optimal solutions for Codeforces problem "{prob['code']} - {prob['title']}" (Rating: {rating_str}).
{stmt_context}
Give up to {MAX_APPROACHES} genuinely DIFFERENT approaches. Approach 1 must be the optimal one. Add another only if it uses a different algorithm or data structure, is correct, and fits the constraints. Never repeat the same solution with renamed variables. If there is only one sensible approach, give one.

CRITICAL REQUIREMENT: EVERY approach needs BOTH a complete Python 3 solution (` ```python `) AND a complete Java solution (` ```java `). Do NOT repeat the problem statement.

In every Java solution:
- The class is `public class Main`, with all logic inside `public static void solve()` reading from `System.in` and printing to `System.out`.
- Include the imports and `main`, which calls `solve()`.
- Do NOT use `System.exit(0)`.

Every Python solution must run as a script: read standard input and call its own entry function.

Use this exact Markdown structure for each approach, numbering them 1, 2, 3:

### Approach 1: <short name>
- **Core Idea**: ...
- **Edge Cases**: ...
- **Complexity**: Time `O(...)`, Space `O(...)`

#### Python Solution
```python
# complete program
```

#### Java Solution
```java
// complete program
```
"""


def split_approaches(editorial: str) -> list:
    """[(section, python_code, java_code)] for every approach that has both, without repeats."""
    found, seen = [], set()
    for section in re.split(r"(?m)^(?=###\s*Approach\s+\d)", editorial):
        py_code, java_code = extract_code(section, "python"), extract_code(section, "java")
        if not (py_code and java_code):
            continue
        try:
            key = ast.dump(ast.parse(py_code))
        except (SyntaxError, ValueError):
            continue
        if key not in seen:
            seen.add(key)
            found.append((section, py_code, java_code))
    return found[:MAX_APPROACHES]


def approach_name(cls: str, number: int) -> str:
    return cls if number == 1 else f"{cls}_Approach{number}"


def extract_code(markdown_text: str, lang: str) -> str:
    match = re.search(rf"```{lang}[ \t]*\n(.*?)```", markdown_text, flags=re.S | re.I)
    return match.group(1).strip() if match else ""


def build_java(raw: str, package: str, cls: str, prob: dict) -> str:
    """The model's solution in its own package, with the class renamed to match the file."""
    code = re.sub(r"(?m)^\s*package\s+[\w.]+\s*;\s*\n", "", raw)
    named = re.search(r"\bpublic\s+(?:final\s+)?class\s+(\w+)", code) or re.search(r"\bclass\s+(Main)\b", code)
    if named:
        code = re.sub(rf"\b{named.group(1)}\b", cls, code)
    if not re.search(rf"\bpublic\s+(?:final\s+)?class\s+{cls}\b", code):
        code = re.sub(rf"\bclass\s+{cls}\b", f"public class {cls}", code, count=1)
    for imp in ("import java.util.*;", "import java.io.*;"):
        if imp not in code:
            code = f"{imp}\n{code}"
    return f"package {package};\n\n// Codeforces {prob['code']}: {prob['title']}\n// URL: {prob['url']}\n\n{code}\n"


def build_java_test(package: str, cls: str, samples: list) -> str:
    # each sample runs in a fresh JVM, so static readers in the solution behave as they do on Codeforces
    cases = "\n".join(
        f"""
    @Test
    void example{i}() throws Exception {{
        check({json.dumps(inp + chr(10))}, {json.dumps(out)});
    }}""" for i, (inp, out) in enumerate(samples, 1))
    return f"""package {package};

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class {cls}Test {{
{cases}

    private static void check(String input, String expected) throws Exception {{
        Process p = new ProcessBuilder(System.getProperty("java.home") + "/bin/java",
                "-cp", System.getProperty("java.class.path"), {cls}.class.getName())
                .redirectError(ProcessBuilder.Redirect.INHERIT).start();
        p.getOutputStream().write(input.getBytes(StandardCharsets.UTF_8));
        p.getOutputStream().close();
        String actual = new String(p.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        assertEquals(0, p.waitFor());
        assertEquals(normalize(expected), normalize(actual));
    }}

    private static String normalize(String s) {{
        return s.replaceAll("[ \\\\t\\\\r]+(?=\\\\n|$)", "").strip();
    }}
}}
"""


def build_python_test(solution_rel: str, samples: list) -> str:
    cases = ",\n".join(f"    ({inp + chr(10)!r}, {out!r})" for inp, out in samples)
    return f"""import subprocess
import sys
from pathlib import Path

import pytest

SOLUTION = Path(__file__).resolve().parent / {solution_rel!r}


def normalize(text):
    return "\\n".join(line.rstrip() for line in text.strip().splitlines())


@pytest.mark.parametrize("data, expected", [
{cases}
])
def test_sample(data, expected):
    run = subprocess.run([sys.executable, str(SOLUTION)], input=data, capture_output=True, text=True, timeout=10)
    assert run.returncode == 0, run.stderr
    assert normalize(run.stdout) == normalize(expected)
"""


def topic_for(tags: list) -> str:
    return next((folder for folder, names in TOPICS if names & set(tags)), "general")


def difficulty(rating) -> str:
    if not rating or rating <= 1200:
        return "EASY"
    return "MEDIUM" if rating <= 1900 else "HARD"


def problem_names(idx: int, pad_width: int, prob: dict) -> tuple[str, str]:
    cls = make_java_class_name(idx, pad_width, prob["code"], prob["title"])
    return cls.lower().rstrip("_"), cls


def find_problem_dir(folder: str):
    return next((p for p in SOLUTIONS_DIR.glob(f"*/{folder}") if p.is_dir()), None)


def is_complete(problem_dir, folder: str, cls: str) -> bool:
    return problem_dir is not None and all(
        (problem_dir / lang / name).is_file()
        for lang, name in (("java", f"{cls}.java"), ("java", f"{folder}_java.md"),
                           ("python", f"{cls}.py"), ("python", f"{folder}_python.md")))


def load_old_editorial(idx: int, pad_width: int, prob: dict) -> tuple[str, str]:
    """(statement, editorial) from the old docs/mdfiles output, so the model needn't run again."""
    old = OLD_MD_DIR / f"{idx:0{pad_width}d}_{prob['code']}_{make_slug(prob['title'])}.md"
    if not old.is_file():
        return "", ""
    head, _, editorial = old.read_text(encoding="utf-8", errors="ignore").partition("\n\n---\n\n")
    if not (extract_code(editorial, "java") and extract_code(editorial, "python")):
        return "", ""
    return "\n\n".join(head.split("\n\n")[2:]).strip(), editorial.strip()


def generate(model: str, prompt: str) -> str:
    for attempt in range(1, 3):
        response = chat(model=model, messages=[{"role": "user", "content": prompt}],
                        options={"num_predict": 2048 * MAX_APPROACHES, "num_ctx": 16384, "temperature": 0.2})
        editorial = response.message.content.strip()
        if split_approaches(editorial):
            return editorial
        print(f"   -> Missing or invalid Python/Java block on attempt {attempt}.")
    return ""


def statement_comment(statement: str, lang: str) -> str:
    """The problem statement as a comment to put above the solution."""
    if not statement:
        return ""
    lines = statement.replace("```text", "").replace("```", "").replace("**", "")
    lines = re.sub(r"\n{3,}", "\n\n", lines).strip().splitlines()
    if lang == "py":
        return "\n".join(f"# {l}".rstrip() for l in lines) + "\n"
    # "*/" would end the comment early and javac reads \u even inside comments
    body = "\n".join(f" * {l}".rstrip().replace("*/", "* /").replace("\\u", "\\ u") for l in lines)
    return f"/*\n{body}\n */\n"


def editorial_from_files(problem_dir, folder: str, cls: str) -> str:
    """Rebuild the editorial from existing solutions, so missing files need no model call."""
    if problem_dir is None:
        return ""
    java, py = problem_dir / "java" / f"{cls}.java", problem_dir / "python" / f"{cls}.py"
    if not (java.is_file() and py.is_file()):
        return ""
    explanation = ""
    for md in (problem_dir / "java" / f"{folder}_java.md", problem_dir / "python" / f"{folder}_python.md"):
        if md.is_file():
            found = re.search(r"\n---\n\n(.*?)## 💻", md.read_text(encoding="utf-8"), re.S)
            explanation = explanation or (found.group(1).strip() if found else "")
    notes = [t.strip() for t in re.split(r"(?m)^(?=###\s*Approach\s+\d)", explanation) if t.strip()]
    blocks = []
    for n in range(1, MAX_APPROACHES + 1):
        name = approach_name(cls, n)
        java, py = problem_dir / "java" / f"{name}.java", problem_dir / "python" / f"{name}.py"
        if java.is_file() and py.is_file():
            note = notes[n - 1] if n <= len(notes) else ""
            if not re.match(r"###\s*Approach\s+\d", note):
                note = f"### Approach {n}\n{note}"
            blocks.append(f"{note}\n\n```python\n{py.read_text(encoding='utf-8')}\n```\n\n"
                          f"```java\n{java.read_text(encoding='utf-8')}\n```")
    return "\n\n".join(blocks)


def write_problem(prob: dict, topic: str, folder: str, cls: str, statement: str, editorial: str, overwrite: bool):
    problem_dir = SOLUTIONS_DIR / topic / folder
    java_dir, py_dir = problem_dir / "java", problem_dir / "python"
    java_test_dir = TEST_DIR / "java" / BASE_PACKAGE / topic / folder / "java"
    py_test_dir = TEST_DIR / "python" / topic / folder
    for d in (java_dir, py_dir):
        d.mkdir(parents=True, exist_ok=True)

    package = f"{BASE_PACKAGE}.{topic}.{folder}.java"
    samples = SAMPLE_RE.findall(statement)
    approaches = split_approaches(editorial)
    saved = {"java": [], "python": []}  # (solution path, test path or None)
    for n, (_, py_code, java_code) in enumerate(approaches, 1):
        name = approach_name(cls, n)
        java_path, py_path = java_dir / f"{name}.java", py_dir / f"{name}.py"
        java_source = build_java(java_code, package, name, prob).replace(
            f"// URL: {prob['url']}\n", f"// URL: {prob['url']}\n\n{statement_comment(statement, 'java')}", 1)
        py_source = (f"# Codeforces {prob['code']}: {prob['title']}\n# URL: {prob['url']}\n\n"
                     f"{statement_comment(statement, 'py')}\n{py_code}\n")
        for path, source in ((java_path, java_source), (py_path, py_source)):
            if overwrite or not path.exists():
                path.write_text(source, encoding="utf-8")

        java_test = py_test = None
        if samples:
            java_test = java_test_dir / f"{name}Test.java"
            py_test = py_test_dir / f"{name}_test.py"
            rel = os.path.relpath(py_path, py_test_dir).replace("\\", "/")
            for path, source in ((java_test, build_java_test(package, name, samples)),
                                 (py_test, build_python_test(rel, samples))):
                path.parent.mkdir(parents=True, exist_ok=True)
                if overwrite or not path.exists():
                    path.write_text(source, encoding="utf-8")
        saved["java"].append((java_path, java_test))
        saved["python"].append((py_path, py_test))

    # explanations only: drop the code blocks and their headings
    explanation = "\n\n".join(
        re.sub(r"(?ms)^```.*?^```[ \t]*$|^#{2,4}\s*(?:Python|Java) Solution.*?$", "", section).strip()
        for section, _, _ in approaches)
    explanation = re.sub(r"\n{3,}", "\n\n", explanation)
    rating = prob["rating"] or "Unrated"
    for lang, label, directory, ext in (("java", "Java", java_dir, "java"), ("python", "Python", py_dir, "py")):
        md_path = directory / f"{folder}_{lang}.md"
        placeholder = f"Read the statement on [Codeforces]({prob['url']})."
        stale = md_path.exists() and statement and placeholder in md_path.read_text(encoding="utf-8")
        if md_path.exists() and not overwrite and not stale:
            continue
        parts = [
            "[← Back to topic](../../README.md)",
            f"# 🧩 {prob['code']} — {prob['title']} ({label})",
            f"**Problem Link:** [{prob['url']}]({prob['url']}) | **Rating:** {rating}",
            "## 📖 Problem Statement",
            statement or placeholder,
            "---",
            explanation,
        ]
        for n, (path, test_path) in enumerate(saved[lang], 1):
            parts += [f"## 💻 {label} Solution {n} — [`{path.name}`](./{path.name})",
                      f"```{lang}\n{path.read_text(encoding='utf-8').strip()}\n```"]
            if test_path:
                link = os.path.relpath(test_path, directory).replace("\\", "/")
                parts.append(f"🧪 Test: [`{test_path.name}`]({link})")
        md_path.write_text("\n\n".join(p for p in parts if p) + "\n", encoding="utf-8")


def table(rows: list, prefix: str) -> str:
    lines = ["| # | Code | Problem | Rating | Java | Python | Notes |", "|---|---|---|---|---|---|---|"]
    for idx, prob, topic, folder, cls in rows:
        base = f"{prefix.format(topic=topic)}{folder}"
        links = {}
        for lang, ext, label in (("java", "java", "💻 Java"), ("python", "py", "🐍 Py")):
            found = [f"[{label}]({base}/{lang}/{cls}.{ext})"]
            for n in range(2, MAX_APPROACHES + 1):
                name = f"{approach_name(cls, n)}.{ext}"
                if (SOLUTIONS_DIR / topic / folder / lang / name).is_file():
                    found.append(f"[A{n}]({base}/{lang}/{name})")
            links[lang] = " · ".join(found)
        lines.append(
            f"| {idx} | `{prob['code']}` | [{prob['title']}]({prob['url']}) | {prob['rating'] or '—'} "
            f"| {links['java']} | {links['python']} "
            f"| [📝 Java]({base}/java/{folder}_java.md) · [📝 Python]({base}/python/{folder}_python.md) |")
    return "\n".join(lines) + "\n"


def update_indexes(problems: list[dict], pad_width: int):
    topics = {}
    for idx, prob in enumerate(problems, start=1):
        folder, cls = problem_names(idx, pad_width, prob)
        problem_dir = find_problem_dir(folder)
        if is_complete(problem_dir, folder, cls):
            topics.setdefault(problem_dir.parent.name, []).append((idx, prob, problem_dir.parent.name, folder, cls))

    summary = []
    for topic, rows in sorted(topics.items()):
        title = topic.replace("_", " ").title()
        topic_dir = SOLUTIONS_DIR / topic
        counts = []
        for level in ("EASY", "MEDIUM", "HARD"):
            subset = [r for r in rows if difficulty(r[1]["rating"]) == level]
            counts.append(len(subset))
            (topic_dir / f"{level}.md").write_text(
                f"[← Back to {title}](./README.md)\n\n# {title} — {level.title()}\n\n{table(subset, './')}",
                encoding="utf-8")
        links = " · ".join(f"[{lvl.title()} ({n})](./{lvl}.md)" for lvl, n in zip(("EASY", "MEDIUM", "HARD"), counts))
        (topic_dir / "README.md").write_text(
            f"[← Master Index](../README.md)\n\n# {title}\n\n{links}\n\n{table(rows, './')}", encoding="utf-8")
        summary.append(f"| [{title}](./{topic}/README.md) | {counts[0]} | {counts[1]} | {counts[2]} | {len(rows)} |")

    solved = sum(len(r) for r in topics.values())
    done = {row[0] for rows in topics.values() for row in rows}
    pending = [f"| {i} | `{p['code']}` | [{p['title']}]({p['url']}) | {p['rating'] or '—'} |"
               for i, p in enumerate(problems, start=1) if i not in done]
    SOLUTIONS_DIR.mkdir(parents=True, exist_ok=True)
    (SOLUTIONS_DIR / "README.md").write_text(
        f"# Codeforces Problem Bank & Solutions\n\n**Progress:** {solved} / {len(problems)} Solved\n\n"
        "| Topic | Easy | Medium | Hard | Total |\n|---|---|---|---|---|\n" + "\n".join(summary) + "\n"
        + ("\n## ⏳ Pending\n\n| # | Code | Problem | Rating |\n|---|---|---|---|\n" + "\n".join(pending) + "\n"
           if pending else ""),
        encoding="utf-8")
    print(f"\nIndexes updated in {SOLUTIONS_DIR} ({solved}/{len(problems)} solved)")


def write_logs(problems: list[dict], pad_width: int, failures: dict):
    """<category>/_logs: processed, missing and summary. failures = {index: (category, reason)} from this run."""
    processed, missing = {}, {}
    for idx, prob in enumerate(problems, start=1):
        folder, cls = problem_names(idx, pad_width, prob)
        problem_dir = find_problem_dir(folder)
        entry = f"#{idx} {prob['code']} - {prob['title']}\n   URL: {prob['url']}"
        if idx in failures:
            topic, reason = failures[idx]
            missing.setdefault(topic, []).append(f"{entry}\n   - {reason}")
        if is_complete(problem_dir, folder, cls):
            topic = problem_dir.parent.name
            count = len(list((problem_dir / "java").glob("*.java")))
            processed.setdefault(topic, []).append(f"{entry}\n   Approaches: {count}")
            if idx not in failures and not (TEST_DIR / "python" / topic / folder / f"{cls}_test.py").is_file():
                missing.setdefault(topic, []).append(f"{entry}\n   - saved, but no tests (samples unavailable)")

    for topic in set(processed) | set(missing):
        log_dir = SOLUTIONS_DIR / topic / "_logs"
        log_dir.mkdir(parents=True, exist_ok=True)
        done, todo = processed.get(topic, []), missing.get(topic, [])
        for name, rows in (("processed", done), ("missing", todo)):
            (log_dir / f"{topic}_{name}.txt").write_text(
                f"{name.upper()}: {len(rows)}\n{'=' * 60}\n\n" + "\n\n".join(rows) + "\n", encoding="utf-8")
        (log_dir / f"{topic}_summary.txt").write_text(
            f"Category : {topic}\nProcessed: {len(done)}\nMissing  : {len(todo)}\n"
            f"Last run : {time.strftime('%Y-%m-%d %H:%M:%S')}\n", encoding="utf-8")


def main():
    parser = argparse.ArgumentParser(description="Generate Codeforces notes, Java/Python solutions and tests.")
    parser.add_argument("--batch", type=int, default=50, help="Max problems the model generates per run (default: 50)")
    parser.add_argument("--start", type=int, default=1, help="1-based start problem index (default: 1)")
    parser.add_argument("--end", type=int, default=None, help="1-based end problem index (default: all)")
    parser.add_argument("--max-rating", type=int, default=None, help="Only generate problems with rating <= N")
    parser.add_argument("--overwrite", action="store_true", help="Regenerate even if already complete")
    parser.add_argument("--model", default=MODEL, help=f"Ollama model name (default: {MODEL})")
    args = parser.parse_args()

    problems = parse_codeforces_problems(INPUT_FILE)
    total = len(problems)
    pad_width = max(4, len(str(total)))
    print(f"Found {total} problems in {INPUT_FILE.name}.\n")

    session = requests.Session()
    session.headers.update({
        "User-Agent": "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 Chrome/124.0 Safari/537.36"
    })

    last = args.end or total
    if DRY_RUN_LIMIT is not None:
        last = min(last, args.start + DRY_RUN_LIMIT - 1)
        print(f"*** DRY RUN MODE: problems {args.start} to {last} only ***")

    generated = 0
    failures = {}
    try:
        for idx, prob in enumerate(problems, start=1):
           if idx < args.start or idx > last:
               continue
           if args.max_rating is not None and prob["rating"] is not None and prob["rating"] > args.max_rating:
               continue

           folder, cls = problem_names(idx, pad_width, prob)
           existing = find_problem_dir(folder)
           has_tests = existing is not None and (TEST_DIR / "python" / existing.parent.name / folder / f"{cls}_test.py").is_file()
           if is_complete(existing, folder, cls) and has_tests and not args.overwrite:
               print(f"[{idx}/{total}] Skipping {folder} (already complete)")
               continue

           old_statement, editorial = ("", "") if args.overwrite else load_old_editorial(idx, pad_width, prob)
           if not args.overwrite:
               editorial = editorial_from_files(existing, folder, cls) or editorial
           if not editorial and generated >= args.batch:
               print(f"\nBatch limit of {args.batch} problems reached! Re-run to continue.")
               break

           tags = []
           try:
               print(f"[{idx}/{total}] {prob['url']}")
               statement, tags = fetch_statement_and_tags(session, prob["url"])
               statement = statement or old_statement
               if not statement:
                   print("   -> Statement unavailable (blocked or offline): no tests for this problem.")
               if not editorial:
                   editorial = generate(args.model, build_prompt(prob, statement))
                   generated += 1
               if not editorial:
                   print("   -> No usable solution; will retry on the next run.")
                   failures[idx] = (existing.parent.name if existing else topic_for(tags), "no usable Java + Python solution")
                   continue

               topic = existing.parent.name if existing else topic_for(tags)
               write_problem(prob, topic, folder, cls, statement, editorial, args.overwrite)
               print(f"   -> Saved {SOLUTIONS_DIR / topic / folder}")
               time.sleep(0.4)
           except Exception as e:
               traceback.print_exc()
               failures[idx] = (existing.parent.name if existing else topic_for(tags), f"{type(e).__name__}: {e}")
    finally:
        update_indexes(problems, pad_width)
        write_logs(problems, pad_width, failures)


if __name__ == "__main__":
    with keep_awake():
        main()

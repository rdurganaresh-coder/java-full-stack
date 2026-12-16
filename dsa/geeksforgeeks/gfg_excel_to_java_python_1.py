import ast
import copy
import json
import os
import random
import re
import textwrap
import time
import unicodedata
from pathlib import Path
from urllib.parse import quote, urljoin, urlparse

from bs4 import BeautifulSoup
import html2text
import requests
from openpyxl import load_workbook
from requests.adapters import HTTPAdapter
from urllib3.util.retry import Retry


# ==============================================================================
# CONFIGURATION
# ==============================================================================
# The problem workbook. It is only read.
EXCEL_FILE = r"D:\GeeksForgeeksUpdated.xlsx"
DEFAULT_CATEGORY = "Arrays"  # for rows of "Sheet1" that come before the first heading row

PROJECT_ROOT = r"D:\rdurganaresh-coder_Github\java-full-stack\dsa\geeksforgeeks"

# Save generated Java packages inside Maven's standard source directory: src/main/java/gfg
DOCS_BASE_DIR = r"D:\rdurganaresh-coder_Github\java-full-stack\dsa\geeksforgeeks\src\main\java\gfg"
BASE_PACKAGE = "gfg"

# Layout per problem (same as your lc_ folders):
#   gfg_0001_a_boolean_matrix_question/
#       java/    gfg_0001_a_boolean_matrix_question_java.md + Solution0001_..._Approach1.java ...
#       python/  gfg_0001_a_boolean_matrix_question_python.md + Solution0001_..._Approach1.py ...
GENERATE_PYTHON = True

DRY_RUN_LIMIT = 5  # test run: first 5 problems of each category; set to None for all
MAX_APPROACHES_PER_PROBLEM = None  # None = keep every approach found

SKIP_CONCEPT_ARTICLES = True
SKIP_IF_EXISTS = True
USE_PLAYWRIGHT_FALLBACK = True

REQUEST_TIMEOUT = (10, 45)
MAX_RETRIES = 4
MIN_DELAY = 2.0
MAX_DELAY = 3.8

USER_AGENTS = [
    "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/122.0.0.0 Safari/537.36",
    "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:123.0) Gecko/20100101 Firefox/123.0",
    "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36",
    "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Edg/122.0.0.0"
]

NON_JAVA_SIGNATURES = [
    "#include", "using namespace std", "std::", "cout <<", "cin >>", "nullptr",
    "def ", "elif ", "import numpy", "import pandas", "self.", "__init__",
    "Console.Write", "using System", "namespace ", ".Count",
    "console.log", "const ", "document.", "===", "=>", "<?php"
]

JAVA_REGEX_PATTERNS = [
    r"\bpublic\s+class\b",
    r"\bclass\s+[A-Za-z0-9_]+\b",
    r"\bpublic\s+static\s+void\s+main\b",
    r"\bimport\s+java\.",
    r"\bSystem\.out\.print",
    r"\bString\[\]\s+args\b",
    r"\bArrayList\s*<",
    r"\bHashMap\s*<",
    r"\bScanner\b"
]

JAVA_KEYWORDS = {
    "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class",
    "const", "continue", "default", "do", "double", "else", "enum", "extends", "final",
    "finally", "float", "for", "goto", "if", "implements", "import", "instanceof", "int",
    "interface", "long", "native", "new", "package", "private", "protected", "public",
    "return", "short", "static", "strictfp", "super", "switch", "synchronized", "this",
    "throw", "throws", "transient", "try", "void", "volatile", "while"
}

CONTENT_TYPE_EXT_MAP = {
    "image/gif": ".gif",
    "image/png": ".png",
    "image/jpeg": ".jpg",
    "image/jpg": ".jpg",
    "image/webp": ".webp",
    "image/svg+xml": ".svg",
}


def create_http_session():
    session = requests.Session()
    retry_strategy = Retry(
        total=MAX_RETRIES,
        backoff_factor=2,
        status_forcelist=[429, 500, 502, 503, 504],
        allowed_methods=["GET"]
    )
    adapter = HTTPAdapter(max_retries=retry_strategy)
    session.mount("https://", adapter)
    session.mount("http://", adapter)
    return session


def fetch_url_with_retry(session, url):
    last_error = "Unknown error"
    for attempt in range(1, MAX_RETRIES + 1):
        headers = {
            "User-Agent": random.choice(USER_AGENTS),
            "Accept": "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8",
            "Accept-Language": "en-US,en;q=0.9",
            "Connection": "keep-alive"
        }
        try:
            response = session.get(url, headers=headers, timeout=REQUEST_TIMEOUT)
            if response.status_code == 200:
                return response, None
            last_error = f"HTTP {response.status_code}"
        except requests.exceptions.Timeout:
            last_error = f"Read timed out (attempt {attempt}/{MAX_RETRIES})"
        except requests.exceptions.RequestException as e:
            last_error = f"{type(e).__name__}: {e}"

        if attempt < MAX_RETRIES:
            backoff = attempt * 4 + random.uniform(1, 3)
            print(f"   -> {last_error}. Retrying in {backoff:.1f}s...")
            time.sleep(backoff)

    return None, last_error


def to_pascal_case_class_name(title):
    words = re.findall(r"[a-zA-Z0-9]+", str(title))
    class_name = "".join(word.capitalize() for word in words)[:60]
    if not class_name or class_name[0].isdigit():
        class_name = f"Problem{class_name}"
    if class_name.lower() in JAVA_KEYWORDS:
        class_name = f"{class_name}Solution"
    return class_name


def make_relative_link(from_dir, target_file):
    rel = os.path.relpath(target_file, start=from_dir).replace("\\", "/")
    if not rel.startswith("."):
        rel = f"./{rel}"
    return quote(rel, safe="/:._-")


def classify_difficulty_bucket(diff_cell):
    low = str(diff_cell).lower()
    if "hard" in low:
        return "hard"
    if "medium" in low:
        return "medium"
    return "easy"


def strip_java_comments_and_strings(code_text):
    no_comments = re.sub(r"/\*.*?\*/", "", code_text, flags=re.DOTALL)
    no_comments = re.sub(r"//.*", "", no_comments)
    no_strings = re.sub(r'"(?:\\.|[^"\\])*"', '""', no_comments)
    return no_strings


def repair_tokenized_code(code_text):
    lines = [ln.strip() for ln in code_text.splitlines() if ln.strip()]
    if len(lines) >= 12:
        short_lines = sum(1 for ln in lines if len(ln) <= 3)
        if (short_lines / len(lines)) > 0.45:
            joined = " ".join(lines)
            joined = re.sub(r"\s*\{\s*", " {\n", joined)
            joined = re.sub(r"\s*\}\s*", "\n}\n", joined)
            joined = re.sub(r";\s*", ";\n", joined)
            joined = re.sub(r"\.\s+", ".", joined)
            joined = re.sub(r"\s+\(", "(", joined)
            joined = re.sub(r"\(\s+", "(", joined)
            joined = re.sub(r"\s+\)", ")", joined)
            joined = re.sub(r"\s+\[\s*\]", "[]", joined)
            return joined.strip()
    return code_text


def is_empty_practice_stub(code_text):
    if not code_text:
        return True
    lower = code_text.lower()
    if "// code here" in lower or "/* code here" in lower or "// write your code" in lower:
        return True
    stripped = strip_java_comments_and_strings(code_text)
    statements = re.findall(
        r"\b(return|for|while|if|switch|System\.out|int|long|String|boolean|char|double|new)\b",
        stripped
    )
    return len(statements) < 2


def is_driver_only_stub(code_text):
    has_main = bool(re.search(r"public\s+static\s+void\s+main\s*\(", code_text))
    calls_solution = bool(re.search(r"\bnew\s+Solution\s*\(", code_text))
    defines_solution = bool(re.search(r"\bclass\s+Solution\b", code_text))
    return has_main and calls_solution and not defines_solution


def is_strictly_java(code_text):
    if not code_text or len(code_text.strip()) < 35:
        return False
    if is_empty_practice_stub(code_text):
        return False
    if is_driver_only_stub(code_text):
        return False

    cleaned = strip_java_comments_and_strings(code_text)
    if any(sig in cleaned for sig in NON_JAVA_SIGNATURES):
        return False
    if re.search(r"\bvector\s*<", cleaned):
        return False
    if not re.search(r"\b(?:public\s+)?class\s+[A-Za-z0-9_]+\b", cleaned):
        return False
    for pattern in JAVA_REGEX_PATTERNS:
        if re.search(pattern, cleaned, re.IGNORECASE):
            return True
    return False


def extract_clean_text_from_code_element(tag):
    sh_lines = tag.find_all("div", class_=re.compile(r"\bline\b"))
    if sh_lines:
        raw = "\n".join(line.get_text() for line in sh_lines)
        return repair_tokenized_code(raw.replace("\u200b", "").replace("\xa0", " ").strip())

    cm_lines = tag.find_all("div", class_="CodeMirror-line")
    if cm_lines:
        raw = "\n".join(line.get_text() for line in cm_lines)
        return repair_tokenized_code(raw.replace("\u200b", "").replace("\xa0", " ").strip())

    ace_lines = tag.find_all("div", class_="ace_line")
    if ace_lines:
        raw = "\n".join(line.get_text() for line in ace_lines)
        return repair_tokenized_code(raw.replace("\u200b", "").replace("\xa0", " ").strip())

    li_lines = tag.find_all("li")
    if len(li_lines) >= 3:
        raw = "\n".join(li.get_text() for li in li_lines)
        return repair_tokenized_code(raw.replace("\u200b", "").replace("\xa0", " ").strip())

    clone = copy.copy(tag)
    for br in clone.find_all("br"):
        br.replace_with("\n")
    raw = clone.get_text().replace("\u200b", "").replace("\xa0", " ").strip()
    return repair_tokenized_code(raw)


def extract_balanced_java_classes(raw_text):
    results = []
    if not raw_text:
        return results

    pattern = re.compile(
        r"\b(?:public\s+)?class\s+(?:GfG|GFG|Solution|Graph|Main|[A-Za-z0-9_]+)\s*"
        r"(?:extends\s+[A-Za-z0-9_]+\s*)?(?:implements\s+[A-Za-z0-9_,\s]+\s*)?\{"
    )
    for match in pattern.finditer(raw_text):
        start_idx = match.start()

        prefix_region = raw_text[max(0, start_idx - 600):start_idx]
        import_matches = list(re.finditer(r"import\s+java\.[a-zA-Z0-9_.*]+;", prefix_region))
        if import_matches:
            actual_start = max(0, start_idx - 600) + import_matches[0].start()
        else:
            actual_start = start_idx

        brace_start = raw_text.find("{", start_idx)
        if brace_start == -1:
            continue

        depth = 0
        end_idx = -1
        in_string = False
        in_char = False
        escape = False

        for i in range(brace_start, len(raw_text)):
            ch = raw_text[i]
            if escape:
                escape = False
                continue
            if ch == "\\":
                escape = True
                continue
            if ch == '"' and not in_char:
                in_string = not in_string
                continue
            if ch == "'" and not in_string:
                in_char = not in_char
                continue
            if in_string or in_char:
                continue

            if ch == "{":
                depth += 1
            elif ch == "}":
                depth -= 1
                if depth == 0:
                    end_idx = i + 1
                    break

        if end_idx != -1:
            candidate = repair_tokenized_code(raw_text[actual_start:end_idx].strip())
            if is_strictly_java(candidate):
                results.append(candidate)

    return results


def search_json_for_java(obj, results):
    if isinstance(obj, dict):
        lang = str(obj.get("lang") or obj.get("language") or obj.get("title") or "").lower()
        code_val = obj.get("code") or obj.get("content") or obj.get("value")
        if lang == "java" and isinstance(code_val, str):
            fixed = repair_tokenized_code(code_val.strip())
            if is_strictly_java(fixed):
                results.append(fixed)
                return
        for v in obj.values():
            search_json_for_java(v, results)
    elif isinstance(obj, list):
        for item in obj:
            search_json_for_java(item, results)
    elif isinstance(obj, str):
        if any(k in obj for k in ("class GfG", "class GFG", "class Solution", "public static void main")):
            soup_frag = BeautifulSoup(obj, "html.parser")
            for container in soup_frag.find_all(["div", "pre", "code"], class_=re.compile(r"syntaxhighlighter|code-block|enlighter|CodeMirror")):
                txt = extract_clean_text_from_code_element(container)
                if is_strictly_java(txt):
                    results.append(txt)
            for tag in soup_frag.find_all(["pre", "code"]):
                if tag.name == "code" and tag.find_parent("pre"):
                    continue
                txt = extract_clean_text_from_code_element(tag)
                if is_strictly_java(txt):
                    results.append(txt)
            for block in extract_balanced_java_classes(repair_tokenized_code(soup_frag.get_text("\n"))):
                results.append(block)


def extract_java_from_soup(soup):
    candidates = []

    next_data = soup.find("script", id="__NEXT_DATA__")
    if next_data and next_data.string:
        try:
            data = json.loads(next_data.string)
            search_json_for_java(data, candidates)
        except Exception:
            pass

    for script in soup.find_all("script"):
        if script.get("id") == "__NEXT_DATA__" or not script.string:
            continue
        s_txt = script.string
        if any(k in s_txt for k in ("class GfG", "class GFG", "public static void main")):
            unescaped = (
                s_txt.replace("\\r\\n", "\n")
                .replace("\\n", "\n")
                .replace("\\t", "\t")
                .replace('\\"', '"')
                .replace("\\/", "/")
            )
            for block in extract_balanced_java_classes(unescaped):
                candidates.append(block)

    article = soup.find("article") or soup.find("div", class_="text") or soup.body
    if article:
        for container in article.find_all("div", class_=re.compile(r"syntaxhighlighter|code-block|enlighter|CodeMirror")):
            txt = extract_clean_text_from_code_element(container)
            if is_strictly_java(txt):
                candidates.append(txt)

        for tag in article.find_all(["pre", "code"]):
            if tag.name == "code" and tag.find_parent("pre"):
                continue
            txt = extract_clean_text_from_code_element(tag)
            if is_strictly_java(txt):
                candidates.append(txt)

        article_clone = copy.copy(article)
        for br in article_clone.find_all("br"):
            br.replace_with("\n")
        article_text = article_clone.get_text(" ").replace("\u200b", "").replace("\xa0", " ")
        for block in extract_balanced_java_classes(article_text):
            candidates.append(block)

        if not candidates:
            standalone_methods = []
            for tag in article.find_all(["pre", "code"]):
                if tag.name == "code" and tag.find_parent("pre"):
                    continue
                txt = extract_clean_text_from_code_element(tag)
                cleaned = strip_java_comments_and_strings(txt)
                if any(sig in cleaned for sig in NON_JAVA_SIGNATURES) or re.search(r"\bvector\s*<", cleaned):
                    continue
                if re.search(
                    r"\b(?:public|private|protected|static|void|int|long|boolean|double|float|char|String)\b[\w<>\[\]\s]*\b[a-zA-Z0-9_]+\s*\([^)]*\)\s*\{",
                    cleaned
                ):
                    standalone_methods.append(txt)

            if standalone_methods:
                combined = (
                    "public class Solution {\n\n"
                    + "\n\n".join("    " + line for block in standalone_methods for line in block.splitlines())
                    + "\n}\n"
                )
                if is_strictly_java(combined):
                    candidates.append(combined)

    unique_blocks = []
    seen = set()
    for code in candidates:
        norm = re.sub(r"import\s+[\w.*]+\s*;|\s+", "", strip_java_comments_and_strings(code))
        if norm not in seen:
            seen.add(norm)
            unique_blocks.append(code)

    return unique_blocks


def fetch_with_playwright(url):
    try:
        from playwright.sync_api import sync_playwright
        with sync_playwright() as p:
            browser = p.chromium.launch(headless=True)
            page = browser.new_page()
            page.goto(url, wait_until="networkidle", timeout=45000)
            page.wait_for_timeout(1500)

            for name in ("Java", "Python3", "Python"):
                tabs = page.locator(f"button:has-text('{name}'), div[role='tab']:has-text('{name}'), li:has-text('{name}')")
                for i in range(tabs.count()):
                    try:
                        if tabs.nth(i).inner_text().strip() == name:
                            tabs.nth(i).click(force=True, timeout=1500)
                            page.wait_for_timeout(400)
                    except Exception:
                        pass

            html = page.content()
            browser.close()
            return BeautifulSoup(html, "html.parser")
    except Exception:
        return None


def download_and_rewrite_article_images(article_soup, page_url, problem_dir, base_class_name, session):
    images_dir = os.path.join(problem_dir, "images")
    img_counter = 1

    for img in article_soup.find_all("img"):
        src = (
            img.get("data-src")
            or img.get("data-lazy-src")
            or img.get("src")
            or ""
        ).strip()

        if not src or src.startswith("data:"):
            img.decompose()
            continue

        full_url = urljoin(page_url, src)
        lower_url = full_url.lower()

        if re.search(r"gfg-gg-logo|gfgfooterlogo|googleplay|appstore|property=light|(?<![a-z])(ads|avatar|icon|badge)(?![a-z])", lower_url):
            img.decompose()
            continue

        parsed_path = urlparse(full_url).path
        url_ext = os.path.splitext(parsed_path)[1].lower()

        try:
            resp = session.get(
                full_url,
                headers={"User-Agent": random.choice(USER_AGENTS), "Referer": page_url},
                timeout=(10, 25)
            )
            if resp.status_code != 200 or len(resp.content) <= 200:
                continue

            os.makedirs(images_dir, exist_ok=True)
            ctype = resp.headers.get("Content-Type", "").split(";")[0].strip().lower()
            ext = CONTENT_TYPE_EXT_MAP.get(ctype)
            if not ext:
                ext = url_ext if url_ext in {".png", ".jpg", ".jpeg", ".gif", ".webp", ".svg"} else ".png"

            local_filename = f"{base_class_name}_diagram_{img_counter}{ext}"
            local_filepath = os.path.join(images_dir, local_filename)

            with open(local_filepath, "wb") as f_img:
                f_img.write(resp.content)

            img["src"] = f"./images/{local_filename}"
            for attr in ["data-src", "data-lazy-src", "srcset", "loading"]:
                if img.has_attr(attr):
                    del img[attr]
            img_counter += 1
        except Exception:
            pass


def load_problems_from_excel(path):
    """Returns {topic: (problems, skipped_rows)}. A short title with no link is a category heading."""
    workbook = load_workbook(path, data_only=True)

    # Problems saved by earlier runs keep their number, so they are not downloaded twice
    existing_ids = {}
    for saved in Path(DOCS_BASE_DIR).glob("*/gfg_*"):
        m = re.match(r"gfg_(\d+)_(.+)$", saved.name)
        if m:
            existing_ids[m.group(2)] = str(int(m.group(1)))
    position = 0

    result, seen_urls = {}, set()
    for sheet in workbook.worksheets:
        name = sheet.title.strip()
        category = DEFAULT_CATEGORY if name.lower() in ("sheet1", "sheet 1") else name
        for row in sheet.iter_rows():
            url, texts = "", []
            for cell in row:
                value = "" if cell.value is None else str(cell.value).strip()
                link = (cell.hyperlink.target or "") if cell.hyperlink else ""
                found = re.search(r"https?://[^\s\"')]*geeksforgeeks\.org[^\s\"')]*", f"{link} {value}")
                if found and not url:
                    url = found.group(0)
                if value and not value.startswith(("http", "=")):
                    texts.append(value)
            if not url and not texts:
                continue

            words = [t for t in texts if not t.replace(".", "").isdigit()]
            line = row[0].row
            if not url:
                if line == 1 and any(k in " ".join(words).lower() for k in ("question", "problem", "title", "link")):
                    continue
                if len(words) == 1 and len(words[0].split()) <= 4:
                    category = words[0]
                    continue

            topic = topic_name(category)
            problems, skipped = result.setdefault(topic, ([], []))
            row_text = " | ".join(texts)
            if not url:
                skipped.append({"line": line, "reason": f"no geeksforgeeks link (sheet {name})", "row": row_text})
                continue
            # http/https, www, trailing slash, ?query and #anchor do not make a different question
            key = re.sub(r"^https?://(www\.)?|[?#].*$", "", url.lower()).rstrip("/")
            if key in seen_urls:
                skipped.append({"line": line, "reason": f"duplicate URL (sheet {name})", "row": f"{row_text} -> {url}"})
                continue
            seen_urls.add(key)

            slug = gfg_problem_slug(url).replace("-", "_")
            position += 1
            item_id = existing_ids.get(slug, str(position))
            difficulty = next((t for t in texts if t.lower() in ("school", "basic", "easy", "medium", "hard")), "Easy")
            problems.append({
                "id": item_id,
                "title": gfg_problem_title(url),
                "url": url,
                "diff_cell": difficulty,
                "patterns": category,
            })
    return result


def format_as_compilable_java(code_text, package_name, class_name, title, url, comment=""):
    named = (re.search(r"\bclass\s+(GfG|GFG|Solution)\b", code_text)
             or re.search(r"\bpublic\s+class\s+(\w+)", code_text) or re.search(r"\bclass\s+(\w+)", code_text))
    code = re.sub(rf"\b{named.group(1)}\b", class_name, code_text) if named else code_text
    if not re.search(rf"\bpublic\s+class\s+{class_name}\b", code):
        code = re.sub(rf"\bclass\s+{class_name}\b", f"public class {class_name}", code, count=1)
    if comment:
        code = code.replace(f"public class {class_name}", f"{comment}public class {class_name}", 1)
    imports = "" if re.search(r"import\s+java\.util\.\*\s*;", code) else "import java.util.*;\n"
    return f"package {package_name};\n\n// Problem: {title}\n// Source: {url}\n\n{imports}{code}\n"


def strip_header_for_md(content):
    lines = content.splitlines()
    while lines and (not lines[0].strip() or lines[0].startswith(("package ", "// Problem:", "// Source:", "# Problem:", "# Source:"))):
        lines.pop(0)
    return "\n".join(lines).strip()


UNICODE_REPLACEMENTS = {
    "\u2264": "<=", "\u2265": ">=", "\u00d7": "x", "\u2013": "-", "\u2014": "-", "\u2212": "-",
    "\u2018": "'", "\u2019": "'", "\u201c": '"', "\u201d": '"', "\u00a0": " ", "\u2026": "...",
    "\u2192": "->", "\u2260": "!=", "\u00b2": "^2", "\u00b3": "^3", "\u2211": "sum", "\u221e": "infinity",
}


def to_ascii(text):
    for bad, good in UNICODE_REPLACEMENTS.items():
        text = text.replace(bad, good)
    text = unicodedata.normalize("NFKD", text)
    return text.encode("ascii", "ignore").decode("ascii")


def sanitize_for_comment(text):
    # `*/` would close the comment early; `\u` would be treated as a unicode escape by javac even in comments.
    return text.replace("*/", "* /").replace("\\u", "\\ u")


def split_top_level(text, sep=",", generics=False):
    open_chars = "[({" + ("<" if generics else "")
    close_chars = "])}" + (">" if generics else "")
    parts, cur, depth, in_str, esc = [], [], 0, False, False
    for ch in text:
        if in_str:
            cur.append(ch)
            if esc:
                esc = False
            elif ch == "\\":
                esc = True
            elif ch == '"':
                in_str = False
            continue
        if ch == '"':
            in_str = True
            cur.append(ch)
            continue
        if ch in open_chars:
            depth += 1
        elif ch in close_chars:
            depth -= 1
        if ch == sep and depth == 0:
            parts.append("".join(cur).strip())
            cur = []
        else:
            cur.append(ch)
    tail = "".join(cur).strip()
    if tail:
        parts.append(tail)
    return parts


JAVA_METHOD_RE = re.compile(r"\b(?:public[ \t]+|(?=static\b))((?:static[ \t]+)?(?:final[ \t]+)?)([\w.<>\[\]?, \t]+?)[ \t]+(\w+)[ \t]*\(")


def parse_java_methods(cleaned_code):
    """Public methods found in comment-free Java source: [{name, return_type, params, static}]."""
    methods = []
    for m in JAVA_METHOD_RE.finditer(cleaned_code):
        name = m.group(3)
        if name in {"main", "equals", "hashCode", "toString", "compareTo"}:
            continue
        depth, i = 1, m.end()
        while i < len(cleaned_code) and depth:
            depth += {"(": 1, ")": -1}.get(cleaned_code[i], 0)
            i += 1
        params_str = cleaned_code[m.end():i - 1]
        tail = cleaned_code[i:i + 80].lstrip()
        if not (tail.startswith("{") or tail.startswith("throws")):
            continue
        params, ok = [], True
        for p in split_top_level(params_str, generics=True):
            p = re.sub(r"^final\s+", "", p.strip())
            if not p:
                continue
            if "..." in p or " " not in p:
                ok = False
                break
            ptype, pname = p.rsplit(None, 1)
            params.append((re.sub(r"\s+", "", ptype), pname))
        if ok:
            methods.append({
                "name": name,
                "return_type": re.sub(r"\s+", "", m.group(2)),
                "params": params,
                "static": "static" in m.group(1),
            })
    return methods


def extract_examples(statement_text):
    """[(input_line, output_line)] taken from 'Input: ... / Output: ...' pairs in the statement."""
    return re.findall(r"Input:[ \t]*(.+?)[ \t]*\r?\n\s*Output:[ \t]*(.+?)[ \t]*(?:\r?\n|$)", statement_text)


def _char_literal(c):
    if c == "'":
        return r"'\''"
    if c == "\\":
        return r"'\\'"
    if ord(c) < 32 or ord(c) > 126:
        return "'\\u%04x'" % ord(c)
    return f"'{c}'"


def _scalar_literal(jtype, v):
    if jtype in ("int", "Integer", "short", "Short", "byte", "Byte"):
        if isinstance(v, bool) or not isinstance(v, int) or not (-2**31 <= v < 2**31):
            raise ValueError("int")
        return str(v)
    if jtype in ("long", "Long"):
        if isinstance(v, bool) or not isinstance(v, int):
            raise ValueError("long")
        return f"{v}L"
    if jtype in ("double", "Double"):
        if isinstance(v, bool) or not isinstance(v, (int, float)):
            raise ValueError("double")
        return repr(float(v))
    if jtype in ("float", "Float"):
        if isinstance(v, bool) or not isinstance(v, (int, float)):
            raise ValueError("float")
        return repr(float(v)) + "f"
    if jtype in ("boolean", "Boolean"):
        if not isinstance(v, bool):
            raise ValueError("boolean")
        return "true" if v else "false"
    if jtype in ("char", "Character"):
        if not isinstance(v, str) or len(v) != 1:
            raise ValueError("char")
        return _char_literal(v)
    if jtype == "String":
        if not isinstance(v, str):
            raise ValueError("String")
        return json.dumps(v)  # ASCII-escaped, valid Java string literal
    raise ValueError(f"unsupported type {jtype}")


def _array_initializer(elem_type, values):
    if not isinstance(values, list):
        raise ValueError("array")
    items = []
    for v in values:
        items.append(_array_initializer(elem_type[:-2], v) if elem_type.endswith("[]") else _scalar_literal(elem_type, v))
    return "{" + ", ".join(items) + "}"


def java_literal(jtype, value, mutable_param=False):
    """JSON-ish LeetCode value -> Java expression of type `jtype`. Raises ValueError if unsupported."""
    t = re.sub(r"\s+", "", jtype)
    if t.endswith("[]"):
        return f"new {t}" + _array_initializer(t[:-2], value)
    m = re.fullmatch(r"(?:List|ArrayList)<(.+)>", t)
    if m:
        if not isinstance(value, list) or any(v is None for v in value):
            raise ValueError("list")
        inner = ", ".join(java_literal(m.group(1), v) for v in value)
        expr = f"List.of({inner})"
        return f"new ArrayList<>({expr})" if mutable_param else expr
    return _scalar_literal(t, value)


def build_assertion(ret_type, any_order):
    """(assert statement, needs_order_insensitive_helper)"""
    t = re.sub(r"\s+", "", ret_type)
    if t in ("double", "float", "Double", "Float"):
        return "assertEquals(expected, actual, 1e-5);", False
    is_array = t.endswith("[]")
    is_list = t.startswith(("List<", "ArrayList<"))
    if (is_array or is_list) and any_order:
        return "assertSameElements(expected, actual);", True
    if is_array:
        if t in ("double[]", "float[]"):
            return "assertArrayEquals(expected, actual, 1e-5);", False
        return "assertArrayEquals(expected, actual);", False
    return "assertEquals(expected, actual);", False


def _safe_var(name):
    return f"{name}Arg" if (name in {"expected", "actual", "solution"} or name in JAVA_KEYWORDS) else name


def _render_example_test(n, method, class_name, inp_raw, out_raw, any_order):
    """One @Test method for one statement example. Raises ValueError when the example can't be expressed."""
    if method["return_type"] == "void":
        raise ValueError("void")
    pieces = []
    for piece in split_top_level(inp_raw):
        if "=" not in piece:
            raise ValueError("input format")
        name, raw = piece.split("=", 1)
        pieces.append((name.strip(), raw.strip()))
    if len(pieces) != len(method["params"]):
        raise ValueError("arity")

    decls, args = [], []
    for (ptype, pname), (_, raw) in zip(method["params"], pieces):
        var = _safe_var(pname)
        decls.append(f"        {ptype} {var} = {java_literal(ptype, json.loads(raw), mutable_param=True)};")
        args.append(var)

    ret = method["return_type"]
    expected_lit = java_literal(ret, json.loads(out_raw))
    assertion, needs_helper = build_assertion(ret, any_order)
    target = class_name if method["static"] else "solution"
    body = "\n".join([
        "    @Test",
        f'    @DisplayName("Example {n}")',
        f"    void example{n}() {{",
        f"        // Input:  {sanitize_for_comment(inp_raw)}",
        f"        // Output: {sanitize_for_comment(out_raw)}",
        *decls,
        f"        {ret} expected = {expected_lit};",
        "",
        f"        {ret} actual = {target}.{method['name']}({', '.join(args)});",
        "",
        f"        {assertion}",
        "    }",
    ])
    return body, needs_helper


ORDER_HELPER_JAVA = '''
    // ---- helper: "any order" answers. Top-level order is always ignored; if the strict check fails, inner order is ignored too ----
    private static void assertSameElements(Object expected, Object actual) {
        if (canonicalSorted(expected, false).equals(canonicalSorted(actual, false))) return;
        assertEquals(canonicalSorted(expected, true), canonicalSorted(actual, true));
    }

    private static List<String> canonicalSorted(Object container, boolean sortInner) {
        List<String> out = children(container, sortInner);
        Collections.sort(out);
        return out;
    }

    private static List<String> children(Object container, boolean sortInner) {
        List<String> out = new ArrayList<>();
        if (container instanceof Collection) {
            for (Object e : (Collection<?>) container) out.add(canonical(e, sortInner));
        } else if (container != null && container.getClass().isArray()) {
            for (int i = 0; i < Array.getLength(container); i++) out.add(canonical(Array.get(container, i), sortInner));
        }
        return out;
    }

    private static String canonical(Object e, boolean sortInner) {
        if (e instanceof Collection || (e != null && e.getClass().isArray())) {
            List<String> parts = children(e, sortInner);
            if (sortInner) Collections.sort(parts);
            return parts.toString();
        }
        return String.valueOf(e);
    }
'''


def build_java_test_class(package_name, class_name, solution_code, statement_text, title, url,
                          entry_hint=None, is_design=False, is_starter=False):
    """JUnit 5 test class for one generated solution class."""
    method = None
    if not is_design:
        candidates = parse_java_methods(strip_java_comments_and_strings(solution_code))
        if entry_hint:
            method = next((m for m in candidates if m["name"] == entry_hint), None)
        method = method or (candidates[0] if candidates else None)

    any_order = bool(re.search(r"\bany order\b", statement_text, re.IGNORECASE))
    multi_valid = bool(re.search(r"\bany (valid|of them)\b|multiple (valid )?(answers|solutions)", statement_text, re.IGNORECASE))

    tests, skipped, needs_helper = [], [], False
    if method:
        for n, (inp, out) in enumerate(extract_examples(statement_text), 1):
            try:
                body, helper = _render_example_test(n, method, class_name, inp, out, any_order)
                tests.append(body)
                needs_helper = needs_helper or helper
            except ValueError:  # includes json.JSONDecodeError
                skipped.append((n, inp, out))

    needs_disabled_import = is_starter or not tests or bool(skipped)
    if not tests or skipped:
        notes = [f"        // Example {n}: Input: {sanitize_for_comment(i)} | Output: {sanitize_for_comment(o)}" for n, i, o in skipped]
        if method:
            sig = ", ".join(f"{t} {n}" for t, n in method["params"])
            notes.insert(0, f"        // Method under test: {method['return_type']} {method['name']}({sig})")
        elif is_design:
            notes.insert(0, "        // Design problem: build the operation sequence from the statement and assert on each result.")
        else:
            notes.insert(0, "        // Could not detect the entry method automatically.")
        reason = ("Examples use custom types (ListNode/TreeNode/...) or a design-style API - write these cases by hand"
                  if (skipped or is_design) else "No runnable example could be derived - add test cases manually")
        tests.append("\n".join([
            "    @Test",
            f'    @Disabled("{reason}")',
            "    void addMoreCases() {",
            *notes,
            "        // TODO: translate the example(s) above into assertions",
            "    }",
        ]))

    imports = ["import org.junit.jupiter.api.DisplayName;"]
    if needs_disabled_import:
        imports.append("import org.junit.jupiter.api.Disabled;")
    imports.append("import org.junit.jupiter.api.Test;")
    java_imports = ["import java.util.*;"] + (["import java.lang.reflect.Array;"] if needs_helper else [])

    header_notes = [f" * Unit tests for {{@link {class_name}}}.", f" * Problem: {to_ascii(title)} - {url}", " *",
                    " * Test cases are generated from the examples in the problem statement."]
    if multi_valid:
        header_notes.append(" * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.")
    if any_order:
        header_notes.append(" * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.")

    lines = [f"package {package_name};", "", *imports, "", *java_imports, "", "import static org.junit.jupiter.api.Assertions.*;", "",
             "/**", *header_notes, " */"]
    if is_starter:
        lines.append('@Disabled("Starter template only - implement the solution, then remove this annotation")')
    lines.append(f"class {class_name}Test {{")
    lines.append("")
    if method and not method["static"]:
        lines.extend([f"    private final {class_name} solution = new {class_name}();", ""])
    lines.append("\n\n".join(tests))
    if needs_helper:
        lines.append(ORDER_HELPER_JAVA.rstrip("\n"))
    lines.append("}")
    return "\n".join(lines) + "\n"


# ==============================================================================
# PYTHON EXTRACTION, STATEMENT AND TESTS
# ==============================================================================
def is_strictly_python(code_text):
    """Valid Python 3 with at least one function that does something; other languages fail to parse."""
    try:
        tree = ast.parse(code_text)
    except (SyntaxError, ValueError):
        return False
    return any(isinstance(n, ast.FunctionDef) and not all(isinstance(b, (ast.Pass, ast.Expr)) for b in n.body)
               for n in ast.walk(tree))


def extract_python_from_soup(soup):
    article = soup.find("article") or soup.find("div", class_="text") or soup.body
    if not article:
        return []
    found, seen = [], set()
    for tag in article.find_all(["pre", "code", "div"]):
        if tag.name == "div" and not re.search(r"syntaxhighlighter|code-block|enlighter|CodeMirror", " ".join(tag.get("class") or [])):
            continue
        if tag.name == "code" and tag.find_parent("pre"):
            continue
        code = textwrap.dedent(extract_clean_text_from_code_element(tag))
        norm = re.sub(r"\s+", "", code)
        if norm not in seen and is_strictly_python(code):
            seen.add(norm)
            found.append(code)
    return found


def statement_from_article(article):
    """Problem description and examples: everything before the first approach heading or code widget."""
    parts = []
    for tag in article.find_all(["p", "pre", "li", "h2", "h3"]):
        if tag.name in ("h2", "h3"):
            if re.search(r"approach|naive|better|optimal|expected|using|try it", tag.get_text(), re.I):
                break
            continue
        if tag.find_parent(["pre", "li"]) or (tag.name == "pre" and "Input" not in tag.get_text()):
            continue
        text = tag.get_text().replace("\xa0", " ").strip()
        if text:
            parts.append(text)
    return to_ascii("\n".join(parts))


def normalize_examples(statement):
    """GFG writes `arr[] = {1, 2}`; turn it into `arr = [1, 2]` so the values can be read."""
    def fix(match):
        return match.group(0).replace("[]", "").replace("{", "[").replace("}", "]")
    return re.sub(r"(?m)^\s*(?:Input|Output)\s*:.*$", fix, statement)


def statement_comment(statement, python=False):
    if not statement:
        return ""
    lines = [w for raw in statement.splitlines() for w in (textwrap.wrap(raw, 100) or [""])]
    if python:
        return "\n".join(f"# {l}".rstrip() for l in lines) + "\n"
    return "/**\n" + "\n".join(f" * {sanitize_for_comment(l)}".rstrip() for l in lines) + "\n */\n"


def build_python_test(stem, code, statement):
    tree = ast.parse(code)
    classes = [n for n in tree.body if isinstance(n, ast.ClassDef)]
    functions = [(None, n) for n in tree.body if isinstance(n, ast.FunctionDef)]
    functions += [(c.name, n) for c in classes for n in c.body if isinstance(n, ast.FunctionDef)]
    functions = [(c, f) for c, f in functions if f.name != "main" and not f.name.startswith("_")]
    examples = extract_examples(statement)
    tests = []
    for n, (inp, out) in enumerate(examples, 1):
        try:
            args = [json.loads(p.split("=", 1)[1]) for p in split_top_level(inp)]
            expected = json.loads(out)
        except (ValueError, IndexError):
            continue
        for cls, fn in functions:
            params = [a.arg for a in fn.args.args if a.arg != "self"]
            if len(params) == len(args):
                call = f"{stem}.{cls + '().' if cls else ''}{fn.name}({', '.join(map(repr, args))})"
                tests.append(f"def test_example{n}():\n    assert {call} == {expected!r}\n")
                break
    if not tests:
        tests.append('@pytest.mark.skip(reason="Write this case by hand: no runnable example could be generated")\n'
                     "def test_add_cases():\n    pass\n")
    return tests


# ==============================================================================
# FILES, NOTES AND INDEXES
# ==============================================================================
def write_if_missing(path, content):
    """Existing files are never overwritten, so hand edits survive."""
    if not os.path.exists(path):
        os.makedirs(os.path.dirname(path), exist_ok=True)
        with open(path, "w", encoding="utf-8") as f:
            f.write(content)


def read(path):
    with open(path, "r", encoding="utf-8", errors="ignore") as f:
        return f.read()


def topic_name(sheet_stem):
    name = re.sub(r"[^a-z0-9]+", "_", re.sub(r"^\d+_|_(easy|medium|hard)$", "", sheet_stem.lower())).strip("_")
    if not name or name[0].isdigit() or name in JAVA_KEYWORDS:
        name = f"topic_{name}"
    return name


def gfg_problem_slug(url):
    """URL slug, e.g. https://www.geeksforgeeks.org/a-boolean-matrix-question/ -> a-boolean-matrix-question"""
    parts = [p for p in urlparse(str(url)).path.split("/") if p]
    if len(parts) > 1 and parts[-1].isdigit():
        parts.pop()
    slug = re.sub(r"-+", "-", re.sub(r"[^a-z0-9-]+", "-", parts[-1].lower())).strip("-") if parts else ""
    return slug or "geeksforgeeks-problem"


def gfg_problem_title(url):
    return " ".join(w.capitalize() for w in gfg_problem_slug(url).split("-"))


def folder_name(item):
    """gfg_0001_a_boolean_matrix_question (same style as lc_0001_two_sum)"""
    return f"gfg_{item['id'].zfill(4)}_{gfg_problem_slug(item['url']).replace('-', '_')}"


def java_pkg(folder):
    """Base package; Java files live in <folder>/java, so their package is gfg.<folder>.java"""
    return f"{BASE_PACKAGE}.{folder}"


LANGS = [("java", "Java", ".java")] + ([("python", "Python", ".py")] if GENERATE_PYTHON else [])


def solution_files(directory, ext):
    if not os.path.isdir(directory):
        return []
    return sorted(os.path.join(directory, f) for f in os.listdir(directory) if f.startswith("Solution") and f.endswith(ext))


def save_solutions(item, topic, folder, problem_dir, java_codes, py_codes, statement):
    base = f"Solution{item['id'].zfill(4)}_{to_pascal_case_class_name(item['title'])}"
    title, url = item["title"], item["url"]
    for lang, codes, ext in (("java", java_codes, ".java"), ("python", py_codes, ".py")):
        directory = os.path.join(problem_dir, lang)
        os.makedirs(directory, exist_ok=True)
        if solution_files(directory, ext):
            continue
        codes = codes[:MAX_APPROACHES_PER_PROBLEM]
        for i, code in enumerate(codes, 1):
            stem = f"{base}_Approach{i}" if len(codes) > 1 else base
            if lang == "java":
                content = format_as_compilable_java(code, f"{java_pkg(topic + '.' + folder)}.java", stem, title, url,
                                                    statement_comment(statement))
            else:
                content = f"# Problem: {title}\n# Source: {url}\n\n{statement_comment(statement, True)}\n{code}\n"
            write_if_missing(os.path.join(directory, stem + ext), content)


def save_tests(item, topic, folder, problem_dir, statement):
    java_tests, py_tests = [], []
    for path in solution_files(os.path.join(problem_dir, "java"), ".java"):
        stem = Path(path).stem
        test = os.path.join(PROJECT_ROOT, "src", "test", "java", BASE_PACKAGE, topic, folder, "java", f"{stem}Test.java")
        write_if_missing(test, build_java_test_class(f"{java_pkg(topic + '.' + folder)}.java", stem, read(path),
                                                     statement, item["title"], item["url"]))
        java_tests.append(test)
    for path in solution_files(os.path.join(problem_dir, "python"), ".py"):
        stem = Path(path).stem
        test = os.path.join(PROJECT_ROOT, "src", "test", "python", topic, folder, f"{stem}_test.py")
        rel = os.path.relpath(os.path.dirname(path), os.path.dirname(test)).replace("\\", "/")
        try:
            cases = build_python_test(stem, read(path), statement)
        except SyntaxError:
            continue
        head = ("import sys\nfrom pathlib import Path\n\nimport pytest\n\n"
                f"sys.path.insert(0, str(Path(__file__).resolve().parent / {rel!r}))\n\nimport {stem}\n\n\n")
        write_if_missing(test, head + "\n\n".join(cases))
        py_tests.append(test)
    return java_tests, py_tests


def article_body(article, url, java_dir, base_name, session):
    """Article text (statement, examples, explanations) without the code listings."""
    h2t = html2text.HTML2Text()
    h2t.body_width = 0
    soup = copy.copy(article)
    for tag in soup.find_all("div", class_=re.compile(
            r"code-block|syntaxhighlighter|tab-pane|code-container|code-tab|editor|CodeMirror|enlighter|practice-widget|ide-container", re.I)):
        tag.decompose()
    for tag in soup.find_all(["gfg-tabs", "script", "style"]):
        tag.decompose()
    for tag in soup.find_all("pre"):
        if "Input" not in tag.get_text() and "Output" not in tag.get_text():
            tag.decompose()  # keep the example blocks
    download_and_rewrite_article_images(soup, url, java_dir, base_name, session)
    return re.sub(r"\n{3,}", "\n\n", h2t.handle(str(soup))).strip()


def write_notes(item, topic, folder, problem_dir, body, tests):
    for (lang, label, ext), note_tests in zip(LANGS, tests):
        directory = os.path.join(problem_dir, lang)
        path = os.path.join(directory, f"{folder}_{lang}.md")
        files = solution_files(directory, ext)
        text = body if lang == "java" else body.replace("./images/", "../java/images/")
        parts = [f"[← Back to topic](../../{topic}_README.md)", f"# {item['title']} ({label})",
                 f"**Difficulty:** {item['diff_cell']} | **Source:** [{item['url']}]({item['url']})", "---", text,
                 "---", f"## {label} Solutions"]
        if not files:
            parts.append(f"_No {label} solution was found on the page._")
        for i, file in enumerate(files, 1):
            code = re.sub(r"(?s)/\*\*.*?\*/\s*", "", read(file), count=1) if lang == "java" else read(file)
            code = strip_header_for_md(code)
            parts += [f"### Approach {i} — [`{os.path.basename(file)}`](./{os.path.basename(file)})",
                      f"```{lang}\n{code}\n```"]
        if note_tests:
            parts += ["## Tests", "\n".join(f"- [`{os.path.basename(t)}`]({make_relative_link(directory, t)})" for t in note_tests)]
        write_if_missing(path, "\n\n".join(parts) + "\n")


def table(rows, topic_dir):
    heads = ["ID", "Problem", "Difficulty", "Patterns"] + [l[1] for l in LANGS] + ["Notes"]
    lines = ["| " + " | ".join(heads) + " |", "|" + "---|" * len(heads)]
    for item, problem_dir in rows:
        def links(lang, ext):
            files = solution_files(os.path.join(problem_dir, lang), ext)
            return " · ".join(f"[A{i}]({make_relative_link(topic_dir, f)})" for i, f in enumerate(files, 1)) or "—"
        folder = os.path.basename(problem_dir)
        notes = " · ".join(f"[{label}]({make_relative_link(topic_dir, os.path.join(problem_dir, lang, f'{folder}_{lang}.md'))})"
                           for lang, label, _ in LANGS)
        cols = " | ".join(links(lang, ext) for lang, _, ext in LANGS)
        lines.append(f"| {item['id']} | [{item['title']}]({item['url']}) | {item['diff_cell']} | {item['patterns']} "
                     f"| {cols} | {notes} |")
    return "\n".join(lines) + "\n"


def is_done(problem_dir):
    folder = os.path.basename(problem_dir)
    return all(os.path.isfile(os.path.join(problem_dir, l[0], f"{folder}_{l[0]}.md")) for l in LANGS)


def write_indexes(topic, problems):
    topic_dir = os.path.join(DOCS_BASE_DIR, topic)
    rows = [(p, os.path.join(topic_dir, folder_name(p))) for p in problems]
    rows = [(p, d) for p, d in rows if is_done(d)]
    title = topic.replace("_", " ").title()
    os.makedirs(topic_dir, exist_ok=True)
    counts = []
    for level in ("easy", "medium", "hard"):
        subset = [r for r in rows if classify_difficulty_bucket(r[0]["diff_cell"]) == level]
        counts.append(f"[{level.title()} ({len(subset)})](./{topic}_{level.upper()}.md)")
        with open(os.path.join(topic_dir, f"{topic}_{level.upper()}.md"), "w", encoding="utf-8") as f:
            f.write(f"[← Back](./{topic}_README.md)\n\n# {title} — {level.title()}\n\n{table(subset, topic_dir)}")
    with open(os.path.join(topic_dir, f"{topic}_README.md"), "w", encoding="utf-8") as f:
        f.write(f"# {title}\n\n**Solved:** {len(rows)} / {len(problems)}\n\n"
                f"{' · '.join(counts)}\n\n{table(rows, topic_dir)}")


# ==============================================================================
# MAIN PIPELINE
# ==============================================================================
def process_problem(session, item, topic):
    """Returns (error, issues). error = fatal reason (nothing saved); issues = list of things missing."""
    folder = folder_name(item)
    problem_dir = os.path.join(DOCS_BASE_DIR, topic, folder)
    response, error = fetch_url_with_retry(session, item["url"])
    if response is None:
        return f"Page could not be fetched: {error}", []
    soup = BeautifulSoup(response.text, "html.parser")
    java_codes = extract_java_from_soup(soup)
    py_codes = extract_python_from_soup(soup) if GENERATE_PYTHON else []
    if (not java_codes or (GENERATE_PYTHON and not py_codes)) and USE_PLAYWRIGHT_FALLBACK:
        rendered = fetch_with_playwright(item["url"])
        if rendered:
            java_codes = java_codes or extract_java_from_soup(rendered)
            py_codes = py_codes or (extract_python_from_soup(rendered) if GENERATE_PYTHON else [])
            soup = rendered
    article = soup.find("article") or soup.find("div", class_="text") or soup.body
    if not article:
        return "Page has no article/body content", []
    if not (java_codes or py_codes):
        return "No Java" + (" or Python" if GENERATE_PYTHON else "") + " code found on page", []

    statement = normalize_examples(statement_from_article(article))
    save_solutions(item, topic, folder, problem_dir, java_codes, py_codes, statement)
    tests = save_tests(item, topic, folder, problem_dir, statement)
    body = article_body(article, item["url"], os.path.join(problem_dir, "java"), folder, session)
    write_notes(item, topic, folder, problem_dir, body, tests)

    java_n = len(solution_files(os.path.join(problem_dir, "java"), ".java"))
    py_n = len(solution_files(os.path.join(problem_dir, "python"), ".py")) if GENERATE_PYTHON else 0
    issues = []
    if not java_n:
        issues.append("No Java solution found on page")
    if GENERATE_PYTHON and not py_n:
        issues.append("No Python solution found on page")
    if java_n and not tests[0]:
        issues.append("Java test was not generated")
    if py_n and not tests[1]:
        issues.append("Python test was not generated (solution has a syntax error or no examples)")
    if not statement or "Input" not in statement:
        issues.append("No Input/Output examples found in the problem statement (tests have no cases)")
    for lang, _, _ in LANGS:
        if not os.path.isfile(os.path.join(problem_dir, lang, f"{folder}_{lang}.md")):
            issues.append(f"{lang} notes .md was not written")
    print(f"   -> {java_n} Java" + (f", {py_n} Python" if GENERATE_PYTHON else "") + " solution(s)." + (f" Missing: {len(issues)} item(s)." if issues else ""))
    return None, issues


def write_logs(topic, sheet, total, selected, skipped_rows, ok, partial, failed, existing):
    """Writes <DOCS_BASE_DIR>/<topic>/_logs/<topic>_*.txt describing everything that is missing."""
    log_dir = os.path.join(DOCS_BASE_DIR, topic, "_logs")
    os.makedirs(log_dir, exist_ok=True)
    rule = "=" * 70

    def write(name, header, blocks):
        with open(os.path.join(log_dir, f"{topic}_{name}.txt"), "w", encoding="utf-8") as f:
            f.write(f"{header}\nSheet: {sheet.name}\n{rule}\n\n" + "\n".join(blocks))

    def fmt(entries, with_reason):
        out = []
        for n, (it, why) in enumerate(entries, 1):
            out.append(f"{n}. [#{it['id']}] {it['title']}\n   Folder: {topic}/{folder_name(it)}\n   URL:    {it['url']}")
            if with_reason:
                out += [f"   - {w}" for w in why]
            out.append("")
        return out

    write("missing", f"MISSING / FAILED problems: {len(failed)} failed, {len(partial)} partial",
          ["--- FAILED (nothing saved) ---\n"] + (fmt(failed, True) or ["(none)\n"]) +
          ["\n--- PARTIAL (saved, but something is missing) ---\n"] + (fmt(partial, True) or ["(none)\n"]))
    write("skipped_rows", f"SHEET ROWS NOT PROCESSED: {len(skipped_rows)}",
          [f"{n}. line {r['line']}: {r['reason']}\n   {r['row']}\n" for n, r in enumerate(skipped_rows, 1)] or ["(none)\n"])
    write("processed", f"PROCESSED OK: {len(ok)} new, {len(existing)} already existed",
          fmt([(it, []) for it in ok], False) + ["--- already existed (skipped) ---\n"] + fmt([(it, []) for it in existing], False))
    write("summary", "SUMMARY", [
        f"Problems found in sheet : {total}",
        f"Selected this run       : {len(selected)}" + (f"  (DRY_RUN_LIMIT={DRY_RUN_LIMIT}; {total - len(selected)} not attempted)" if len(selected) < total else ""),
        f"Processed OK            : {len(ok)}",
        f"Already existed         : {len(existing)}",
        f"Partial (missing parts) : {len(partial)}",
        f"Failed                  : {len(failed)}",
        f"Sheet rows not processed: {len(skipped_rows)}",
        f"\nDetails: {log_dir}"])
    print(f"   Logs written to {log_dir} (failed={len(failed)}, partial={len(partial)}, skipped rows={len(skipped_rows)})")


def process_excel():
    workbook_path = Path(EXCEL_FILE)
    if not workbook_path.is_file():
        print(f"ERROR: Excel file not found at: {EXCEL_FILE}")
        return

    topics = load_problems_from_excel(workbook_path)
    print(f"Found {sum(len(p) for p, _ in topics.values())} problems in {len(topics)} category(ies):")
    for topic, (problems, skipped_rows) in topics.items():
        print(f"   {topic}: {len(problems)} problems, {len(skipped_rows)} rows skipped")

    session = create_http_session()
    for topic, (problems, skipped_rows) in topics.items():
        selected = problems if DRY_RUN_LIMIT is None else problems[:DRY_RUN_LIMIT]
        ok, partial, failed, existing = [], [], [], []
        try:
            for pos, item in enumerate(selected, 1):
                print(f"[{topic} {pos}/{len(selected)}] #{item['id']} {item['title']}")
                if SKIP_IF_EXISTS and is_done(os.path.join(DOCS_BASE_DIR, topic, folder_name(item))):
                    print("   -> Already exists -> skipped.")
                    existing.append(item)
                    continue
                try:
                    error, issues = process_problem(session, item, topic)
                except Exception as exc:  # one bad page must not stop the whole run
                    error, issues = f"Unexpected error: {type(exc).__name__}: {exc}", []
                if error:
                    print(f"   -> {error}")
                    failed.append((item, [error]))
                elif issues:
                    partial.append((item, issues))
                else:
                    ok.append(item)
                time.sleep(random.uniform(MIN_DELAY, MAX_DELAY))
        finally:
            write_indexes(topic, problems)
            write_logs(topic, workbook_path, len(problems), selected, skipped_rows, ok, partial, failed, existing)


if __name__ == "__main__":
    process_excel()
    print("\nDone! Notes and solutions are in " + DOCS_BASE_DIR + ", tests in src/test/.")

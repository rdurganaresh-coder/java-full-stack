"""
Scans what leetcode_topic_organizer.py generated and compares it with the problem sheet,
so you get ONE complete list of everything that is missing. Nothing is downloaded or changed
(it only reads), so it is safe to run at any time, even while the organizer is running.

Output (in <DOCS_BASE_DIR>\\_logs\\):
    scan_missing.txt   readable report grouped by problem
    scan_missing.csv   same data for Excel (id, title, severity, issue, folder, url)
    scan_summary.txt   counts per kind of problem
"""
import csv
import os
import re
from collections import Counter, defaultdict
from pathlib import Path
from urllib.parse import urlparse

# ==============================================================================
# CONFIGURATION (same values as leetcode_topic_organizer.py)
# ==============================================================================
INPUT_MD_PATH = r"D:\rdurganaresh-coder_Github\java-full-stack\dsa\leetcode\algomap_problems.md"
PROJECT_ROOT = r"D:\rdurganaresh-coder_Github\java-full-stack\dsa\leetcode"
DOCS_BASE_DIR = os.path.join(PROJECT_ROOT, "src", "main", "java", "leetcode")
BASE_PACKAGE = "leetcode"

CHECK_PYTHON = True      # ADD_PYTHON_SOLUTIONS in the organizer
CHECK_TESTS = True       # GENERATE_TEST_CLASSES in the organizer
CHECK_STATEMENT = True   # flag solution files / notes that have no problem statement
CHECK_IMAGES = True      # flag local image links in the notes that point to missing files

# Topic folders / orphan folders: folders on disk whose id is not in the sheet are listed as INFO.
REPORT_ORPHANS = True

MISSING, WARN, INFO = "MISSING", "WARN", "INFO"


# ==============================================================================
# SHEET PARSER (same rules as the organizer)
# ==============================================================================
def normalize_leetcode_url(raw_url):
    fixed = re.sub(r"https?://leetcode\.com/problems/+problems/", "https://leetcode.com/problems/", raw_url.strip())
    parts = [p for p in urlparse(fixed).path.split("/") if p]
    if len(parts) >= 2 and parts[0] == "problems":
        return f"https://leetcode.com/problems/{parts[1]}/", parts[1]
    return fixed, ""


def parse_sheet(md_path):
    with open(md_path, "r", encoding="utf-8", errors="ignore") as f:
        lines = f.readlines()
    ref_map = {}
    for raw in lines:
        m = re.match(r"^\[([^\]]+)\]:\s*(https?://\S+)\s*$", raw.strip())
        if m:
            ref_map[m.group(1).strip()] = m.group(2).strip()

    link_re = re.compile(r"\[([^\]]+)\](?:\((https?://[^\s)]+)\)|\[([^\]]+)\])")
    problems, skipped, seen = [], [], set()
    for idx, raw in enumerate(lines):
        s = raw.strip()
        if not s.startswith("|") or set(s.replace("|", "").replace(":", "").replace("-", "").strip()) == set():
            continue
        cells = [c.strip() for c in s.split("|")[1:-1]]
        if len(cells) < 4 or cells[0].upper() == "ID":
            continue
        id_clean = re.sub(r"\D", "", cells[0])
        if not id_clean:
            skipped.append((idx + 1, "row has no numeric ID", " | ".join(cells)))
            continue
        m_title = link_re.search(cells[1])
        title = m_title.group(1).strip() if m_title else cells[1].strip()
        raw_url = ""
        for cell in cells:
            m = link_re.search(cell)
            if m:
                cand = m.group(2) if m.group(2) else ref_map.get(m.group(3), "")
                if "leetcode.com" in cand.lower():
                    raw_url = cand
                    break
        if not raw_url:
            skipped.append((idx + 1, "no leetcode.com link (or undefined [ref])", " | ".join(cells)))
            continue
        url, slug = normalize_leetcode_url(raw_url)
        if not slug:
            skipped.append((idx + 1, "could not read the problem slug from the URL", raw_url))
            continue
        if slug in seen:
            skipped.append((idx + 1, "duplicate slug (listed earlier in the sheet)", f"{title} -> {url}"))
            continue
        seen.add(slug)
        problems.append({"id": id_clean, "padded": id_clean.zfill(4), "title": title, "slug": slug, "url": url})
    return problems, skipped


# ==============================================================================
# DISK HELPERS
# ==============================================================================
def read(path):
    try:
        with open(path, "r", encoding="utf-8", errors="ignore") as f:
            return f.read()
    except OSError:
        return ""


def list_files(directory, prefix, ext):
    if not os.path.isdir(directory):
        return []
    return sorted(f for f in os.listdir(directory)
                  if f.startswith(prefix) and f.endswith(ext) and not f.endswith(("Test" + ext, "_test" + ext)))


def strip_comments(code):
    code = re.sub(r"/\*.*?\*/", "", code, flags=re.S)
    code = re.sub(r"(?m)(//|--|#).*$", "", code)
    return code


def is_stub(code, kind):
    """Starter template / empty body, i.e. no real solution was found."""
    if "Starter Template" in code:
        return True
    body = strip_comments(code)
    if kind == "sql":
        return len([ln for ln in body.splitlines() if ln.strip()]) == 0
    if kind == "python":
        return "def " not in body
    hits = re.findall(r"\b(return|for|while|if|switch|new|int|long|String|boolean|char|double|Map|HashMap|Set|HashSet|List|ArrayList)\b", body)
    return len(hits) < 2


def find_folders(topic_dirs):
    """{padded id: [(topic, folder_path), ...]} for every lc_<id>_* folder."""
    found = defaultdict(list)
    for topic in topic_dirs:
        for name in sorted(os.listdir(os.path.join(DOCS_BASE_DIR, topic))):
            m = re.match(r"^lc_(\d+)_", name)
            if m and os.path.isdir(os.path.join(DOCS_BASE_DIR, topic, name)):
                found[m.group(1).zfill(4)].append((topic, os.path.join(DOCS_BASE_DIR, topic, name)))
    return found


def test_file(topic, folder, lang_dir, stem, ext_pattern):
    base = os.path.join(PROJECT_ROOT, "src", "test")
    if ext_pattern == "java":
        return os.path.join(base, "java", BASE_PACKAGE, topic, folder, "java", f"{stem}Test.java")
    if ext_pattern == "python":
        return os.path.join(base, "python", topic, folder, f"{stem}_test.py")
    return os.path.join(base, "sql", topic, folder, f"{stem}Test.sql")


def broken_images(md_path):
    text, base, bad = read(md_path), os.path.dirname(md_path), []
    for target in re.findall(r"!\[[^\]]*\]\(([^)\s]+)\)", text):
        if re.match(r"^[a-z]+://", target) or target.startswith("data:"):
            continue
        if not os.path.exists(os.path.normpath(os.path.join(base, target.replace("%20", " ")))):
            bad.append(target)
    return bad


# ==============================================================================
# CHECKS FOR ONE PROBLEM
# ==============================================================================
def check_problem(p, locations):
    issues = []  # (severity, text)
    if not locations:
        return [(MISSING, "No folder found (never processed, or the page/API request failed)")], ""
    if len(locations) > 1:
        issues.append((WARN, "Folder exists in several topics: " + ", ".join(t for t, _ in locations)))
    topic, pdir = locations[0]
    folder = os.path.basename(pdir)
    prefix = f"Solution{p['padded']}_"

    is_sql = os.path.isdir(os.path.join(pdir, "sql")) and not os.path.isdir(os.path.join(pdir, "java"))
    kind, ext = ("sql", ".sql") if is_sql else ("java", ".java")
    code_dir = os.path.join(pdir, kind)

    if not os.path.isdir(code_dir):
        issues.append((MISSING, f"'{kind}' folder is missing"))
        return issues, f"{topic}/{folder}"

    # --- notes
    notes = os.path.join(code_dir, f"{folder}_{kind}.md")
    if not os.path.isfile(notes):
        issues.append((MISSING, f"Notes file missing: {kind}/{folder}_{kind}.md"))
    elif os.path.getsize(notes) < 200:
        issues.append((MISSING, f"Notes file is empty/too small: {kind}/{folder}_{kind}.md"))
    else:
        text = read(notes)
        if CHECK_STATEMENT and "Full problem description requires LeetCode Premium" in text:
            issues.append((WARN, "Problem statement missing in notes (premium-only problem or statement fetch failed)"))
        if CHECK_IMAGES:
            bad = broken_images(notes)
            if bad:
                issues.append((WARN, f"{len(bad)} image link(s) in notes point to missing files, e.g. {bad[0]}"))

    # --- solutions
    sols = list_files(code_dir, prefix, ext)
    if not sols:
        issues.append((MISSING, f"No {ext} solution files (Solution{p['padded']}_*{ext})"))
    else:
        real = 0
        for fn in sols:
            code = read(os.path.join(code_dir, fn))
            if is_stub(code, kind):
                issues.append((MISSING, f"{kind}/{fn} is only a starter template / empty (no real solution found)"))
            else:
                real += 1
                if CHECK_STATEMENT and "[PROBLEM STATEMENT]" not in code:
                    issues.append((WARN, f"{kind}/{fn} has no problem statement comment"))
        if not real:
            issues.append((MISSING, "No real solution exists, only starter templates"))

        # --- tests
        if CHECK_TESTS:
            for fn in sols:
                stem = fn[:-len(ext)]
                if not os.path.isfile(test_file(topic, folder, code_dir, stem, kind)):
                    sev = INFO if kind == "sql" else WARN
                    issues.append((sev, f"Test missing for {fn}" + (" (SQL tests are only built from example tables)" if kind == "sql" else "")))

    # --- python
    if CHECK_PYTHON and not is_sql:
        py_dir = os.path.join(pdir, "python")
        py_sols = list_files(py_dir, prefix, ".py")
        if not py_sols:
            issues.append((WARN, "No Python solution (python/ folder missing or empty)"))
        else:
            if not os.path.isfile(os.path.join(py_dir, f"{folder}_python.md")):
                issues.append((WARN, f"Python notes missing: python/{folder}_python.md"))
            for fn in py_sols:
                if is_stub(read(os.path.join(py_dir, fn)), "python"):
                    issues.append((WARN, f"python/{fn} looks empty (no def found)"))
                if CHECK_TESTS and not os.path.isfile(test_file(topic, folder, py_dir, fn[:-3], "python")):
                    issues.append((WARN, f"Python test missing for {fn}"))
    return issues, f"{topic}/{folder}"


# ==============================================================================
# MAIN
# ==============================================================================
def main():
    if not os.path.isfile(INPUT_MD_PATH):
        print(f"ERROR: sheet not found: {INPUT_MD_PATH}")
        return
    if not os.path.isdir(DOCS_BASE_DIR):
        print(f"ERROR: output folder not found: {DOCS_BASE_DIR}")
        return

    problems, skipped = parse_sheet(INPUT_MD_PATH)
    topic_dirs = sorted(d for d in os.listdir(DOCS_BASE_DIR)
                        if os.path.isdir(os.path.join(DOCS_BASE_DIR, d)) and not d.startswith(("_", ".")))
    found = find_folders(topic_dirs)
    print(f"Sheet: {len(problems)} problems | topic folders on disk: {len(topic_dirs)} | problem folders: {sum(len(v) for v in found.values())}")

    results, rows = [], []
    for p in problems:
        issues, where = check_problem(p, found.get(p["padded"], []))
        results.append((p, where, issues))
        for sev, text in issues:
            rows.append([p["id"], p["title"], sev, text, where, p["url"]])

    sheet_ids = {p["padded"] for p in problems}
    orphans = sorted((pid, t, os.path.basename(d)) for pid, locs in found.items() if pid not in sheet_ids for t, d in locs) if REPORT_ORPHANS else []

    # ---- report
    log_dir = os.path.join(DOCS_BASE_DIR, "_logs")
    os.makedirs(log_dir, exist_ok=True)
    rule = "=" * 78
    ok = [r for r in results if not r[2]]
    by_sev = {s: [r for r in results if any(i[0] == s for i in r[2])] for s in (MISSING, WARN, INFO)}

    with open(os.path.join(log_dir, "scan_missing.txt"), "w", encoding="utf-8") as f:
        f.write(f"LEETCODE SCAN - sheet: {os.path.basename(INPUT_MD_PATH)}\n{rule}\n")
        f.write(f"Problems in sheet      : {len(problems)}\n")
        f.write(f"Fully complete         : {len(ok)}\n")
        f.write(f"With MISSING items     : {len(by_sev[MISSING])}   (no folder / no real solution / no notes)\n")
        f.write(f"With WARNINGS only     : {len([r for r in by_sev[WARN] if r not in by_sev[MISSING]])}   (tests, python, statement, images)\n")
        f.write(f"Sheet rows not read    : {len(skipped)}\n{rule}\n\n")
        for sev, title in ((MISSING, "A. MISSING - must be re-processed"), (WARN, "B. WARNINGS - incomplete extras")):
            group = [r for r in results if any(i[0] == sev for i in r[2]) and (sev == MISSING or r not in by_sev[MISSING])]
            f.write(f"{title}  ({len(group)} problems)\n{'-' * 78}\n")
            for n, (p, where, issues) in enumerate(group, 1):
                f.write(f"{n}. [#{p['id']}] {p['title']}\n   {where or '(no folder)'}\n   {p['url']}\n")
                for s, text in issues:
                    if s == sev or sev == MISSING:
                        f.write(f"   - [{s}] {text}\n")
                f.write("\n")
            if not group:
                f.write("(none)\n\n")
        f.write(f"C. SHEET ROWS NOT READ  ({len(skipped)})\n{'-' * 78}\n")
        for line, why, text in skipped:
            f.write(f"line {line}: {why}\n   {text}\n")
        if not skipped:
            f.write("(none)\n")
        if orphans:
            f.write(f"\nD. FOLDERS ON DISK WHOSE ID IS NOT IN THE SHEET  ({len(orphans)})\n{'-' * 78}\n")
            for pid, t, name in orphans:
                f.write(f"{t}/{name}\n")

    with open(os.path.join(log_dir, "scan_missing.csv"), "w", encoding="utf-8-sig", newline="") as f:
        w = csv.writer(f)
        w.writerow(["id", "title", "severity", "issue", "folder", "url"])
        w.writerows(rows)

    def kind_of(text):
        text = re.sub(r"\S*Solution\d+\S*", "<file>", text)
        text = re.sub(r"^\d+ image link", "N image link", text)
        return text.split(":")[0].split(" (")[0].split(", e.g.")[0]
    kinds = Counter(kind_of(r[3]) for r in rows)
    with open(os.path.join(log_dir, "scan_summary.txt"), "w", encoding="utf-8") as f:
        f.write(f"Problems in sheet: {len(problems)}\nComplete: {len(ok)}\n"
                f"With MISSING: {len(by_sev[MISSING])}\nWith WARN: {len(by_sev[WARN])}\n\nIssue kinds:\n")
        for text, n in kinds.most_common():
            f.write(f"{n:>5}  {text}\n")

    print(f"Complete: {len(ok)} | MISSING: {len(by_sev[MISSING])} | WARN: {len(by_sev[WARN])} | sheet rows not read: {len(skipped)}")
    print(f"Reports written to {log_dir}")
    print("  scan_missing.txt  (read this)   scan_missing.csv   scan_summary.txt")


if __name__ == "__main__":
    main()

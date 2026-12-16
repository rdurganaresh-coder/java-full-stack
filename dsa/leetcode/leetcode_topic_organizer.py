import ast
import os
import re
import sys
import json
import time
import ctypes
import random
import subprocess
import textwrap
import unicodedata
from pathlib import Path
from urllib.parse import urljoin, urlparse, quote
import requests
from requests.adapters import HTTPAdapter
from urllib3.util.retry import Retry
from bs4 import BeautifulSoup
import html2text

# ==============================================================================
# CONFIGURATION
# ==============================================================================
INPUT_MD_PATH = r"D:\rdurganaresh-coder_Github\java-full-stack\dsa\leetcode\algomap_problems.md"

PROJECT_ROOT = r"D:\rdurganaresh-coder_Github\java-full-stack\dsa\leetcode"

# Save generated Java packages inside Maven's standard source directory: src/main/java/leetcode
DOCS_BASE_DIR = os.path.join(PROJECT_ROOT, "src", "main", "java", "leetcode")
BASE_PACKAGE = "leetcode"


DRY_RUN_LIMIT = None
PREVENT_SLEEP_AND_SCREEN_LOCK = True

GENERATE_DIFFICULTY_SHEETS = True
SKIP_IF_EXISTS = True
MAX_APPROACHES_PER_PROBLEM = 3
ADD_PYTHON_SOLUTIONS = True        # Python solutions next to Java (database problems stay SQL only)
ADD_EXPLANATIONS = True            # add the author's written explanation above each approach in the .md notes

# Problem statement + tests
EMBED_STATEMENT_IN_SOURCE = True   # put the problem statement as a comment above every solution class / SQL query
GENERATE_TEST_CLASSES = True       # create a JUnit 5 test class next to every Java solution class
OVERWRITE_TESTS = False            # never clobber test files you have edited by hand
ADD_JAVA_UTIL_IMPORT = True        # add `import java.util.*;` so List/Map/etc. compile (LeetCode snippets omit it)

REQUEST_TIMEOUT = (10, 45)
MAX_RETRIES = 4
MIN_DELAY = 1.2
MAX_DELAY = 2.5

LEETCODE_GRAPHQL_URL = "https://leetcode.com/graphql"

# ==============================================================================
# PREVENT SYSTEM SLEEP & SCREEN LOCK (WINDOWS / MACOS / LINUX)
# ==============================================================================
class KeepAwakeManager:
    """Prevents OS sleep, idle suspension, and display/screen lock while active."""
    ES_CONTINUOUS = 0x80000000
    ES_SYSTEM_REQUIRED = 0x00000001
    ES_DISPLAY_REQUIRED = 0x00000002

    def __init__(self, enabled=True):
        self.enabled = enabled
        self._proc = None

    def __enter__(self):
        if not self.enabled:
            return self
        try:
            if sys.platform == "win32":
                ctypes.windll.kernel32.SetThreadExecutionState(
                    self.ES_CONTINUOUS | self.ES_SYSTEM_REQUIRED | self.ES_DISPLAY_REQUIRED
                )
                print("[KeepAwake] Windows sleep & screen lock inhibited while script runs.")
            elif sys.platform == "darwin":
                self._proc = subprocess.Popen(["caffeinate", "-dims", "-w", str(os.getpid())])
                print("[KeepAwake] macOS caffeinate started.")
            elif sys.platform.startswith("linux"):
                self._proc = subprocess.Popen([
                    "systemd-inhibit", "--what=idle:sleep", "--who=LeetCodeScraper",
                    "--why=Scraping LeetCode problems", "sleep", "infinity"
                ])
                print("[KeepAwake] Linux systemd-inhibit started.")
        except Exception as e:
            print(f"[KeepAwake] Warning: could not set wake lock ({e}).")
        return self

    def pulse(self):
        if not self.enabled:
            return
        if sys.platform == "win32":
            try:
                ctypes.windll.kernel32.SetThreadExecutionState(
                    self.ES_CONTINUOUS | self.ES_SYSTEM_REQUIRED | self.ES_DISPLAY_REQUIRED
                )
            except Exception:
                pass

    def __exit__(self, exc_type, exc_val, exc_tb):
        if not self.enabled:
            return
        try:
            if sys.platform == "win32":
                ctypes.windll.kernel32.SetThreadExecutionState(self.ES_CONTINUOUS)
                print("[KeepAwake] Restored normal Windows power/screen lock settings.")
            elif self._proc is not None:
                self._proc.terminate()
                self._proc = None
                print("[KeepAwake] Released system wake lock.")
        except Exception:
            pass


# ==============================================================================
# TOPIC BUCKET ROUTING
# ==============================================================================
TOPIC_FOLDER_PRIORITY = [
    ("arrays", "Arrays, Hashing & Greedy", "🔢", "Arrays, HashMaps, Sorting, Prefix Sum, Greedy",
     {"Array", "Hash Table", "Sorting", "Greedy", "Prefix Sum", "Counting", "Divide and Conquer", "Simulation", "Enumeration", "Bucket Sort", "Radix Sort", "Counting Sort", "Quickselect", "Merge Sort", "Line Sweep", "Recursion", "Brainteaser", "Interactive", "Randomized", "Rejection Sampling", "Reservoir Sampling", "Concurrency", "Shell"}),
    ("strings", "Strings", "🔤", "String Manipulation, Rolling Hash, Pattern Matching",
     {"String", "String Matching", "Rolling Hash", "Suffix Array"}),
    ("two_pointers", "Sliding Window & Two Pointers", "🪟", "Two Pointers, Fixed & Dynamic Sliding Windows",
     {"Sliding Window", "Two Pointers"}),
    ("stacks_queues", "Stacks & Queues", "📚", "Monotonic Stack, Deque, Expression Evaluation",
     {"Stack", "Queue", "Monotonic Stack", "Monotonic Queue"}),
    ("binary_search", "Binary Search", "🔍", "Sorted Arrays, Search Space Reduction, Rotated Arrays",
     {"Binary Search"}),
    ("linked_list", "Linked Lists", "🔗", "Reversal, Fast/Slow Pointers, Merge, Cycle Detection",
     {"Linked List", "Doubly-Linked List"}),
    ("trees", "Trees & Tries", "🌳", "DFS/BFS Traversals, BST, Segment Trees, Tries",
     {"Tree", "Binary Tree", "Binary Search Tree", "Trie", "Segment Tree", "Binary Indexed Tree"}),
    ("heaps", "Heaps & Priority Queues", "⛰️", "Top-K Elements, Two Heaps, Scheduling",
     {"Heap (Priority Queue)"}),
    ("backtracking", "Backtracking", "🔙", "Subsets, Permutations, Combinations, Constraint Search",
     {"Backtracking"}),
    ("graphs", "Graphs & Shortest Path", "🕸️", "BFS/DFS, Dijkstra, Topological Sort, Union Find",
     {"Graph", "Topological Sort", "Shortest Path", "Union Find", "Minimum Spanning Tree", "Eulerian Circuit", "Strongly Connected Component", "Biconnected Component"}),
    ("dp", "Dynamic Programming", "🧠", "1D/2D DP, Knapsack, Subsequences, Memoization",
     {"Dynamic Programming", "Memoization"}),
    ("math_bits", "Bit Manipulation & Math", "🧮", "Bitwise XOR/Masks, Number Theory, Combinatorics",
     {"Bit Manipulation", "Math", "Number Theory", "Geometry", "Combinatorics", "Game Theory", "Probability and Statistics", "Bitmask"}),
    ("matrix", "Matrices & Grids", "▦", "2D Grid Traversal, Matrix Rotation, Prefix Sums",
     {"Matrix"}),
    ("design", "Design & Data Structures", "🏗️", "LRU/LFU Cache, Iterators, Custom Data Streams",
     {"Design", "Data Stream", "Iterator", "Ordered Set"}),
    ("sql", "SQL & Database", "🗄️", "Joins, Window Functions, Aggregations, Subqueries",
     {"Database"}),
]

TOPIC_MATCH_ORDER = [
    "sql", "trees", "graphs", "dp", "backtracking", "linked_list",
    "heaps", "stacks_queues", "binary_search", "two_pointers",
    "matrix", "design", "math_bits", "strings", "arrays"
]

TOPIC_META_MAP = {
    folder: (display, emoji, focus, tags)
    for folder, display, emoji, focus, tags in TOPIC_FOLDER_PRIORITY
}

USER_AGENTS = [
    "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36",
    "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:128.0) Gecko/20100101 Firefox/128.0",
    "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/125.0.0.0 Safari/537.36",
]

NON_JAVA_SIGNATURES = [
    "#include", "using namespace std", "std::", "cout <<", "cin >>", "nullptr",
    "def ", "elif ", "import numpy", "import pandas", "self.", "__init__", "print(",
    "Console.Write", "using System", "console.log", "const ", "===", "=>", "<?php", "func "
]

JAVA_REGEX_PATTERNS = [
    r"\bpublic\s+class\b",
    r"\bclass\s+Solution\b",
    r"\bpublic\s+[\w<>\[\]]+\s+[a-zA-Z0-9_]+\s*\(",
    r"\bArrayList\s*<",
    r"\bHashMap\s*<",
]

SQL_KEYWORDS_RE = re.compile(
    r"\b(SELECT|WITH|INSERT|UPDATE|DELETE|CREATE\s+TABLE|CREATE\s+FUNCTION|ALTER\s+TABLE|DROP\s+TABLE)\b",
    re.IGNORECASE
)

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


# ==============================================================================
# HTTP SESSION & GRAPHQL / MULTI-SOURCE FETCHERS
# ==============================================================================
def create_http_session():
    session = requests.Session()
    retry_strategy = Retry(
        total=MAX_RETRIES,
        backoff_factor=2,
        status_forcelist=[429, 500, 502, 503, 504],
        allowed_methods=["GET", "POST"]
    )
    adapter = HTTPAdapter(max_retries=retry_strategy)
    session.mount("https://", adapter)
    session.mount("http://", adapter)
    try:
        session.get("https://leetcode.com/problemset/", headers={"User-Agent": USER_AGENTS[0]}, timeout=15)
    except Exception:
        pass
    return session


def post_leetcode_graphql(session, query, variables, referer_url):
    last_err = "Unknown error"
    for attempt in range(1, MAX_RETRIES + 1):
        csrf_token = session.cookies.get("csrftoken", "")
        headers = {
            "User-Agent": random.choice(USER_AGENTS),
            "Content-Type": "application/json",
            "Accept": "*/*",
            "Referer": referer_url,
            "Origin": "https://leetcode.com",
        }
        if csrf_token:
            headers["x-csrftoken"] = csrf_token

        try:
            resp = session.post(
                LEETCODE_GRAPHQL_URL,
                json={"query": query, "variables": variables},
                headers=headers,
                timeout=REQUEST_TIMEOUT
            )
            if resp.status_code == 200:
                data = resp.json()
                if "errors" not in data:
                    return data.get("data"), None
                last_err = str(data["errors"])
            else:
                last_err = f"HTTP {resp.status_code}"
        except Exception as e:
            last_err = f"{type(e).__name__}: {e}"

        if attempt < MAX_RETRIES:
            time.sleep(attempt * 2 + random.uniform(0.5, 1.5))

    return None, last_err


def fetch_problem_details(session, slug, clean_url):
    full_query = """
    query questionData($titleSlug: String!) {
      question(titleSlug: $titleSlug) {
        questionFrontendId
        title
        difficulty
        isPaidOnly
        content
        topicTags {
          name
        }
        codeSnippets {
          lang
          langSlug
          code
        }
        solution {
          content
          canSeeDetail
        }
      }
    }
    """
    data, err = post_leetcode_graphql(session, full_query, {"titleSlug": slug}, clean_url)
    q = (data or {}).get("question") or {}
    if q.get("content") or q.get("isPaidOnly"):
        return data, err

    # The heavy query (with `solution { ... }`) is the one LeetCode most often rejects.
    # Retry with a minimal query so the problem statement still comes through.
    lean_query = """
    query questionData($titleSlug: String!) {
      question(titleSlug: $titleSlug) {
        questionFrontendId
        title
        difficulty
        isPaidOnly
        content
        topicTags { name }
        codeSnippets { lang langSlug code }
      }
    }
    """
    data2, err2 = post_leetcode_graphql(session, lean_query, {"titleSlug": slug}, clean_url)
    if (data2 or {}).get("question"):
        # keep the editorial from the first call if it had one
        if q.get("solution") and not data2["question"].get("solution"):
            data2["question"]["solution"] = q["solution"]
        return data2, None
    return data, (err or err2)


def fetch_statement_from_page_meta(session, slug):
    """Last-resort: LeetCode's page <meta> description (a short summary, NOT the full statement)."""
    try:
        resp = session.get(
            f"https://leetcode.com/problems/{slug}/description/",
            headers={"User-Agent": random.choice(USER_AGENTS)},
            timeout=(10, 20),
        )
        if resp.status_code != 200:
            return ""
        soup = BeautifulSoup(resp.text, "html.parser")
        tag = soup.find("meta", attrs={"property": "og:description"}) or soup.find("meta", attrs={"name": "description"})
        text = (tag.get("content") if tag else "") or ""
        return f"<p>{text.strip()}</p>" if text.strip() else ""
    except Exception:
        return ""


def fetch_community_solutions(session, slug, clean_url, is_sql=False, limit=8, lang="java"):
    list_query = """
    query ugcArticleSolutionArticles(
      $questionSlug: String!,
      $orderBy: ArticleOrderByEnum,
      $userInput: String,
      $tagSlugs: [String!],
      $skip: Int,
      $first: Int
    ) {
      ugcArticleSolutionArticles(
        questionSlug: $questionSlug
        orderBy: $orderBy
        userInput: $userInput
        tagSlugs: $tagSlugs
        skip: $skip
        first: $first
      ) {
        edges {
          node {
            topicId
            title
          }
        }
      }
    }
    """
    tag_slugs = ["mysql"] if is_sql else [lang]
    variables = {
        "questionSlug": slug,
        "orderBy": "MOST_VOTES",
        "userInput": "",
        "tagSlugs": tag_slugs,
        "skip": 0,
        "first": limit,
    }
    data, _ = post_leetcode_graphql(session, list_query, variables, f"{clean_url}solutions/")
    if not data or not data.get("ugcArticleSolutionArticles"):
        return []

    edges = data["ugcArticleSolutionArticles"].get("edges") or []
    detail_query = """
    query ugcArticleSolutionArticle($topicId: ID!) {
      ugcArticleSolutionArticle(topicId: $topicId) {
        title
        content
      }
    }
    """
    articles = []
    for edge in edges:
        node = edge.get("node") or {}
        t_id = node.get("topicId")
        if not t_id:
            continue
        art_data, _ = post_leetcode_graphql(
            session, detail_query, {"topicId": str(t_id)}, f"{clean_url}solutions/{t_id}/"
        )
        if art_data and art_data.get("ugcArticleSolutionArticle"):
            article = art_data["ugcArticleSolutionArticle"]
            article["topicId"] = t_id
            articles.append(article)
        time.sleep(0.3)

    return articles


def fetch_walkccc_approaches(session, padded_id, is_sql=False):
    ext = "sql" if is_sql else "java"
    raw_url = f"https://raw.githubusercontent.com/walkccc/LeetCode/main/solutions/{padded_id}/{padded_id}.{ext}"
    try:
        resp = session.get(raw_url, headers={"User-Agent": random.choice(USER_AGENTS)}, timeout=(10, 20))
        if resp.status_code != 200 or not resp.text.strip():
            return []

        raw_code = resp.text.strip()
        if is_sql:
            # Split multiple SQL queries separated by semicolons or approach comments
            parts = re.split(r"(?m)(?=^(?:--\s*Approach|/\*))", raw_code)
            approaches = []
            for part in parts:
                chunk = part.strip()
                if is_strictly_sql(chunk):
                    label_match = re.search(r"(?:Approach\s*\d+\s*[:.-]?\s*)([^\n\r*]+)", chunk, re.IGNORECASE)
                    label = label_match.group(1).strip() if label_match else f"SQL Query #{len(approaches) + 1}"
                    approaches.append({"label": label, "code": chunk})
            if not approaches and is_strictly_sql(raw_code):
                approaches.append({"label": "Optimal SQL Query", "code": raw_code})
            return approaches

        parts = re.split(r"(?m)(?=^(?://\s*Approach|/\*|class\s+Solution))", raw_code)
        approaches = []
        buffer_comment = ""

        for part in parts:
            chunk = part.strip()
            if not chunk:
                continue
            if not re.search(r"\bclass\s+Solution\b", chunk):
                buffer_comment = (buffer_comment + "\n" + chunk).strip()
                continue

            full_chunk = (buffer_comment + "\n" + chunk).strip() if buffer_comment else chunk
            buffer_comment = ""

            label_match = re.search(r"(?:Approach\s*\d+\s*[:.-]?\s*)([^\n\r*]+)", full_chunk, re.IGNORECASE)
            label = label_match.group(1).strip() if label_match else f"Java Solution #{len(approaches) + 1}"
            if is_strictly_java(full_chunk):
                approaches.append({"label": label, "code": full_chunk})

        if not approaches and is_strictly_java(raw_code):
            approaches.append({"label": "Optimal Java Solution", "code": raw_code})

        return approaches
    except Exception:
        return []


def fetch_neetcode_solution(session, padded_id, slug, is_sql=False):
    if is_sql:
        raw_url = f"https://raw.githubusercontent.com/neetcode-gh/leetcode/main/sql/{padded_id}-{slug}.sql"
        try:
            resp = session.get(raw_url, headers={"User-Agent": random.choice(USER_AGENTS)}, timeout=(10, 20))
            if resp.status_code == 200 and is_strictly_sql(resp.text):
                return [{"label": "NeetCode Optimal SQL", "code": resp.text.strip()}]
        except Exception:
            pass
        return []

    raw_url = f"https://raw.githubusercontent.com/neetcode-gh/leetcode/main/java/{padded_id}-{slug}.java"
    try:
        resp = session.get(raw_url, headers={"User-Agent": random.choice(USER_AGENTS)}, timeout=(10, 20))
        if resp.status_code == 200 and is_strictly_java(resp.text):
            return [{"label": "NeetCode Optimal Java", "code": resp.text.strip()}]
    except Exception:
        pass
    return []


# ==============================================================================
# TOPIC ROUTING, NAMING & RELATIVE LINK HELPERS
# ==============================================================================
def route_problem_to_topic_folder(topic_tags):
    tag_set = set(topic_tags or [])
    for folder_name in TOPIC_MATCH_ORDER:
        display_name, _, _, matched_tags = TOPIC_META_MAP[folder_name]
        if tag_set & matched_tags:
            return folder_name, display_name
    return "arrays", "Arrays, Hashing & Greedy"


def normalize_leetcode_url(raw_url):
    fixed = re.sub(r"https?://leetcode\.com/problems/+problems/", "https://leetcode.com/problems/", raw_url.strip())
    parsed = urlparse(fixed)
    parts = [p for p in parsed.path.split("/") if p]
    if len(parts) >= 2 and parts[0] == "problems":
        slug = parts[1]
        return f"https://leetcode.com/problems/{slug}/", slug
    return fixed, ""


def to_pascal_case_class_name(title):
    words = re.findall(r"[a-zA-Z0-9]+", str(title))
    class_name = "".join(word.capitalize() for word in words)[:60]
    if not class_name or class_name[0].isdigit():
        class_name = f"Problem{class_name}"
    if class_name.lower() in JAVA_KEYWORDS:
        class_name = f"{class_name}Solution"
    return class_name


def sanitize_lc_package_folder(padded_id, title):
    clean_words = re.findall(r"[a-zA-Z0-9]+", str(title).lower())
    slug_part = "_".join(clean_words)
    return f"lc_{padded_id}_{slug_part}"[:70].rstrip("_")


def test_dir_for(source_path):
    """solutions/<topic>/<problem>/ -> the matching folder under src/test/ (created if needed)."""
    rel = os.path.relpath(os.path.dirname(source_path), DOCS_BASE_DIR)
    ext = os.path.splitext(source_path)[1]
    if ext != ".java":  # Java tests mirror the package; Python and SQL don't need the language level
        rel = os.path.dirname(rel)
    base = {".java": ("java", BASE_PACKAGE), ".py": ("python",), ".sql": ("sql",)}[ext]
    folder = os.path.join(PROJECT_ROOT, "src", "test", *base, rel)
    os.makedirs(folder, exist_ok=True)
    return folder


def test_path_for(source_path, suffix):
    stem = os.path.splitext(os.path.basename(source_path))[0]
    return os.path.join(test_dir_for(source_path), f"{stem}{suffix}")


def python_dir_for(doc_dir):
    return os.path.join(doc_dir, "python")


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


# ==============================================================================
# JAVA & SQL EXTRACTION & FORMATTING
# ==============================================================================
def strip_java_comments_and_strings(code_text):
    no_comments = re.sub(r"/\*.*?\*/", "", code_text, flags=re.DOTALL)
    no_comments = re.sub(r"//.*", "", no_comments)
    no_strings = re.sub(r'"(?:\\.|[^"\\])*"', '""', no_comments)
    return no_strings


def is_empty_starter_stub(code_text):
    cleaned = strip_java_comments_and_strings(code_text)
    if "# Write your MySQL query statement below" in code_text or "-- Write your PostgreSQL query statement below" in code_text:
        non_comment_lines = [ln.strip() for ln in code_text.splitlines() if ln.strip() and not ln.strip().startswith(("#", "--"))]
        return len(non_comment_lines) == 0
    statements = re.findall(
        r"\b(return|for|while|if|switch|new|int|long|String|boolean|char|double|Map|HashMap|Set|HashSet|List|ArrayList)\b",
        cleaned
    )
    return len(statements) < 2


def is_strictly_java(code_text):
    if not code_text or len(code_text.strip()) < 35:
        return False
    if is_empty_starter_stub(code_text):
        return False
    cleaned = strip_java_comments_and_strings(code_text)
    if any(sig in cleaned for sig in NON_JAVA_SIGNATURES):
        return False
    if re.search(r"\bvector\s*<", cleaned):
        return False
    return any(re.search(pat, cleaned) for pat in JAVA_REGEX_PATTERNS)


def is_strictly_sql(code_text):
    if not code_text or len(code_text.strip()) < 15:
        return False
    if is_empty_starter_stub(code_text):
        return False
    no_comments = re.sub(r"/\*.*?\*/", "", code_text, flags=re.DOTALL)
    no_comments = re.sub(r"(?:--|#).*", "", no_comments)
    return bool(SQL_KEYWORDS_RE.search(no_comments))


def extract_code_blocks_from_markdown(md_content, is_sql=False):
    if not md_content:
        return []
    blocks = []
    fenced_re = re.compile(r"```([a-zA-Z0-9_+-]*)(?:[^\n]*)\n(.*?)```", re.DOTALL)
    for m in fenced_re.finditer(md_content):
        lang = (m.group(1) or "").lower()
        code = m.group(2).strip()
        if is_sql:
            if lang in ("", "sql", "mysql", "postgresql", "tsql", "oracle") and is_strictly_sql(code):
                blocks.append(code)
        else:
            if lang in ("", "java") and is_strictly_java(code):
                blocks.append(code)
    return blocks


def extract_explanation(content):
    """The prose of a solution article (intuition, approach, complexity) without its code."""
    if not content:
        return ""
    if "\n" not in content:
        content = content.replace("\\n", "\n")
    text = re.sub(r"(```|~~~).*?\1", "", content, flags=re.DOTALL)
    text = re.sub(r"<iframe.*?(</iframe>|/>)", "", text, flags=re.DOTALL | re.IGNORECASE)
    text = re.sub(r"!\[[^\]]*\]\([^)]*\)|<img[^>]*>|\[TOC\]", "", text)

    out, skip = [], False
    for line in text.splitlines():
        heading = re.match(r"^\s*#{1,6}\s*(.*)$", line)
        if heading:
            name = heading.group(1).strip(" #*:")
            skip = name.lower() in ("", "code", "solution code", "video solution")
            if not skip:
                out.extend([f"**{name}**", ""])
            continue
        if skip or re.search(r"up-?vote|subscribe|youtu\.?be", line, re.IGNORECASE):
            continue
        if not line.strip() and (not out or not out[-1]):
            continue
        out.append(line.rstrip())
    result = "\n".join(out).strip()
    return result if len(result) >= 40 else ""


def explanation_block(meta):
    if not ADD_EXPLANATIONS or not meta.get("explanation"):
        return ""
    block = f"#### 📝 Explanation\n\n{meta['explanation']}"
    if meta.get("explanation_url"):
        block += f"\n\n_Explanation source: [original post]({meta['explanation_url']})_"
    return block


def attach_article_explanations(approaches, articles, clean_url):
    """Match each approach to its article by title. If none matches, borrow the top explanation, clearly marked."""
    found = []
    for art in articles:
        text = extract_explanation(art.get("content"))
        if text:
            found.append((art.get("title"), text, f"{clean_url}solutions/{art.get('topicId')}/"))
    for app in approaches:
        for title, text, link in found:
            if app["label"].strip() == (title or "").strip():
                app["explanation"], app["explanation_url"] = text, link
                break
    if found and approaches and not any(a.get("explanation") for a in approaches):
        _, text, link = found[0]
        note = "> This comes from a different community solution, so it may not match the code below."
        approaches[0]["explanation"], approaches[0]["explanation_url"] = f"{note}\n\n{text}", link


def inject_explanations(md_text, approaches):
    """Add explanations under the approach headings of an existing note; everything else stays as is."""
    for idx, app in enumerate(approaches, 1):
        block = explanation_block(app)
        if not block:
            continue
        heading = re.search(rf"^### 💡 Approach {idx}:.*$", md_text, re.MULTILINE)
        if not heading:
            continue
        rest = md_text[heading.end():]
        if rest.lstrip().startswith("#### 📝 Explanation"):
            continue
        md_text = f"{md_text[:heading.end()]}\n\n{block}{rest}"
    return md_text


def format_as_compilable_java(code_text, full_package_name, target_class_name, title, url, approach_label, approach_idx, total_approaches, statement_comment=""):
    updated_code, count = re.subn(
        r"\b(public\s+)?class\s+Solution\b",
        f"public class {target_class_name}",
        code_text,
        count=1
    )
    if count:
        # constructors of `class Solution` must follow the renamed class
        updated_code = re.sub(r"\bSolution(?=\s*\()", target_class_name, updated_code)
    else:
        updated_code = (
            f"public class {target_class_name} {{\n"
            + "\n".join("    " + ln for ln in code_text.splitlines())
            + "\n}"
        )

    if statement_comment:
        idx = updated_code.find(f"public class {target_class_name}")
        if idx != -1:
            updated_code = updated_code[:idx] + statement_comment + "\n" + updated_code[idx:]

    needs_util_import = ADD_JAVA_UTIL_IMPORT and not re.search(r"^\s*import\s+java\.util\.\*\s*;", updated_code, re.MULTILINE)
    import_block = "import java.util.*;\n\n" if needs_util_import else ""

    approach_line = f"// Approach {approach_idx}/{total_approaches}: {approach_label}\n" if approach_label else ""
    return (
        f"package {full_package_name};\n\n"
        f"// Problem: {title}\n"
        f"{approach_line}"
        f"// Source: {url}\n\n"
        f"{import_block}"
        f"{updated_code}\n"
    )


def format_as_sql_file(code_text, title, url, approach_label, approach_idx, total_approaches, statement_comment=""):
    approach_line = f"-- Approach {approach_idx}/{total_approaches}: {approach_label}\n" if approach_label else ""
    clean_sql = code_text.strip()
    if not clean_sql.endswith(";"):
        clean_sql += ";"
    return (
        f"-- Problem: {title}\n"
        f"{approach_line}"
        f"-- Source: {url}\n\n"
        f"{statement_comment + chr(10) + chr(10) if statement_comment else ''}"
        f"{clean_sql}\n"
    )


def strip_header_for_md(file_content, is_sql=False):
    file_content = STATEMENT_BLOCK_RE.sub("", file_content, count=1)
    lines = file_content.splitlines()
    cleaned = []
    skipping_header = True
    prefixes = ("-- Problem:", "-- Approach", "-- Source:") if is_sql else ("package ", "// Problem:", "// Approach", "// Source:")
    for line in lines:
        s = line.strip()
        if skipping_header and (s.startswith(prefixes) or s == ""):
            continue
        skipping_header = False
        cleaned.append(line)
    return "\n".join(cleaned).strip()


# ==============================================================================
# PROBLEM STATEMENT (PLAIN TEXT) + SOURCE-FILE COMMENT BUILDERS
# ==============================================================================
UNICODE_REPLACEMENTS = {
    "\u2264": "<=", "\u2265": ">=", "\u00d7": "x", "\u2013": "-", "\u2014": "-", "\u2212": "-",
    "\u2018": "'", "\u2019": "'", "\u201c": '"', "\u201d": '"', "\u00a0": " ", "\u2026": "...",
    "\u2192": "->", "\u2260": "!=", "\u00b2": "^2", "\u00b3": "^3", "\u2211": "sum", "\u221e": "infinity",
}

STATEMENT_BLOCK_RE = re.compile(r"/\*\*[ \t]*\r?\n[ \t]*\*[ \t]*\[PROBLEM STATEMENT\].*?\*/[ \t]*\r?\n?", re.DOTALL)


def to_ascii(text):
    for bad, good in UNICODE_REPLACEMENTS.items():
        text = text.replace(bad, good)
    text = unicodedata.normalize("NFKD", text)
    return text.encode("ascii", "ignore").decode("ascii")


def html_to_plain_text(question_html):
    """LeetCode HTML -> readable ASCII text (keeps exponents, lists, <pre> examples, tables)."""
    if not question_html:
        return ""
    soup = BeautifulSoup(question_html, "html.parser")
    for img in soup.find_all("img"):
        img.decompose()
    for tag in soup.find_all("sup"):
        tag.replace_with("^" + tag.get_text())
    for tag in soup.find_all("sub"):
        tag.replace_with("_" + tag.get_text())
    for br in soup.find_all("br"):
        br.replace_with("\n")
    for li in soup.find_all("li"):
        li.insert(0, "- ")
    for cell in soup.find_all(["td", "th"]):
        cell.append(" | ")
    for block in soup.find_all(["p", "div", "pre", "ul", "ol", "table", "tr", "h1", "h2", "h3", "h4", "h5", "h6"]):
        block.insert_before("\n")
        block.insert_after("\n")
    for li in soup.find_all("li"):
        li.insert_after("\n")

    text = to_ascii(soup.get_text())
    out = []
    for ln in (l.rstrip() for l in text.splitlines()):
        if not ln.strip() and (not out or not out[-1].strip()):
            continue
        out.append(ln)
    return "\n".join(out).strip()


def sanitize_for_comment(text):
    # `*/` would close the comment early; `\u` would be treated as a unicode escape by javac even in comments.
    return text.replace("*/", "* /").replace("\\u", "\\ u")


def build_statement_comment(statement_text, prob_id, title, diff_cell):
    """Block comment holding the full problem statement (valid in both Java and SQL)."""
    if not statement_text:
        return ""
    level = classify_difficulty_bucket(diff_cell).title()
    lines = ["/**", " * [PROBLEM STATEMENT]", f" * #{prob_id} - {to_ascii(title)} ({level})", " *"]
    for raw in sanitize_for_comment(statement_text).splitlines():
        if not raw.strip():
            lines.append(" *")
        elif len(raw) > 110:
            lines.extend(f" * {w}" for w in textwrap.wrap(raw, 105))
        else:
            lines.append(f" * {raw}")
    lines.append(" */")
    return "\n".join(lines)


def inject_statement_comment(file_text, statement_comment, is_sql):
    """Add the statement to an already-generated file (non-destructive; no-op if already present)."""
    if not statement_comment or "[PROBLEM STATEMENT]" in file_text:
        return file_text
    if is_sql:
        m = re.search(r"^-- Source:.*\n", file_text, re.MULTILINE)
        if m:
            return file_text[:m.end()] + "\n" + statement_comment + "\n" + file_text[m.end():]
        return statement_comment + "\n\n" + file_text
    m = re.search(r"^public\s+class\s+\w+", file_text, re.MULTILINE)
    if not m:
        return file_text
    return file_text[:m.start()] + statement_comment + "\n" + file_text[m.start():]


# ==============================================================================
# JUNIT 5 TEST-CLASS GENERATION (built from the examples in the problem statement)
# ==============================================================================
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


JAVA_METHOD_RE = re.compile(r"\bpublic[ \t]+((?:static[ \t]+)?(?:final[ \t]+)?)([\w.<>\[\]?, \t]+?)[ \t]+(\w+)[ \t]*\(")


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


def analyse_java_snippet(snippet_code):
    """From LeetCode's Java starter snippet: (name of the entry method, is it a 'design' class?)."""
    if not snippet_code:
        return None, False
    cleaned = strip_java_comments_and_strings(snippet_code)
    has_solution_class = bool(re.search(r"\bclass\s+Solution\b", cleaned))
    has_ctor_args = bool(re.search(r"\bpublic\s+Solution\s*\(\s*[^)\s]", cleaned))
    methods = parse_java_methods(cleaned)
    return (methods[0]["name"] if methods else None), (not has_solution_class) or has_ctor_args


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


def write_java_test_files(sol_paths, sol_contents, package_name, statement_text, title, url,
                          entry_hint, is_design, starter_flags):
    """Write <Solution>Test.java next to every solution. Existing tests are kept unless OVERWRITE_TESTS."""
    test_paths = []
    for sp, content, is_starter in zip(sol_paths, sol_contents, starter_flags):
        stem = os.path.splitext(os.path.basename(sp))[0]
        tp = test_path_for(sp, "Test.java")
        if not (os.path.exists(tp) and not OVERWRITE_TESTS):
            test_src = build_java_test_class(package_name, stem, content, statement_text, title, url,
                                             entry_hint, is_design, is_starter)
            with open(tp, "w", encoding="utf-8") as f:
                f.write(test_src)
        test_paths.append(tp)
    return test_paths


# ==============================================================================
# SQL TEST SCRIPTS (MySQL, built from the example tables in the problem statement)
# ==============================================================================
def parse_ascii_table(text):
    """First +---+ table in `text` as (columns, rows), or None."""
    lines, started = [], False
    for ln in (l.strip() for l in text.splitlines()):
        if ln.startswith(("+", "|")):
            started = True
            lines.append(ln)
        elif started and ln:
            break
    rows = [[c.strip() for c in ln.strip("|").split("|")] for ln in lines if ln.startswith("|")]
    if not rows or any(len(r) != len(rows[0]) for r in rows):
        return None
    return rows[0], rows[1:]


def infer_sql_type(values):
    vals = [v for v in values if v.lower() != "null"]
    for pattern, sql_type in ((r"-?\d+", "BIGINT"), (r"-?\d+(\.\d+)?", "DECIMAL(20,5)"),
                              (r"\d{4}-\d\d-\d\d", "DATE"), (r"\d{4}-\d\d-\d\d \d\d:\d\d:\d\d", "DATETIME")):
        if vals and all(re.fullmatch(pattern, v) for v in vals):
            return sql_type
    return "VARCHAR(255)"


def sql_value(v):
    if v.lower() == "null":
        return "NULL"
    return "'" + v.replace("\\", "\\\\").replace("'", "''") + "'"


def build_sql_test(solution_sql, statement_text, db_name, title):
    """Script that loads each example into a scratch database and runs the query. None if not possible."""
    query = re.sub(r"/\*.*?\*/", "", solution_sql, flags=re.DOTALL)
    query = "\n".join(l for l in query.splitlines() if not l.strip().startswith(("--", "#"))).strip()
    if not query or re.search(r"\bCREATE\s+FUNCTION\b", query, re.IGNORECASE):
        return None

    out = [f"-- Test script (MySQL 8) for: {to_ascii(title)}",
           "-- Run the whole file, then compare each result with the expected table in the comment.",
           f"CREATE DATABASE IF NOT EXISTS {db_name};", f"USE {db_name};"]
    count = 0
    for example in re.split(r"Example\s*\d*\s*:", statement_text)[1:]:
        parts = re.split(r"Output\s*:", example, maxsplit=1)
        if len(parts) != 2:
            continue
        pieces = re.split(r"(?m)^\s*`?(\w+)`?\s+[Tt]able\s*:", parts[0])
        tables = [(name, parse_ascii_table(body)) for name, body in zip(pieces[1::2], pieces[2::2])]
        expected = parse_ascii_table(parts[1])
        if not tables or not expected or any(t is None for _, t in tables):
            continue
        count += 1
        out += ["", f"-- ===== Example {count} ====="]
        for name, (cols, rows) in tables:
            defs = ", ".join(f"`{c}` {infer_sql_type([r[i] for r in rows])}" for i, c in enumerate(cols))
            out += [f"DROP TABLE IF EXISTS `{name}`;", f"CREATE TABLE `{name}` ({defs});"]
            out += [f"INSERT INTO `{name}` VALUES ({', '.join(map(sql_value, r))});" for r in rows]
        out += ["", "-- Expected output:", *("--   " + " | ".join(r) for r in [expected[0], *expected[1]]), query]
        if re.match(r"(?i)(DELETE|UPDATE)\b", query):
            out.append(f"SELECT * FROM `{tables[0][0]}`;")
    return "\n".join(out) + "\n" if count else None


def write_sql_test_files(sol_paths, sol_contents, statement_text, title, prob_id):
    test_paths = []
    for sp, content in zip(sol_paths, sol_contents):
        tp = test_path_for(sp, "Test.sql")
        if OVERWRITE_TESTS or not os.path.exists(tp):
            src = build_sql_test(content, statement_text, f"lc_{prob_id}_test", title)
            if not src:
                continue
            with open(tp, "w", encoding="utf-8") as f:
                f.write(src)
        test_paths.append(tp)
    return test_paths


# ==============================================================================
# PYTHON SOLUTIONS
# ==============================================================================
PYTHON_HEADER = (
    "from __future__ import annotations\n"
    "import bisect, collections, functools, heapq, itertools, math\n"
    "from collections import Counter, defaultdict, deque\n"
    "from typing import *\n"
)


def is_strictly_python(code_text):
    """Valid Python 3 with a class that has a real method body; every other language fails to parse."""
    try:
        tree = ast.parse(code_text)
    except (SyntaxError, ValueError):
        return False
    return any(
        isinstance(node, ast.FunctionDef) and not all(isinstance(b, (ast.Pass, ast.Expr)) for b in node.body)
        for cls in ast.walk(tree) if isinstance(cls, ast.ClassDef) for node in cls.body
    )


def extract_python_blocks(content):
    blocks = []
    for m in re.finditer(r"```([a-zA-Z0-9_+-]*)[^\n]*\n(.*?)```", content or "", re.DOTALL):
        code = textwrap.dedent(m.group(2)).strip()
        if m.group(1).lower() in ("", "python", "python3", "py") and is_strictly_python(code):
            blocks.append(code)
    return blocks


def fetch_python_approaches(session, q, slug, url, padded_id):
    approaches, seen = [], set()

    def add(label, code, article=None):
        norm = re.sub(r"\s+", "", code)
        if len(approaches) >= MAX_APPROACHES_PER_PROBLEM or norm in seen or not is_strictly_python(code):
            return
        seen.add(norm)
        app = {"label": label, "code": code}
        if article:
            app["explanation"] = extract_explanation(article.get("content"))
            app["explanation_url"] = f"{url}solutions/{article.get('topicId')}/"
        approaches.append(app)

    editorial = q.get("solution") or {}
    if editorial.get("canSeeDetail"):
        for i, code in enumerate(extract_python_blocks(editorial.get("content")), 1):
            add(f"Official Editorial #{i}", code)
    if len(approaches) < MAX_APPROACHES_PER_PROBLEM:
        for art in fetch_community_solutions(session, slug, url, limit=6, lang="python3"):
            for code in extract_python_blocks(art.get("content"))[:1]:
                add(art.get("title") or "Community Solution", code, art)

    for label, raw_url in (
        ("Walkccc Python", f"https://raw.githubusercontent.com/walkccc/LeetCode/main/solutions/{padded_id}/{padded_id}.py"),
        ("NeetCode Python", f"https://raw.githubusercontent.com/neetcode-gh/leetcode/main/python/{padded_id}-{slug}.py"),
    ):
        if len(approaches) >= MAX_APPROACHES_PER_PROBLEM:
            break
        try:
            resp = session.get(raw_url, headers={"User-Agent": random.choice(USER_AGENTS)}, timeout=(10, 20))
            if resp.status_code == 200:
                add(label, resp.text.strip())
        except Exception:
            pass
    return approaches


def build_python_test(stem, code_text, statement_text, entry_hint, is_design):
    """pytest file for one Python solution, built from the statement examples."""
    methods = []
    try:
        for node in ast.parse(code_text).body:
            if isinstance(node, ast.ClassDef) and node.name == stem:
                methods = [f for f in node.body if isinstance(f, ast.FunctionDef) and not f.name.startswith("_")]
    except SyntaxError:
        pass
    method = next((f for f in methods if f.name == entry_hint), methods[0] if methods else None)

    any_order = bool(re.search(r"\bany order\b", statement_text, re.IGNORECASE))
    tests = []
    if method and not is_design:
        params = method.args.args[1:]
        types_used = " ".join(ast.dump(a.annotation) for a in [*params, method] if isinstance(a, ast.arg) and a.annotation)
        returns = ast.dump(method.returns) if method.returns else ""
        unsupported = re.search(r"ListNode|TreeNode|Node", types_used + returns) or "value=None" in returns
        for n, (inp, out) in enumerate([] if unsupported else extract_examples(statement_text), 1):
            try:
                args = [json.loads(piece.split("=", 1)[1]) for piece in split_top_level(inp)]
                expected = json.loads(out)
            except (ValueError, IndexError):
                continue
            if len(args) != len(params):
                continue
            actual = f"{stem}().{method.name}({', '.join(map(repr, args))})"
            if any_order and isinstance(expected, list):
                check = f"assert sorted(map(repr, {actual})) == sorted(map(repr, {expected!r}))"
            elif isinstance(expected, float):
                check = f"assert {actual} == pytest.approx({expected!r}, abs=1e-5)"
            else:
                check = f"assert {actual} == {expected!r}"
            tests.append(f"def test_example{n}():\n    {check}\n")

    if not tests:
        tests.append('@pytest.mark.skip(reason="Write this case by hand: no runnable example could be generated")\n'
                     "def test_add_cases():\n    pass\n")
    return f"import pytest\n\nfrom {stem} import {stem}\n\n\n" + "\n\n".join(tests)


def add_python_solutions(session, q, slug, url, padded_id, problem_dir, base_name, title, md_path,
                         statement_text="", entry_hint=None, is_design=False):
    """Write .py files (kept if already there) and add a Python section to the note. Returns the file count."""
    code_dir = python_dir_for(problem_dir)
    os.makedirs(code_dir, exist_ok=True)
    name_re = re.compile(rf"{re.escape(base_name)}(_Approach\d+)?\.py")
    paths = sorted(os.path.join(code_dir, f) for f in os.listdir(code_dir) if name_re.fullmatch(f))
    approaches = []
    if not paths:
        approaches = fetch_python_approaches(session, q, slug, url, padded_id)
        for i, app in enumerate(approaches, 1):
            suffix = f"_Approach{i}" if len(approaches) > 1 else ""
            path = os.path.join(code_dir, f"{base_name}{suffix}.py")
            with open(path, "w", encoding="utf-8") as f:
                f.write(f"# Problem: {title}\n# Approach: {app['label']}\n# Source: {url}\n\n{PYTHON_HEADER}\n\n{app['code']}\n")
            paths.append(path)

    # class name = file name, like the Java classes (comment lines are left alone)
    for path in paths:
        stem = os.path.splitext(os.path.basename(path))[0]
        with open(path, "r", encoding="utf-8", errors="ignore") as f:
            text = f.read()
        renamed = re.sub(r"(?m)^(?![ \t]*#).*$",
                         lambda m: re.sub(r"\bSolution\b(?=\s*[(:.])", stem, m.group(0)), text)
        if renamed != text:
            with open(path, "w", encoding="utf-8") as f:
                f.write(renamed)

    with open(md_path, "r", encoding="utf-8", errors="ignore") as f:
        md = f.read()
    if not paths:
        return 0

    test_names = []
    if GENERATE_TEST_CLASSES:
        for path in paths:
            stem = os.path.splitext(os.path.basename(path))[0]
            test_path = test_path_for(path, "_test.py")
            if OVERWRITE_TESTS or not os.path.exists(test_path):
                with open(path, "r", encoding="utf-8", errors="ignore") as f:
                    test_src = build_python_test(stem, f.read(), statement_text, entry_hint, is_design)
                # tests live in src/test/python, so point Python at the matching src/main/python folder
                rel = os.path.relpath(code_dir, os.path.dirname(test_path)).replace("\\", "/")
                test_src = ("import sys\nfrom pathlib import Path\n\n"
                            f"sys.path.insert(0, str(Path(__file__).resolve().parent / '{rel}'))\n\n" + test_src)
                with open(test_path, "w", encoding="utf-8") as f:
                    f.write(test_src)
            test_names.append(test_path)

    py_dir = python_dir_for(problem_dir)
    py_md_path = os.path.join(py_dir, f"{os.path.basename(problem_dir)}_python.md")
    if os.path.exists(py_md_path):  # keep hand edits
        return len(paths)

    # same heading and statement as the Java note; its images are in ../java/images/
    back = re.search(r"^\[← Back to .*$", md, re.MULTILINE)
    heading = re.search(r"^# 🧩 .*$", md, re.MULTILINE)
    statement = re.search(r"^## 📖 Problem Statement\n(.*?)(?=^---\n\n## |^<div align=\"right\">|\Z)",
                          md.replace("./images/", "../java/images/"), re.MULTILINE | re.DOTALL)

    parts = [back.group(0) if back else "", f"{heading.group(0) if heading else '# ' + title} (Python)",
             "## 📖 Problem Statement", statement.group(1).strip() if statement else url,
             "---", "## 🐍 Python Solutions"]
    if test_names:
        links = " · ".join(f"[`{os.path.basename(t)}`]({make_relative_link(py_dir, t)})" for t in test_names)
        parts.append(f"**Python tests:** {links}")
    for i, path in enumerate(paths, 1):
        app = approaches[i - 1] if approaches else None
        with open(path, "r", encoding="utf-8", errors="ignore") as f:
            text = f.read()
        label_match = re.search(r"^# Approach: (.+)$", text, re.MULTILINE)
        code = text.split("from typing import *", 1)[-1].strip()
        name = os.path.basename(path)
        parts.append(f"### 🐍 Python {i}: {label_match.group(1) if label_match else name} — [`{name}`]({make_relative_link(py_dir, path)})")
        if app and explanation_block(app):
            parts.append(explanation_block(app))
        parts.append(f"```python\n{code}\n```")
    with open(py_md_path, "w", encoding="utf-8") as f:
        f.write("\n\n".join(parts).strip() + "\n")
    return len(paths)


# ==============================================================================
# IMAGE DOWNLOADER & RICH PROBLEM NOTES BUILDER
# ==============================================================================
def download_and_rewrite_html_images(soup, page_url, problem_folder_dir, base_file_slug, session):
    images_dir = os.path.join(problem_folder_dir, "images")
    img_counter = 1

    for img in soup.find_all("img"):
        src = (img.get("src") or "").strip()
        if not src or src.startswith("data:"):
            img.decompose()
            continue

        full_url = urljoin(page_url, src)
        parsed_path = urlparse(full_url).path
        url_ext = os.path.splitext(parsed_path)[1].lower()

        try:
            resp = session.get(
                full_url,
                headers={"User-Agent": random.choice(USER_AGENTS), "Referer": page_url},
                timeout=(10, 20)
            )
            if resp.status_code != 200 or len(resp.content) <= 200:
                continue

            os.makedirs(images_dir, exist_ok=True)
            ctype = resp.headers.get("Content-Type", "").split(";")[0].strip().lower()
            ext = CONTENT_TYPE_EXT_MAP.get(ctype) or (
                url_ext if url_ext in {".png", ".jpg", ".jpeg", ".gif", ".webp", ".svg"} else ".png"
            )

            local_filename = f"{base_file_slug}_img{img_counter}{ext}"
            local_filepath = os.path.join(images_dir, local_filename)
            with open(local_filepath, "wb") as f_img:
                f_img.write(resp.content)

            img["src"] = f"./images/{local_filename}"
            img_counter += 1
        except Exception:
            pass


def get_difficulty_badge_url(diff_cell):
    bucket = classify_difficulty_bucket(diff_cell)
    if bucket == "hard":
        return "https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge"
    if bucket == "medium":
        return "https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge"
    return "https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge"


def build_problem_markdown(question_html, prob_id, title_str, diff_cell, patterns_str, url, approaches_meta, saved_contents, saved_paths, problem_folder_dir, topic_index_md_path, topic_display_name, base_file_slug, is_sql, session, test_paths=None):
    h2t = html2text.HTML2Text()
    h2t.ignore_links = False
    h2t.body_width = 0

    if question_html:
        soup = BeautifulSoup(question_html, "html.parser")
        # html2text drops <sup>/<sub>, turning 10<sup>4</sup> into "104" -> keep exponents readable
        for tag in soup.find_all("sup"):
            tag.replace_with("^" + tag.get_text())
        for tag in soup.find_all("sub"):
            tag.replace_with("_" + tag.get_text())
        download_and_rewrite_html_images(soup, url, problem_folder_dir, base_file_slug, session)
        statement_md = h2t.handle(str(soup)).strip()
    else:
        statement_md = f"> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode]({url})._"

    back_to_topic = make_relative_link(problem_folder_dir, topic_index_md_path)
    diff_badge = get_difficulty_badge_url(diff_cell)

    lang_badge = (
        "![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)"
        if is_sql else
        "![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)"
    )
    source_col_header = "🗄️ SQL Query File(s)" if is_sql else "💻 Java Source(s)"
    solutions_nav_label = "🗄️ SQL Queries" if is_sql else "☕ Java Solutions"
    solutions_heading = "## 🗄️ SQL Queries" if is_sql else "## ☕ Java Solutions"
    code_fence_lang = "sql" if is_sql else "java"

    file_links_md = (
        " · ".join(f"[`{os.path.basename(fp)}`]({make_relative_link(problem_folder_dir, fp)})" for fp in saved_paths)
        if saved_paths else "_None_"
    )

    md_parts = [
        '<a id="top"></a>',
        f"[← Back to {topic_display_name}]({back_to_topic})",
        '<div align="center">',
        f"# 🧩 #{prob_id} — {title_str}",
        f"### *{topic_display_name} · {patterns_str}*",
        f"![Difficulty]({diff_badge})\n{lang_badge}\n![Approaches](https://img.shields.io/badge/Approaches-{len(saved_paths)}-blue?style=for-the-badge)",
        "</div>",
        "---",
        "## 📊 At a Glance",
        f"| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | {source_col_header} | 🔗 LeetCode |",
        "| :-: | :-: | :--- | :--- | :-: |",
        f"| **#{prob_id}** | {diff_cell} | {patterns_str} | {file_links_md} | [Open Problem]({url}) |",
        "---",
        "## 🧭 Quick Navigation",
        "- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints",
        f"- [**{solutions_nav_label}**](#-{'sql-queries' if is_sql else 'java-solutions'}) — Multi-approach solutions",
        *(["- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples"] if test_paths else []),
        "---",
        "## 📖 Problem Statement",
        statement_md,
    ]

    if saved_contents:
        md_parts.extend([
            "---",
            solutions_heading,
        ])
        for idx, code in enumerate(saved_contents, 1):
            clean_code = strip_header_for_md(code, is_sql=is_sql)
            fp_path = saved_paths[idx - 1]
            fp_name = os.path.basename(fp_path)
            fp_rel = make_relative_link(problem_folder_dir, fp_path)
            label = approaches_meta[idx - 1]["label"]
            md_parts.append(f"### 💡 Approach {idx}: {label} — [`{fp_name}`]({fp_rel})")
            explanation = explanation_block(approaches_meta[idx - 1])
            if explanation:
                md_parts.append(explanation)
            md_parts.append(f"```{code_fence_lang}\n{clean_code}\n```")

    if test_paths:
        test_links = "\n".join(
            f"- [`{os.path.basename(tp)}`]({make_relative_link(problem_folder_dir, tp)})" for tp in test_paths
        )
        md_parts.extend([
            "---",
            "## 🧪 Test Classes",
            "MySQL test scripts built from the statement examples; compare results with the expected tables." if is_sql else
            "JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).",
            test_links,
        ])

    md_parts.extend([
        '<div align="right"><a href="#top">⬆️ Back to top</a></div>',
        "---",
        '<div align="center">\n\n### 🚀 Build step by step — consistency beats intensity.\n\n<a href="#top">⬆️ Back to Top</a>\n\n</div>',
    ])

    return "\n\n".join(md_parts).strip() + "\n"


# ==============================================================================
# ROADMAP-STYLE TOPIC README.md, DIFFICULTY SHEETS & MASTER INDEX
# ==============================================================================
def build_tracker_row_and_refs(info, target_md_dir, ref_definitions):
    prob_id = info["id"]
    title = info["title"]
    diff_cell = info["diff_cell"]
    patterns = info["patterns"]
    url = info["url"]
    sol_paths = info["java_paths"]
    note_md_path = info["note_md_path"]
    is_sql = info.get("is_sql", False)

    lc_ref = f"lc-{prob_id}"
    note_ref = f"note-{prob_id}"
    ref_definitions.append(f"[{lc_ref}]: {url}")

    single_label = "🗄️ SQL" if is_sql else "💻 Java"
    multi_prefix = "🗄️ Q" if is_sql else "💻 A"

    if len(sol_paths) == 1:
        j_ref = f"sol-{prob_id}"
        sol_cell = f"[{single_label}][{j_ref}]"
        ref_definitions.append(f"[{j_ref}]: {make_relative_link(target_md_dir, sol_paths[0])}")
    elif len(sol_paths) > 1:
        sol_links = []
        for a_idx, jp in enumerate(sol_paths, 1):
            j_ref = f"sol-{prob_id}-{a_idx}"
            sol_links.append(f"[{multi_prefix}{a_idx}][{j_ref}]")
            ref_definitions.append(f"[{j_ref}]: {make_relative_link(target_md_dir, jp)}")
        sol_cell = " · ".join(sol_links)
    else:
        sol_cell = "—"

    if note_md_path and os.path.exists(note_md_path) and not is_sql:
        note_dir = python_dir_for(os.path.dirname(os.path.dirname(note_md_path)))
        os.makedirs(note_dir, exist_ok=True)
        for n, name in enumerate(sorted(f for f in os.listdir(note_dir) if f.startswith("Solution") and f.endswith(".py") and not f.endswith("_test.py")), 1):
            py_ref = f"py-{prob_id}-{n}"
            link = f"[🐍 Py{n}][{py_ref}]"
            sol_cell = link if sol_cell == "—" else f"{sol_cell} · {link}"
            ref_definitions.append(f"[{py_ref}]: {make_relative_link(target_md_dir, os.path.join(note_dir, name))}")

    if note_md_path and os.path.exists(note_md_path):
        note_cell = f"[📝 {'SQL' if is_sql else 'Java'}][{note_ref}]"
        ref_definitions.append(f"[{note_ref}]: {make_relative_link(target_md_dir, note_md_path)}")
        problem_folder = os.path.dirname(os.path.dirname(note_md_path))
        py_note = os.path.join(python_dir_for(problem_folder), f"{os.path.basename(problem_folder)}_python.md")
        if not is_sql and os.path.exists(py_note):
            note_cell += f" · [📝 Python][{note_ref}-py]"
            ref_definitions.append(f"[{note_ref}-py]: {make_relative_link(target_md_dir, py_note)}")
    else:
        note_cell = "—"

    checkbox = '<input type="checkbox" checked>' if sol_paths else '<input type="checkbox">'
    return f"| **{prob_id}** | [{title}][{lc_ref}] | {diff_cell} | {patterns} | {sol_cell} | {note_cell} | {checkbox} |"


def generate_topic_index_and_difficulty_sheets(topic_folder, display_name, items):
    topic_dir = os.path.join(DOCS_BASE_DIR, topic_folder)
    os.makedirs(topic_dir, exist_ok=True)

    _, topic_emoji, focus_area, _ = TOPIC_META_MAP[topic_folder]
    sorted_items = sorted(items, key=lambda x: int(x["id"]))
    solved_total = sum(1 for it in sorted_items if it.get("java_paths"))
    is_sql_topic = (topic_folder == "sql")

    lang_badge = (
        "![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)"
        if is_sql_topic else
        "![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)"
    )

    buckets = {
        "EASY": ("🟢 Easy", "1E8E3E", [it for it in sorted_items if classify_difficulty_bucket(it["diff_cell"]) == "easy"]),
        "MEDIUM": ("🟡 Medium", "F9AB00", [it for it in sorted_items if classify_difficulty_bucket(it["diff_cell"]) == "medium"]),
        "HARD": ("🔴 Hard", "D93025", [it for it in sorted_items if classify_difficulty_bucket(it["diff_cell"]) == "hard"]),
    }

    diff_sheet_rows = []
    if GENERATE_DIFFICULTY_SHEETS:
        for idx_b, (file_tag, (label, badge_hex, b_items)) in enumerate(buckets.items(), 1):
            diff_md_path = os.path.join(topic_dir, f"{file_tag}.md")
            b_solved = sum(1 for it in b_items if it.get("java_paths"))
            diff_lines = [
                '<a id="top"></a>',
                "",
                f"[← Back to {display_name} README](./README.md)",
                "",
                '<div align="center">',
                "",
                f"# {topic_emoji} {display_name} — {label} Problems",
                "",
                f"*{focus_area}*",
                "",
                f"![Difficulty](https://img.shields.io/badge/Level-{file_tag}-{badge_hex}?style=for-the-badge)",
                f"![Problems](https://img.shields.io/badge/Problems-{len(b_items)}-brightgreen?style=for-the-badge)",
                f"![Solved](https://img.shields.io/badge/Solved-{b_solved}%2F{len(b_items)}-blue?style=for-the-badge)",
                lang_badge,
                "",
                "</div>",
                "",
                "---",
                "",
                "## 📊 At a Glance",
                "",
                "| 📁 Topic Folder | 🎯 Difficulty | 📦 Total Problems | ✅ Solved |",
                "| :-: | :-: | :-: | :-: |",
                f"| `solutions/{topic_folder}` | **{label}** | **{len(b_items)}** | **{b_solved} / {len(b_items)}** |",
                "",
                "> 💡 **Tip:** Click `[💻 Java]` / `[🗄️ SQL]` to open the solution file or `[📝 Notes]` to view the problem statement and approaches.",
                "",
                "---",
                "",
                f"## 📚 {label} Problem List",
                "",
                "| ID | Problem | Difficulty | Topics | Solutions | Notes | Done |",
                "| :-: | :--- | :-: | :--- | :-: | :-: | :-: |",
            ]
            refs = []
            for info in b_items:
                diff_lines.append(build_tracker_row_and_refs(info, topic_dir, refs))

            diff_lines.extend([
                "",
                '<div align="right"><a href="#top">⬆️ Back to top</a></div>',
                "",
                "---",
                "",
                '<div align="center">',
                "",
                "### 🚀 Build step by step — consistency beats intensity.",
                "",
                '<a href="#top">⬆️ Back to Top</a>',
                "",
                "</div>",
                "",
                "<!-- Reference links -->",
                "",
                *refs,
                ""
            ])
            with open(diff_md_path, "w", encoding="utf-8") as f:
                f.write("\n".join(diff_lines))

            diff_sheet_rows.append(
                f"| **0{idx_b}** | **{label}** | {len(b_items)} | {b_solved} | [`{file_tag}.md`](./{file_tag}.md) |"
            )

    readme_path = os.path.join(topic_dir, "README.md")
    master_rel = make_relative_link(topic_dir, os.path.join(DOCS_BASE_DIR, "README.md"))
    easy_c = len(buckets["EASY"][2])
    med_c = len(buckets["MEDIUM"][2])
    hard_c = len(buckets["HARD"][2])

    readme_lines = [
        '<a id="top"></a>',
        "",
        f"[← Master Topic Index]({master_rel})",
        "",
        '<div align="center">',
        "",
        f"# {topic_emoji} {display_name}",
        "",
        f"*{focus_area}*",
        "",
        f"![Total](https://img.shields.io/badge/Total_Problems-{len(sorted_items)}-brightgreen?style=for-the-badge)",
        f"![Easy](https://img.shields.io/badge/Easy-{easy_c}-1E8E3E?style=for-the-badge)",
        f"![Medium](https://img.shields.io/badge/Medium-{med_c}-F9AB00?style=for-the-badge)",
        f"![Hard](https://img.shields.io/badge/Hard-{hard_c}-D93025?style=for-the-badge)",
        lang_badge,
        "",
        "</div>",
        "",
        "---",
        "",
        "## 📊 At a Glance",
        "",
        "| 📦 Topic Namespace | 📚 Total Problems | 🟢 Easy · 🟡 Medium · 🔴 Hard | ✅ Solved |",
        "| :-: | :-: | :-: | :-: |",
        f"| `{BASE_PACKAGE}.{topic_folder}` | **{len(sorted_items)}** | **{easy_c} · {med_c} · {hard_c}** | **{solved_total} / {len(sorted_items)}** |",
        "",
        "> 💡 **Tip:** Tick the checkbox in the **Done** column as you solve each problem to track your progress.",
        "",
        "---",
        "",
        "## 🧭 Quick Navigation",
        "",
        "- [**📊 At a Glance**](#-at-a-glance) — Package path & difficulty distribution",
        "- [**🎯 Difficulty Sheets**](#-difficulty-sheets) — Filtered sheets for Easy, Medium, and Hard problems",
        "- [**📚 All Problems in Topic**](#-all-problems-in-topic) — Complete problem tracker with solutions & notes",
        "",
        "---",
        "",
        "## 🎯 Difficulty Sheets",
        "",
        "| # | Difficulty | Total | Solved | Sheet Link |",
        "| :-: | :--- | :-: | :-: | :-: |",
        *diff_sheet_rows,
        "",
        '<div align="right"><a href="#top">⬆️ Back to top</a></div>',
        "",
        "---",
        "",
        "## 📚 All Problems in Topic",
        "",
        "| ID | Problem | Difficulty | Topics | Solutions | Notes | Done |",
        "| :-: | :--- | :-: | :--- | :-: | :-: | :-: |",
    ]
    refs = []
    for info in sorted_items:
        readme_lines.append(build_tracker_row_and_refs(info, topic_dir, refs))

    readme_lines.extend([
        "",
        '<div align="right"><a href="#top">⬆️ Back to top</a></div>',
        "",
        "---",
        "",
        '<div align="center">',
        "",
        "### 🚀 Build step by step — consistency beats intensity.",
        "",
        '<a href="#top">⬆️ Back to Top</a>',
        "",
        "</div>",
        "",
        "<!-- Reference links -->",
        "",
        *refs,
        ""
    ])

    with open(readme_path, "w", encoding="utf-8") as f:
        f.write("\n".join(readme_lines))


def generate_master_solutions_index(topic_buckets):
    os.makedirs(DOCS_BASE_DIR, exist_ok=True)
    master_readme = os.path.join(DOCS_BASE_DIR, "README.md")

    grand_total = grand_easy = grand_med = grand_hard = grand_solved = 0
    track_rows = []

    for idx, (folder_name, display_name, emoji, focus_area, _) in enumerate(TOPIC_FOLDER_PRIORITY, 1):
        items = topic_buckets.get(folder_name, [])
        tot = len(items)
        easy_c = sum(1 for it in items if classify_difficulty_bucket(it["diff_cell"]) == "easy")
        med_c = sum(1 for it in items if classify_difficulty_bucket(it["diff_cell"]) == "medium")
        hard_c = sum(1 for it in items if classify_difficulty_bucket(it["diff_cell"]) == "hard")
        sol_c = sum(1 for it in items if it.get("java_paths"))

        grand_total += tot
        grand_easy += easy_c
        grand_med += med_c
        grand_hard += hard_c
        grand_solved += sol_c

        done_box = '<input type="checkbox" checked>' if (tot > 0 and sol_c == tot) else '<input type="checkbox">'
        diff_links = f"[🟢 {easy_c}](./{folder_name}/EASY.md) · [🟡 {med_c}](./{folder_name}/MEDIUM.md) · [🔴 {hard_c}](./{folder_name}/HARD.md)"
        track_rows.append(
            f"| **{idx:02d}** | {emoji} **{display_name}** | {focus_area} | {diff_links} | [`{folder_name}`](./{folder_name}/README.md) | {done_box} |"
        )

    lines = [
        '<a id="top"></a>',
        "",
        '<div align="center">',
        "",
        "# 🧩 LeetCode DSA & SQL Problem Bank",
        "",
        "*Multi-approach Java & SQL solutions, visual notes, and topic-wise difficulty trackers.*",
        "",
        f"![Topics](https://img.shields.io/badge/Topic_Tracks-{len(TOPIC_FOLDER_PRIORITY)}-brightgreen?style=for-the-badge)",
        "![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)",
        "![SQL](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)",
        f"![Total](https://img.shields.io/badge/Total_Problems-{grand_total}-blue?style=for-the-badge)",
        f"![Easy](https://img.shields.io/badge/Easy-{grand_easy}-1E8E3E?style=for-the-badge)",
        f"![Medium](https://img.shields.io/badge/Medium-{grand_med}-F9AB00?style=for-the-badge)",
        f"![Hard](https://img.shields.io/badge/Hard-{grand_hard}-D93025?style=for-the-badge)",
        "",
        "</div>",
        "",
        "---",
        "",
        "## 📊 At a Glance",
        "",
        "| 🧭 Topic Tracks | 📦 Root Folder | ☕ Core Stack | ✅ Overall Progress |",
        "| :-: | :-: | :-: | :-: |",
        f"| **{len(TOPIC_FOLDER_PRIORITY)} Topics** | `solutions/<topic>` | **Java · SQL · Visual Notes** | **{grand_solved} / {grand_total} Solved** |",
        "",
        "> 💡 **Tip:** Tick the checkbox in the **Done** column as you complete each topic track to monitor your roadmap progress.",
        "",
        "---",
        "",
        "## 🧭 Quick Navigation",
        "",
        "- [**📊 At a Glance**](#-at-a-glance) — Workspace architecture & difficulty summary",
        "- [**📚 Topic Tracks**](#-topic-tracks) — All 15 categories from Arrays & Hashing to SQL",
        "- [**🛠️ Folder Structure**](#-folder-structure) — Package & problem file organization",
        "",
        "---",
        "",
        "## 📚 Topic Tracks",
        "",
        "| # | Topic | Focus Area | Difficulty Sheets | Package & Docs | Done |",
        "| :-: | :--- | :--- | :-: | :-: | :-: |",
        *track_rows,
        "",
        '<div align="right"><a href="#top">⬆️ Back to top</a></div>',
        "",
        "---",
        "",
        "## 🛠️ Folder Structure",
        "",
        "| Path Pattern | Contents | Description |",
        "| :--- | :--- | :--- |",
        "| `solutions/<topic>/README.md` | Topic Index | Full problem list & links to `EASY.md`, `MEDIUM.md`, `HARD.md` |",
        "| `solutions/<topic>/lc_<id>_<name>/` | Problem Folder | One note and its solutions per language |",
        "| `solutions/<topic>/lc_<id>_<name>/` | Solutions | `java/` and `python/` folders (`sql/` for database problems) |",
        "| `src/test/<language>/` | Tests | One folder per problem |",
        "",
        "---",
        "",
        '<div align="center">',
        "",
        "### 🚀 Build step by step — consistency beats intensity.",
        "",
        '<a href="#top">⬆️ Back to Top</a>',
        "",
        "</div>",
        ""
    ]

    with open(master_readme, "w", encoding="utf-8") as f:
        f.write("\n".join(lines))


# ==============================================================================
# PARSER FOR ALGOMAP LEETCODE MARKDOWN TABLE
# ==============================================================================
def parse_leetcode_problems_from_md(md_path):
    with open(md_path, "r", encoding="utf-8", errors="ignore") as f:
        lines = f.readlines()

    ref_map = {}
    for raw_line in lines:
        m_ref = re.match(r"^\[([^\]]+)\]:\s*(https?://\S+)\s*$", raw_line.strip())
        if m_ref:
            ref_map[m_ref.group(1).strip()] = m_ref.group(2).strip()

    problems = []
    seen_slugs = set()
    link_token_re = re.compile(r"\[([^\]]+)\](?:\((https?://[^\s)]+)\)|\[([^\]]+)\])")

    for line_idx, raw_line in enumerate(lines):
        stripped = raw_line.strip()
        if not stripped.startswith("|"):
            continue
        if set(stripped.replace("|", "").replace(":", "").replace("-", "").strip()) == set():
            continue

        cells = [c.strip() for c in stripped.split("|")[1:-1]]
        if len(cells) < 4 or cells[0].upper() == "ID":
            continue

        id_clean = re.sub(r"\D", "", cells[0])
        if not id_clean:
            continue

        title_cell = cells[1]
        m_title_link = link_token_re.search(title_cell)
        title = m_title_link.group(1).strip() if m_title_link else title_cell.strip()

        diff_cell = cells[2]
        raw_url = ""
        for cell in cells:
            m = link_token_re.search(cell)
            if m:
                candidate = m.group(2) if m.group(2) else ref_map.get(m.group(3), "")
                if "leetcode.com" in candidate.lower():
                    raw_url = candidate
                    break

        if not raw_url:
            continue

        clean_url, slug = normalize_leetcode_url(raw_url)
        if not slug or slug in seen_slugs:
            continue
        seen_slugs.add(slug)

        problems.append({
            "line_idx": line_idx,
            "id": id_clean,
            "title": title,
            "slug": slug,
            "url": clean_url,
            "diff_cell": diff_cell,
            "patterns": "General"
        })

    return lines, problems


# ==============================================================================
# MAIN PIPELINE
# ==============================================================================
def process_leetcode_project():
    md_file = Path(INPUT_MD_PATH)
    if not md_file.exists():
        print(f"ERROR: Input Markdown file not found at: {INPUT_MD_PATH}")
        return

    _, problems = parse_leetcode_problems_from_md(md_file)
    if not problems:
        print("No LeetCode problem rows found in the Markdown file.")
        return

    if DRY_RUN_LIMIT is not None:
        problems = problems[:DRY_RUN_LIMIT]
        print(f"*** DRY RUN MODE: Processing first {len(problems)} problems ***")

    os.makedirs(DOCS_BASE_DIR, exist_ok=True)
    topic_buckets = {}
    for folder_name, _, _, _, _ in TOPIC_FOLDER_PRIORITY:
        topic_buckets[folder_name] = []
        os.makedirs(os.path.join(DOCS_BASE_DIR, folder_name), exist_ok=True)

    session = create_http_session()
    used_file_stems = set()
    total_links = len(problems)

    print(f"Loaded {total_links} problems from {md_file.name}")

    with KeepAwakeManager(enabled=PREVENT_SLEEP_AND_SCREEN_LOCK) as wake_guard:
        try:
            for pos, item in enumerate(problems, 1):
                wake_guard.pulse()

                prob_id = item["id"]
                padded_id = prob_id.zfill(4)
                title_str = item["title"]
                slug = item["slug"]
                url = item["url"]

                print(f"[{pos}/{total_links}] (#{prob_id}) {title_str} ({slug})")

                q_data, err = fetch_problem_details(session, slug, url)
                q = (q_data or {}).get("question") or {}
                if not q:
                    print(f"   -> GraphQL metadata unavailable ({err}), using fallback topic routing...")

                topics = [t["name"] for t in (q.get("topicTags") or [])]
                snippets = q.get("codeSnippets") or []
                snippet_langs = {s.get("langSlug", "").lower() for s in snippets}

                is_sql = ("Database" in topics) or (
                    bool(snippet_langs & {"mysql", "mssql", "oraclesql", "pythondata", "postgresql"})
                    and "java" not in snippet_langs
                )
                if is_sql and "Database" not in topics:
                    topics.append("Database")

                patterns_str = ", ".join(topics) if topics else ("Database" if is_sql else "General")
                item["patterns"] = patterns_str
                item["is_sql"] = is_sql

                # ---- problem statement (HTML for the notes, plain text for source comments + tests) ----
                statement_html = q.get("content")
                if not statement_html and not q.get("isPaidOnly"):
                    statement_html = fetch_statement_from_page_meta(session, slug)
                    if statement_html:
                        print("   -> WARNING: full statement unavailable; only LeetCode's short page summary was found.")
                statement_text = html_to_plain_text(statement_html)
                if not statement_text:
                    reason = "premium-only problem" if q.get("isPaidOnly") else f"fetch failed: {err}"
                    print(f"   -> WARNING: problem statement NOT available ({reason}).")
                statement_comment = (
                    build_statement_comment(statement_text, prob_id, title_str, item["diff_cell"])
                    if (EMBED_STATEMENT_IN_SOURCE and statement_text) else ""
                )
                java_snippet = next((s.get("code", "") for s in snippets if s.get("langSlug") == "java"), "")
                entry_hint, is_design = analyse_java_snippet(java_snippet)

                topic_folder, topic_display = route_problem_to_topic_folder(topics)

                lc_problem_folder = sanitize_lc_package_folder(padded_id, title_str)
                full_package_name = f"{BASE_PACKAGE}.{topic_folder}.{lc_problem_folder}.java"

                problem_dir = os.path.join(DOCS_BASE_DIR, topic_folder, lc_problem_folder)
                os.makedirs(problem_dir, exist_ok=True)
                code_dir = os.path.join(problem_dir, "sql" if is_sql else "java")
                os.makedirs(code_dir, exist_ok=True)

                topic_index_md_path = os.path.join(DOCS_BASE_DIR, topic_folder, "README.md")
                base_class_name = f"Solution{padded_id}_{to_pascal_case_class_name(title_str)}"
                out_md_path = os.path.join(code_dir, f"{lc_problem_folder}_{'sql' if is_sql else 'java'}.md")
                target_ext = ".sql" if is_sql else ".java"

                if SKIP_IF_EXISTS and os.path.exists(out_md_path):
                    existing_sols = sorted(
                        os.path.join(code_dir, f)
                        for f in os.listdir(code_dir)
                        if f.startswith(base_class_name) and f.endswith(target_ext) and not f.endswith(("Test.java", "Test.sql"))
                    )
                    valid_existing, existing_contents = [], []
                    for sf in existing_sols:
                        with open(sf, "r", encoding="utf-8", errors="ignore") as f_chk:
                            txt = f_chk.read()
                            if "Starter Template" not in txt and not is_empty_starter_stub(txt):
                                valid_existing.append(sf)
                                existing_contents.append(txt)
                    if valid_existing:
                        repaired = []

                        # 1) problem statement missing from the solution files -> add it (files are otherwise untouched)
                        if statement_comment:
                            for i_f, sf in enumerate(valid_existing):
                                updated = inject_statement_comment(existing_contents[i_f], statement_comment, is_sql)
                                if updated != existing_contents[i_f]:
                                    with open(sf, "w", encoding="utf-8") as fw:
                                        fw.write(updated)
                                    existing_contents[i_f] = updated
                                    if "statement in source" not in repaired:
                                        repaired.append("statement in source")

                        # 2) test classes missing -> generate them
                        test_paths = []
                        if GENERATE_TEST_CLASSES and is_sql:
                            had = sum(os.path.exists(test_path_for(sf, "Test.sql")) for sf in valid_existing)
                            test_paths = write_sql_test_files(valid_existing, existing_contents, statement_text, title_str, prob_id)
                            if len(test_paths) > had:
                                repaired.append(f"{len(test_paths) - had} SQL test(s)")
                        elif GENERATE_TEST_CLASSES:
                            before = {test_path_for(sf, "Test.java") for sf in valid_existing}
                            missing_tests = [p for p in before if not os.path.exists(p)]
                            test_paths = write_java_test_files(
                                valid_existing, existing_contents, full_package_name, statement_text, title_str, url,
                                entry_hint, is_design, [False] * len(valid_existing)
                            )
                            if missing_tests:
                                repaired.append(f"{len(missing_tests)} test class(es)")

                        # 3) notes had the "premium / unavailable" placeholder, or lack the Test section -> rebuild notes
                        with open(out_md_path, "r", encoding="utf-8", errors="ignore") as fmd:
                            md_txt = fmd.read()
                        statement_was_missing = "Full problem description requires LeetCode Premium" in md_txt
                        tests_section_missing = bool(test_paths) and "## 🧪 Test Classes" not in md_txt
                        if (statement_html and statement_was_missing) or tests_section_missing:
                            meta = []
                            for i_f, txt in enumerate(existing_contents, 1):
                                m_lbl = re.search(r"Approach\s+\d+/\d+:\s*(.+)", txt)
                                meta.append({"label": m_lbl.group(1).strip() if m_lbl else f"Approach {i_f}"})
                            md_new = build_problem_markdown(
                                statement_html, prob_id, title_str, item["diff_cell"], patterns_str, url,
                                meta, existing_contents, valid_existing, code_dir,
                                topic_index_md_path, topic_display, lc_problem_folder, is_sql, session,
                                test_paths=test_paths
                            )
                            with open(out_md_path, "w", encoding="utf-8") as mf:
                                mf.write(md_new)
                            repaired.append("notes")

                        # 4) notes have no explanation yet -> insert it in place
                        with open(out_md_path, "r", encoding="utf-8", errors="ignore") as fmd:
                            md_txt = fmd.read()
                        if ADD_EXPLANATIONS and "#### 📝 Explanation" not in md_txt:
                            meta = []
                            for txt in existing_contents:
                                m_lbl = re.search(r"Approach\s+\d+/\d+:\s*(.+)", txt)
                                meta.append({"label": m_lbl.group(1).strip() if m_lbl else ""})
                            articles = fetch_community_solutions(session, slug, url, is_sql=is_sql, limit=6)
                            attach_article_explanations(meta, articles, url)
                            md_new = inject_explanations(md_txt, meta)
                            if md_new != md_txt:
                                with open(out_md_path, "w", encoding="utf-8") as mf:
                                    mf.write(md_new)
                                repaired.append("explanations")
                            time.sleep(random.uniform(MIN_DELAY, MAX_DELAY))

                        if ADD_PYTHON_SOLUTIONS and not is_sql:
                            py_count = add_python_solutions(session, q, slug, url, padded_id, problem_dir,
                                                            base_class_name, title_str, out_md_path,
                                                            statement_text, entry_hint, is_design)
                            print(f"   -> {py_count} Python solution(s).")

                        item["java_paths"] = valid_existing
                        item["note_md_path"] = out_md_path
                        topic_buckets[topic_folder].append(item)
                        status = f"updated: {', '.join(repaired)}" if repaired else "nothing to update"
                        print(f"   -> [{topic_folder}/{lc_problem_folder}] Already exists -> skipped ({status}).")
                        continue

                approaches = []
                seen_code_hashes = set()
                articles = []

                def add_approach(label, code):
                    if len(approaches) >= MAX_APPROACHES_PER_PROBLEM:
                        return
                    norm = re.sub(r"\s+", "", code)
                    if norm not in seen_code_hashes:
                        seen_code_hashes.add(norm)
                        approaches.append({"label": label, "code": code})

                # 1. Official Editorial Solutions (Java or SQL)
                editorial = q.get("solution") or {}
                if editorial.get("canSeeDetail") and editorial.get("content"):
                    for idx, code in enumerate(extract_code_blocks_from_markdown(editorial["content"], is_sql=is_sql), 1):
                        add_approach(f"Official Editorial #{idx}", code)

                # 2. LeetCode Community Solutions (Java or SQL)
                if len(approaches) < MAX_APPROACHES_PER_PROBLEM:
                    articles = fetch_community_solutions(session, slug, url, is_sql=is_sql, limit=6)
                    for art in articles:
                        if len(approaches) >= MAX_APPROACHES_PER_PROBLEM:
                            break
                        art_title = art.get("title") or ("Community SQL Query" if is_sql else "Community Solution")
                        for code in extract_code_blocks_from_markdown(art.get("content") or "", is_sql=is_sql):
                            add_approach(art_title, code)
                            break

                # 3. Walkccc Open-Source Multi-Approach Solutions (.sql or .java)
                if len(approaches) < MAX_APPROACHES_PER_PROBLEM:
                    for app in fetch_walkccc_approaches(session, padded_id, is_sql=is_sql):
                        add_approach(app["label"], app["code"])

                # 4. NeetCode Open-Source Solutions (.sql or .java)
                if len(approaches) < MAX_APPROACHES_PER_PROBLEM:
                    for app in fetch_neetcode_solution(session, padded_id, slug, is_sql=is_sql):
                        add_approach(app["label"], app["code"])

                # 5. Last-resort Starter Template
                if not approaches:
                    preferred_langs = ("mysql", "postgresql", "mssql", "oraclesql") if is_sql else ("java",)
                    for pref in preferred_langs:
                        for snip in snippets:
                            if snip.get("langSlug") == pref:
                                approaches.append({"label": "Starter Template", "code": snip["code"]})
                                break
                        if approaches:
                            break

                if ADD_EXPLANATIONS:
                    if not articles:
                        articles = fetch_community_solutions(session, slug, url, is_sql=is_sql, limit=6)
                    attach_article_explanations(approaches, articles, url)

                stale_starter = os.path.join(code_dir, f"{base_class_name}{target_ext}")
                if approaches and approaches[0]["label"] != "Starter Template" and os.path.exists(stale_starter):
                    os.remove(stale_starter)

                saved_paths = []
                saved_contents = []
                total_approaches = len(approaches)

                for i, app in enumerate(approaches):
                    suffix = f"_Approach{i+1}" if total_approaches > 1 else ""
                    stem_name = f"{base_class_name}{suffix}"
                    counter = 2
                    while stem_name in used_file_stems:
                        stem_name = f"{base_class_name}{suffix}_{counter}"
                        counter += 1
                    used_file_stems.add(stem_name)

                    sol_filepath = os.path.join(code_dir, f"{stem_name}{target_ext}")
                    if is_sql:
                        sol_content = format_as_sql_file(
                            app["code"], title_str, url, app["label"], i + 1, total_approaches, statement_comment
                        )
                    else:
                        sol_content = format_as_compilable_java(
                            app["code"], full_package_name, stem_name, title_str, url, app["label"], i + 1, total_approaches,
                            statement_comment
                        )

                    with open(sol_filepath, "w", encoding="utf-8") as sf:
                        sf.write(sol_content)

                    saved_paths.append(sol_filepath)
                    saved_contents.append(sol_content)

                test_paths = []
                if GENERATE_TEST_CLASSES and not is_sql and saved_paths:
                    test_paths = write_java_test_files(
                        saved_paths, saved_contents, full_package_name, statement_text, title_str, url,
                        entry_hint, is_design, [a["label"] == "Starter Template" for a in approaches]
                    )

                if GENERATE_TEST_CLASSES and is_sql and approaches and approaches[0]["label"] != "Starter Template":
                    test_paths = write_sql_test_files(saved_paths, saved_contents, statement_text, title_str, prob_id)

                markdown_content = build_problem_markdown(
                    statement_html, prob_id, title_str, item["diff_cell"], patterns_str, url,
                    approaches, saved_contents, saved_paths, code_dir,
                    topic_index_md_path, topic_display, lc_problem_folder, is_sql, session,
                    test_paths=test_paths
                )
                with open(out_md_path, "w", encoding="utf-8") as mf:
                    mf.write(markdown_content)

                if ADD_PYTHON_SOLUTIONS and not is_sql:
                    py_count = add_python_solutions(session, q, slug, url, padded_id, problem_dir,
                                                    base_class_name, title_str, out_md_path,
                                                            statement_text, entry_hint, is_design)
                    print(f"   -> {py_count} Python solution(s).")

                item["java_paths"] = saved_paths
                item["note_md_path"] = out_md_path
                topic_buckets[topic_folder].append(item)

                kind_label = "SQL query/queries" if is_sql else "Java approach(es)"
                test_note = f", {len(test_paths)} test class(es)" if test_paths else ""
                print(f"   -> [{topic_folder}/{lc_problem_folder}] Saved {len(saved_paths)} {kind_label}{test_note} & {os.path.basename(out_md_path)}")

                if pos % 10 == 0:
                    for f_name, d_name, _, _, _ in TOPIC_FOLDER_PRIORITY:
                        if topic_buckets[f_name]:
                            generate_topic_index_and_difficulty_sheets(f_name, d_name, topic_buckets[f_name])
                    generate_master_solutions_index(topic_buckets)

                time.sleep(random.uniform(MIN_DELAY, MAX_DELAY))

            for f_name, d_name, _, _, _ in TOPIC_FOLDER_PRIORITY:
                if topic_buckets[f_name]:
                    generate_topic_index_and_difficulty_sheets(f_name, d_name, topic_buckets[f_name])
            generate_master_solutions_index(topic_buckets)

        except KeyboardInterrupt:
            print("\nInterrupted! Saving topic READMEs, difficulty sheets, and master index...")
            for f_name, d_name, _, _, _ in TOPIC_FOLDER_PRIORITY:
                if topic_buckets[f_name]:
                    generate_topic_index_and_difficulty_sheets(f_name, d_name, topic_buckets[f_name])
            generate_master_solutions_index(topic_buckets)


if __name__ == "__main__":
    process_leetcode_project()
    print("\nDone! Roadmap-styled READMEs, difficulty sheets, problem notes (with statements), images, Java & SQL solutions and JUnit test classes generated in solutions/ and src/test/.")

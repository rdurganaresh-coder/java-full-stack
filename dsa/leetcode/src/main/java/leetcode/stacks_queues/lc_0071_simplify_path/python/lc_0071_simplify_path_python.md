[← Back to Stacks & Queues](../../README.md)

# 🧩 #71 — Simplify Path (Python)

## 📖 Problem Statement

You are given an _absolute_ path for a Unix-style file system, which always begins with a slash `'/'`. Your task is to transform this absolute path into its **simplified canonical path**.

The _rules_ of a Unix-style file system are as follows:

  * A single period `'.'` represents the current directory.
  * A double period `'..'` represents the previous/parent directory.
  * Multiple consecutive slashes such as `'//'` and `'///'` are treated as a single slash `'/'`.
  * Any sequence of periods that does **not match** the rules above should be treated as a **valid directory or** **file****name**. For example, `'...' `and `'....'` are valid directory or file names.



The simplified canonical path should follow these _rules_ :

  * The path must start with a single slash `'/'`.
  * Directories within the path must be separated by exactly one slash `'/'`.
  * The path must not end with a slash `'/'`, unless it is the root directory.
  * The path must not have any single or double periods (`'.'` and `'..'`) used to denote current or parent directories.



Return the **simplified canonical path**.

**Example 1:**

**Input:** path = "/home/"

**Output:** "/home"

**Explanation:**

The trailing slash should be removed.

**Example 2:**

**Input:** path = "/home//foo/"

**Output:** "/home/foo"

**Explanation:**

Multiple consecutive slashes are replaced by a single one.

**Example 3:**

**Input:** path = "/home/user/Documents/../Pictures"

**Output:** "/home/user/Pictures"

**Explanation:**

A double period `".."` refers to the directory up a level (the parent directory).

**Example 4:**

**Input:** path = "/../"

**Output:** "/"

**Explanation:**

Going one level up from the root directory is not possible.

**Example 5:**

**Input:** path = "/.../a/../b/c/../d/./"

**Output:** "/.../b/d"

**Explanation:**

`"..."` is a valid name for a directory in this problem.

**Constraints:**

  * `1 <= path.length <= 3000`
  * `path` consists of English letters, digits, period `'.'`, slash `'/'` or `'_'`.
  * `path` is a valid absolute Unix path.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0071_SimplifyPath_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_0071_simplify_path/Solution0071_SimplifyPath_Approach1_test.py) · [`Solution0071_SimplifyPath_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_0071_simplify_path/Solution0071_SimplifyPath_Approach2_test.py) · [`Solution0071_SimplifyPath_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_0071_simplify_path/Solution0071_SimplifyPath_Approach3_test.py)

### 🐍 Python 1: 【Video】Stack Solution — [`Solution0071_SimplifyPath_Approach1.py`](./Solution0071_SimplifyPath_Approach1.py)

#### 📝 Explanation

The challenge is to process a given file path and convert it into its simplest canonical form.

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Problem Requirements**

A Unix-style file path uses "/" as a separator between directories. The task is to simplify the path while adhering to the following rules:

- `"."` refers to the current directory and can be ignored.
- `".."` moves up one directory, provided there is a parent directory to move to.
- Multiple consecutive slashes (`"//"`) should be treated as a single slash.

**Example**

**Input:**

**Output:**

**Approach to Solve the Problem**

The solution processes the file path component by component, using a stack to keep track of the current directory structure. By processing each segment in order and applying the rules, we can construct the canonical path efficiently.

**Code Explanation**

**Key Insights**

1. **Splitting the Path**:
   - The input path is split into components using `split("/")`. This separates directories, `"."`, and `".."` into manageable parts.

2. **Using a Stack**:
   - A stack (`st`) is used to keep track of valid directory components.
   - Pushing to the stack simulates moving into a directory.
   - Popping from the stack simulates moving up a directory (when encountering `".."`).

3. **Skipping Unnecessary Components**:
   - Empty components (from consecutive slashes) and `"."` are ignored.

4. **Joining the Result**:
   - After processing all components, the stack contains the valid directory structure. The canonical path is formed by joining these components with `"/"`.

---

---

**Example Walkthrough**

Let’s walk through the example path:

**Initialization:**

**Processing Components:**
- `""`: Skip.
- `"home"`: Push to stack: `st = ["home"]`.
- `".."`: Pop from stack: `st = []`.
- `"usr"`: Push to stack: `st = ["usr"]`.
- `""`: Skip.
- `"bin"`: Push to stack: `st = ["usr", "bin"]`.
- `"."`: Skip.
- `"script"`: Push to stack: `st = ["usr", "bin", "script"]`.

**Final Result:**

**Complexity Analysis**

- **Time Complexity**: **O(n)**
  - Splitting the path and iterating through the components both take linear time relative to the length of the input string.
- **Space Complexity**: **O(n)**
  - The stack requires space proportional to the number of valid directory components.

**Conclusion**

This solution effectively simplifies a Unix-style file path by using a stack to handle directory traversal. By processing each component systematically, we ensure the resulting path is in its canonical form. This approach is efficient and easy to adapt to similar file path problems.

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/simplify-path/solutions/6210383/)_

```python
class Solution0071_SimplifyPath_Approach1:
    def simplifyPath(self, path: str) -> str:
        components = path.split("/")
        st = []

        for comp in components:
            if comp == "" or comp == ".":
                continue

            if comp == "..":
                if st:
                    st.pop()
            else:
                st.append(comp)

        return "/" + "/".join(st)
```

### 🐍 Python 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution0071_SimplifyPath_Approach2.py`](./Solution0071_SimplifyPath_Approach2.py)

#### 📝 Explanation

----

**Intuition**

The problem requires us to simplify a given Unix-style file path. This means:
1. Removing redundant slashes (`/`).
2. Resolving `.` (current directory) and `..` (move one directory up).
3. Ensuring the path remains **absolute**, meaning it always starts with `/`.

To achieve this, we can **split the path into meaningful components**, process them using a **stack**, and construct the simplified path accordingly.

---

**Approach**

1. **Parse the Path:**
   - Split the string on `/` to get individual directory names.
   - Ignore empty strings and `.` (current directory).

2. **Use a Stack:**
   - If a component is `..`, pop the last element from the stack (if not empty).
   - Otherwise, add valid directory names to the stack.

3. **Construct the Final Path:**
   - Join elements from the stack using `/`.
   - Ensure the result is absolute (always starts with `/`).
   - If the stack is empty, return `/` (root directory).

---

**Complexity Analysis**

- **Time Complexity:** \(O(n)\) — We iterate over the input once, and stack operations (push/pop) are \(O(1)\).
- **Space Complexity:** \(O(n)\) — The stack stores valid directory names.

---

**Pattern to split**

---

---

**Summary**

- We use **string splitting** and **stack processing** to efficiently simplify the path.
- **Edge cases** like multiple slashes (`///`), single dot (`.`), and double dots (`..`) are handled.
- The solution is **linear** in both time and space complexity.
----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/simplify-path/solutions/6477884/)_

```python
class Solution0071_SimplifyPath_Approach2:
    def simplifyPath(self, path: str) -> str:
        stack = []

        for dir in path.split("/"):
            if dir == "" or dir == ".": continue
            if dir == "..":
                if stack: stack.pop()
            else:
                stack.append(dir)

        return "/" + "/".join(stack)
```

### 🐍 Python 3: NeetCode Python — [`Solution0071_SimplifyPath_Approach3.py`](./Solution0071_SimplifyPath_Approach3.py)

```python
class Solution0071_SimplifyPath_Approach3:
    def simplifyPath(self, path: str) -> str:

        stack = []

        for i in path.split("/"):
            #  if i == "/" or i == '//', it becomes '' (empty string)

            if i == "..":
                if stack:
                    stack.pop()
            elif i == "." or i == '':
                # skip "." or an empty string
                continue
            else:
                stack.append(i)

        res = "/" + "/".join(stack)
        return res
```

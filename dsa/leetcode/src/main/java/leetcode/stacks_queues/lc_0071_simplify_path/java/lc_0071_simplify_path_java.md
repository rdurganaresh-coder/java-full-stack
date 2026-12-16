<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #71 — Simplify Path

### *Stacks & Queues · String, Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#71** | 🟡 Medium | String, Stack | [`Solution0071_SimplifyPath_Approach1.java`](./Solution0071_SimplifyPath_Approach1.java) · [`Solution0071_SimplifyPath_Approach2.java`](./Solution0071_SimplifyPath_Approach2.java) | [Open Problem](https://leetcode.com/problems/simplify-path/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Stack Solution — [`Solution0071_SimplifyPath_Approach1.java`](./Solution0071_SimplifyPath_Approach1.java)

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

```java
import java.util.*;

public class Solution0071_SimplifyPath_Approach1 {
    public String simplifyPath(String path) {
        String[] components = path.split("/");
        Stack<String> st = new Stack<>();

        for (String comp : components) {
            if (comp.equals("") || comp.equals(".")) {
                continue;
            }

            if (comp.equals("..")) {
                if (!st.isEmpty()) {
                    st.pop();
                }
            } else {
                st.push(comp);
            }
        }

        StringBuilder sb = new StringBuilder();
        while (!st.isEmpty()) {
            sb.insert(0, "/" + st.pop());
        }

        return sb.length() == 0 ? "/" : sb.toString();        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0071_SimplifyPath_Approach2.java`](./Solution0071_SimplifyPath_Approach2.java)

```java
import java.util.*;

public class Solution0071_SimplifyPath_Approach2 {
    public String simplifyPath(String path) {
        Stack<String> stack = new Stack<>();
        StringBuilder curr = new StringBuilder();

        String newPath = path + "/";

        for(int i=0;i<newPath.length();i++) {
            char ch = newPath.charAt(i);

            if(ch == '/') {
                if(curr.toString().equals("..")) {
                    if(!stack.isEmpty()) {
                        stack.pop();
                    } 
                } else if(!curr.isEmpty() && !curr.toString().equals(".")) {
                    stack.push(curr.toString());
                }

                curr = new StringBuilder();
            } else {
                curr.append(ch);
            }
        }

        curr = new StringBuilder();

        while(!stack.isEmpty()) {
            curr.insert(0, "/" + stack.pop());
        }

        if(curr.length() == 0) {
            curr.append('/');
        }

        return curr.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0071_SimplifyPath_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0071_simplify_path/java/Solution0071_SimplifyPath_Approach1Test.java)
- [`Solution0071_SimplifyPath_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0071_simplify_path/java/Solution0071_SimplifyPath_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

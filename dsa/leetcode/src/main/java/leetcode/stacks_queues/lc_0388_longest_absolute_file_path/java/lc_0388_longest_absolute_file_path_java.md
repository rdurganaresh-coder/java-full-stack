<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #388 — Longest Absolute File Path

### *Stacks & Queues · String, Stack, Depth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#388** | 🟡 Medium | String, Stack, Depth-First Search | [`Solution0388_LongestAbsoluteFilePath.java`](./Solution0388_LongestAbsoluteFilePath.java) | [Open Problem](https://leetcode.com/problems/longest-absolute-file-path/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Suppose we have a file system that stores both files and directories. An example of one system is represented in the following picture:

![](./images/lc_0388_longest_absolute_file_path_img1.jpg)

Here, we have `dir` as the only directory in the root. `dir` contains two subdirectories, `subdir1` and `subdir2`. `subdir1` contains a file `file1.ext` and subdirectory `subsubdir1`. `subdir2` contains a subdirectory `subsubdir2`, which contains a file `file2.ext`.

In text form, it looks like this (with ⟶ representing the tab character):
    
    
    dir
    ⟶ subdir1
    ⟶ ⟶ file1.ext
    ⟶ ⟶ subsubdir1
    ⟶ subdir2
    ⟶ ⟶ subsubdir2
    ⟶ ⟶ ⟶ file2.ext
    

If we were to write this representation in code, it will look like this: `"dir\n\tsubdir1\n\t\tfile1.ext\n\t\tsubsubdir1\n\tsubdir2\n\t\tsubsubdir2\n\t\t\tfile2.ext"`. Note that the `'\n'` and `'\t'` are the new-line and tab characters.

Every file and directory has a unique **absolute path** in the file system, which is the order of directories that must be opened to reach the file/directory itself, all concatenated by `'/'s`. Using the above example, the **absolute path** to `file2.ext` is `"dir/subdir2/subsubdir2/file2.ext"`. Each directory name consists of letters, digits, and/or spaces. Each file name is of the form `name.extension`, where `name` and `extension` consist of letters, digits, and/or spaces.

Given a string `input` representing the file system in the explained format, return _the length of the**longest absolute path** to a **file** in the abstracted file system_. If there is no file in the system, return `0`.

**Note** that the testcases are generated such that the file system is valid and no file or directory name has length 0.

**Example 1:**

![](./images/lc_0388_longest_absolute_file_path_img2.jpg)
    
    
    **Input:** input = "dir\n\tsubdir1\n\tsubdir2\n\t\tfile.ext"
    **Output:** 20
    **Explanation:** We have only one file, and the absolute path is "dir/subdir2/file.ext" of length 20.
    

**Example 2:**

![](./images/lc_0388_longest_absolute_file_path_img3.jpg)
    
    
    **Input:** input = "dir\n\tsubdir1\n\t\tfile1.ext\n\t\tsubsubdir1\n\tsubdir2\n\t\tsubsubdir2\n\t\t\tfile2.ext"
    **Output:** 32
    **Explanation:** We have two files:
    "dir/subdir1/file1.ext" of length 21
    "dir/subdir2/subsubdir2/file2.ext" of length 32.
    We return 32 since it is the longest absolute path to a file.
    

**Example 3:**
    
    
    **Input:** input = "a"
    **Output:** 0
    **Explanation:** We do not have any files, just a single directory named "a".
    

**Constraints:**

  * `1 <= input.length <= 10^4`
  * `input` may contain lowercase or uppercase English letters, a new line character `'\n'`, a tab character `'\t'`, a dot `'.'`, a space `' '`, and digits.
  * All file and directory names have **positive** length.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy solution | Stack | Beats 100%  ✨ — [`Solution0388_LongestAbsoluteFilePath.java`](./Solution0388_LongestAbsoluteFilePath.java)

#### 📝 Explanation

**Intuition**

The problem involves finding the longest absolute file path in a given text representation of a file system. The key observation is that the file system can be visualized as a tree where each `\t` represents the depth of a directory or file. By processing the input line by line, we can calculate the length of the path to each file and track the maximum length.

**Approach**

1. **Splitting by `\n`**:
   - The input is split by `\n` to process each directory or file individually.
   - Each line represents a file or directory and the depth of the line is determined by counting the leading `\t`.

2. **Calculate Depth**:
   - Count the number of leading `\t` in a line to determine the depth of the current file or directory in the tree structure.

3. **Using a Stack**:
   - Use a stack to maintain the cumulative lengths of the paths at each depth.
   - When moving to a shallower depth, remove unnecessary lengths from the stack.

4. **Calculate Path Lengths**:
   - For each line:
     - If it represents a file (contains a `.`) calculate the absolute path length and update the maximum length (`maxlength`).
     - If it’s a directory, calculate its cumulative length and push it onto the stack.

5. **Return Maximum Length**:
   - After processing all lines, the `maxlength` holds the length of the longest absolute file path.

---

**Complexity**

- **Time Complexity**:
  - `O(n)`, where `n` is the length of the input string. Each character is processed once.
- **Space Complexity**:
  - `O(d)`, where `d` is the maximum depth of the file system, as the stack stores lengths for each depth.

---

**Explanation of Key Ideas**

1. **Calculating Depth**:
   - The depth is determined by counting the leading `\t` characters in each line. The number of `\t` directly corresponds to how nested the file or directory is.

2. **Why Split by `\n`**:
   - The input string represents the file system where each line corresponds to a file or directory. Splitting by `\n` allows us to process each entry individually.

3. **Using a Stack**:
   - The stack stores the cumulative lengths of paths at each depth.
   - When transitioning to a shallower depth, elements are popped to maintain consistency.

4. **File vs Directory**:
   - A line is a file if it contains a `.`; otherwise, it’s a directory.
   - For files, the absolute path length is calculated and compared with the current maximum.
   - For directories, the cumulative length is pushed to the stack for future calculations.

---

**Dry Run**

**Input**

---

**Initialization**

- **`maxlength`**: `0`
- **`stack`**: `[]`

---

**Processing Lines**

| **Line**                  | **Depth** | **Name**          | **Length** | **Stack**           | **`maxlength`** |
|----------------------------|-----------|-------------------|------------|---------------------|------------------|
| `"dir"`                   | `0`       | `"dir"`           | `3`        | `[3]`               | `0`              |
| `"\tsubdir1"`             | `1`       | `"subdir1"`       | `3 + 7 + 1 = 11` | `[3, 11]`         | `0`              |
| `"\t\tfile1.ext"`         | `2`       | `"file1.ext"`     | `11 + 9 + 1 = 21` | `[3, 11]`        | `21`             |
| `"\t\tsubsubdir1"`        | `2`       | `"subsubdir1"`    | `11 + 10 + 1 = 22` | `[3, 11, 22]`    | `21`             |
| `"\tsubdir2"`             | `1`       | `"subdir2"`       | `3 + 7 + 1 = 11` | `[3, 11]`         | `21`             |
| `"\t\tsubsubdir2"`        | `2`       | `"subsubdir2"`    | `11 + 10 + 1 = 22` | `[3, 11, 22]`    | `21`             |
| `"\t\t\tfile2.ext"`       | `3`       | `"file2.ext"`     | `22 + 9 + 1 = 32` | `[3, 11, 22]`     | `32`             |

---

**Output**

- **Longest Path**: `"dir/subdir2/subsubdir2/file2.ext"`
- **Length**: `32`

THANK YOU !!

_Explanation source: [original post](https://leetcode.com/problems/longest-absolute-file-path/solutions/6264473/)_

```java
import java.util.*;

public class Solution0388_LongestAbsoluteFilePath {
    public int lengthLongestPath(String input) {
        int maxlength = 0;
        Stack<Integer> pathlengths = new Stack<>();
        String[] lines = input.split("\n");
        
        for (String line : lines) {
            int depth = 0;

            while (line.charAt(depth) == '\t') {
                depth++;
            }

            while (pathlengths.size() > depth) {
                pathlengths.pop();
            }

            String name = line.substring(depth);
            int length = (pathlengths.isEmpty() ? 0 : pathlengths.peek()) + name.length() + (pathlengths.isEmpty() ? 0 : 1);

            if (name.contains(".")) {
                maxlength = Math.max(maxlength, length);
            } else {
                pathlengths.push(length);
            }
        }
        return maxlength;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0388_LongestAbsoluteFilePathTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0388_longest_absolute_file_path/java/Solution0388_LongestAbsoluteFilePathTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

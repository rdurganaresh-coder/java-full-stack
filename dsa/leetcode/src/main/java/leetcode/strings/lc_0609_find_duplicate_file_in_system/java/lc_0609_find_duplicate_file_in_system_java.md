<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #609 — Find Duplicate File in System

### *Strings · Array, Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#609** | 🟡 Medium | Array, Hash Table, String | [`Solution0609_FindDuplicateFileInSystem_Approach1.java`](./Solution0609_FindDuplicateFileInSystem_Approach1.java) · [`Solution0609_FindDuplicateFileInSystem_Approach2.java`](./Solution0609_FindDuplicateFileInSystem_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-duplicate-file-in-system/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a list `paths` of directory info, including the directory path, and all the files with contents in this directory, return _all the duplicate files in the file system in terms of their paths_. You may return the answer in **any order**.

A group of duplicate files consists of at least two files that have the same content.

A single directory info string in the input list has the following format:

  * `"root/d1/d2/.../dm f1.txt(f1_content) f2.txt(f2_content) ... fn.txt(fn_content)"`



It means there are `n` files `(f1.txt, f2.txt ... fn.txt)` with content `(f1_content, f2_content ... fn_content)` respectively in the directory "`root/d1/d2/.../dm"`. Note that `n >= 1` and `m >= 0`. If `m = 0`, it means the directory is just the root directory.

The output is a list of groups of duplicate file paths. For each group, it contains all the file paths of the files that have the same content. A file path is a string that has the following format:

  * `"directory_path/file_name.txt"`



**Example 1:**
    
    
    **Input:** paths = ["root/a 1.txt(abcd) 2.txt(efgh)","root/c 3.txt(abcd)","root/c/d 4.txt(efgh)","root 4.txt(efgh)"]
    **Output:** [["root/a/2.txt","root/c/d/4.txt","root/4.txt"],["root/a/1.txt","root/c/3.txt"]]
    

**Example 2:**
    
    
    **Input:** paths = ["root/a 1.txt(abcd) 2.txt(efgh)","root/c 3.txt(abcd)","root/c/d 4.txt(efgh)"]
    **Output:** [["root/a/2.txt","root/c/d/4.txt"],["root/a/1.txt","root/c/3.txt"]]
    

**Constraints:**

  * `1 <= paths.length <= 2 * 10^4`
  * `1 <= paths[i].length <= 3000`
  * `1 <= sum(paths[i].length) <= 5 * 10^5`
  * `paths[i]` consist of English letters, digits, `'/'`, `'.'`, `'('`, `')'`, and `' '`.
  * You may assume no files or directories share the same name in the same directory.
  * You may assume each given directory info represents a unique directory. A single blank space separates the directory path and file info.



**Follow up:**

  * Imagine you are given a real file system, how will you search files? DFS or BFS?
  * If the file content is very large (GB level), how will you modify your solution?
  * If you can only read the file by 1kb each time, how will you modify your solution?
  * What is the time complexity of your modified solution? What is the most time-consuming part and memory-consuming part of it? How to optimize?
  * How to make sure the duplicated files you find are not false positive?

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0609_FindDuplicateFileInSystem_Approach1.java`](./Solution0609_FindDuplicateFileInSystem_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

**Idea**

The order to group duplicate files, we should use a **map** to store the file paths by content value. For each string (**pStr**) in **paths**, we can iterate through the string up to the first space to find the **path**. Then we can iterate through the remainder of **pStr** and use two more pointers (**j, k**) to mark the indexes around the filename (**file**) and contents (**cont**).

When we find a **\')\'**, we\'ve found the end of a complete entry, so we should add it to our content map (**contMap**) by merging **path** and **file** (with a **\'/\'** between) and storing the result in **contMap** under **cont**.

Once we\'ve added all files to **contMap**, we can iterate through its values and add any groups that are larger than **1** (indicating duplicates) to our answer array (**ans**) before we **return ans**.

 - _**Time Complexity: O(N + C)** where **N** is the total number of files and **C** is the number of different keys in **contMap**_
 - _**Space Complexity: O(N)** for **N** files in **contMap**_

---

**Implementation**

Python is much faster when using **split()** as opposed to direct iteration through the strings.

Java is faster when using a **StringBuilder** to compile the **path + file** before entry into **contMap**.

---

**Javascript Code**

The best result for the code below is **104ms / 52.6MB** (beats 100% / 90%).

---

**Python Code**

The best result for the code below is **76ms / 24.0MB** (beats 95% / 70%).

---

**Java Code**

The best result for the code below is **12ms / 48.5MB** (beats 100% / 46%).

---

**C++ Code**

The best result for the code below is **76ms / 36.5MB** (beats 92% / 78%).

_Explanation source: [original post](https://leetcode.com/problems/find-duplicate-file-in-system/solutions/1215552/)_

```java
import java.util.*;

public class Solution0609_FindDuplicateFileInSystem_Approach1 {
    public List < List < String >> findDuplicate(String[] paths) {
        List < String[] > list = new ArrayList < > ();
        for (String path: paths) {
            String[] values = path.split(" ");
            for (int i = 1; i < values.length; i++) {
                String[] name_cont = values[i].split("\\(");
                name_cont[1] = name_cont[1].replace(")", "");
                list.add(new String[] {
                    values[0] + "/" + name_cont[0], name_cont[1]
                });
            }
        }
        boolean[] visited = new boolean[list.size()];
        List < List < String >> res = new ArrayList < > ();
        for (int i = 0; i < list.size() - 1; i++) {
            if (visited[i])
                continue;
            List < String > l = new ArrayList < > ();
            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(i)[1].equals(list.get(j)[1])) {
                    l.add(list.get(j)[0]);
                    visited[j] = true;
                }
            }
            if (l.size() > 0) {
                l.add(list.get(i)[0]);
                res.add(l);
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0609_FindDuplicateFileInSystem_Approach2.java`](./Solution0609_FindDuplicateFileInSystem_Approach2.java)

```java
import java.util.*;

public class Solution0609_FindDuplicateFileInSystem_Approach2 {
    public List < List < String >> findDuplicate(String[] paths) {
        HashMap < String, List < String >> map = new HashMap < > ();
        for (String path: paths) {
            String[] values = path.split(" ");
            for (int i = 1; i < values.length; i++) {
                String[] name_cont = values[i].split("\\(");
                name_cont[1] = name_cont[1].replace(")", "");
                List < String > list = map.getOrDefault(name_cont[1], new ArrayList < String > ());
                list.add(values[0] + "/" + name_cont[0]);
                map.put(name_cont[1], list);
            }
        }
        List < List < String >> res = new ArrayList < > ();
        for (String key: map.keySet()) {
            if (map.get(key).size() > 1)
                res.add(map.get(key));
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0609_FindDuplicateFileInSystem_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0609_find_duplicate_file_in_system/java/Solution0609_FindDuplicateFileInSystem_Approach1Test.java)
- [`Solution0609_FindDuplicateFileInSystem_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0609_find_duplicate_file_in_system/java/Solution0609_FindDuplicateFileInSystem_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

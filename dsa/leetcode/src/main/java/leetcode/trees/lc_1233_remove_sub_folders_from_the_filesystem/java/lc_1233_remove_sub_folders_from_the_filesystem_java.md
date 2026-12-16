<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1233 — Remove Sub-Folders from the Filesystem

### *Trees & Tries · Array, String, Depth-First Search, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1233** | 🟡 Medium | Array, String, Depth-First Search, Trie | [`Solution1233_RemoveSubFoldersFromTheFilesystem_Approach1.java`](./Solution1233_RemoveSubFoldersFromTheFilesystem_Approach1.java) · [`Solution1233_RemoveSubFoldersFromTheFilesystem_Approach2.java`](./Solution1233_RemoveSubFoldersFromTheFilesystem_Approach2.java) · [`Solution1233_RemoveSubFoldersFromTheFilesystem_Approach3.java`](./Solution1233_RemoveSubFoldersFromTheFilesystem_Approach3.java) | [Open Problem](https://leetcode.com/problems/remove-sub-folders-from-the-filesystem/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a list of folders `folder`, return _the folders after removing all**sub-folders** in those folders_. You may return the answer in **any order**.

If a `folder[i]` is located within another `folder[j]`, it is called a **sub-folder** of it. A sub-folder of `folder[j]` must start with `folder[j]`, followed by a `"/"`. For example, `"/a/b"` is a sub-folder of `"/a"`, but `"/b"` is not a sub-folder of `"/a/b/c"`.

The format of a path is one or more concatenated strings of the form: `'/'` followed by one or more lowercase English letters.

  * For example, `"/leetcode"` and `"/leetcode/problems"` are valid paths while an empty string and `"/"` are not.



**Example 1:**
    
    
    **Input:** folder = ["/a","/a/b","/c/d","/c/d/e","/c/f"]
    **Output:** ["/a","/c/d","/c/f"]
    **Explanation:** Folders "/a/b" is a subfolder of "/a" and "/c/d/e" is inside of folder "/c/d" in our filesystem.
    

**Example 2:**
    
    
    **Input:** folder = ["/a","/a/b/c","/a/b/d"]
    **Output:** ["/a"]
    **Explanation:** Folders "/a/b/c" and "/a/b/d" will be removed because they are subfolders of "/a".
    

**Example 3:**
    
    
    **Input:** folder = ["/a/b/c","/a/b/ca","/a/b/d"]
    **Output:** ["/a/b/c","/a/b/ca","/a/b/d"]
    

**Constraints:**

  * `1 <= folder.length <= 4 * 10^4`
  * `2 <= folder[i].length <= 100`
  * `folder[i]` contains only lowercase letters and `'/'`.
  * `folder[i]` always starts with the character `'/'`.
  * Each folder name is **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1233_RemoveSubFoldersFromTheFilesystem_Approach1.java`](./Solution1233_RemoveSubFoldersFromTheFilesystem_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Complexity**

- Time complexity: O(n log n)

- Space complexity: O(n)

**Explained step by step**

---

1. Input Understanding:

- Takes a list of folder paths as input
- Returns a list of folder paths with all subfolders removed
- Example input: ["/a","/a/b","/c/d","/c/d/e","/c"]

2. Sorting Step:

- Sorts folders lexicographically
- This ensures parent folders come before their subfolders
- Example after sort: ["/a", "/a/b", "/c", "/c/d", "/c/d/e"]

3. Initialize Result:

- Starts the result list with the first folder
- First folder can\'t be a subfolder of anything since list is sorted

4. Iteration and Checking:

- Iterates through remaining folders
- For each folder:
    - Gets the last added folder and adds \'/\' to it
    - Checks if current folder starts with last_folder path
    - If it doesn\'t start with last_folder, it\'s not a subfolder and gets added

5. How the Check Works:

- Example with "/a" as last_folder:
    - "/a/" + "b" would be a subfolder (starts with "/a/")
    - "/c" would not be a subfolder (doesn\'t start with "/a/")

**Example walkthrough:**

The key insight is that by sorting first, we ensure parent folders are processed before their subfolders, allowing us to skip all subfolders of a parent folder we\'ve already added.

---
**[Interview Questions and Answers Repository](https://github.com/RooTinfinite/Interview-questions-and-answers)**

**Interview Priorities**

| Patterns                | Difficulty | Interview Frequently           |
|----------------------|---------------------|----------------------|
| **Two Pointers**         | **Easy**                | **High**                 |
| **Sliding Window**       | **Easy**                | **High**                 |
| **Breadth-First Search** | **Easy**                | **High**                 |
| **Depth-First Search**   | **Medium**              | **High**                 |
| **[Backtracking](https://leetcode.com/problems/letter-combinations-of-a-phone-number/solutions/5976064/complex-backtracking-interview-prepare-list-of-backtracking-questions-beats-100)**         | **High**                | **High**                 |
| Heap                 | Medium              | Medium               |
| Binary Search        | Easy                | Medium               |
| [Dynamic Programming](https://leetcode.com/problem-list/atwflvk7/)  | High                | Medium               |
| Divide and Conquer   | Medium              | Low                  |
| Trie                 | Medium              | Low                  |
| Union Find           | Medium              | Low                  |
| Greedy               | High                | Low                  |

_Explanation source: [original post](https://leetcode.com/problems/remove-sub-folders-from-the-filesystem/solutions/5964641/)_

```java
import java.util.*;

public class Solution1233_RemoveSubFoldersFromTheFilesystem_Approach1 {

    public List<String> removeSubfolders(String[] folder) {
        // Create a set to store all folder paths for fast lookup
        Set<String> folderSet = new HashSet<>(Arrays.asList(folder));
        List<String> result = new ArrayList<>();

        // Iterate through each folder to check if it's a sub-folder
        for (String f : folder) {
            boolean isSubFolder = false;
            String prefix = f;

            // Check all prefixes of the current folder path
            while (!prefix.isEmpty()) {
                int pos = prefix.lastIndexOf('/');
                if (pos == -1) break;

                // Reduce the prefix to its parent folder
                prefix = prefix.substring(0, pos);

                // If the parent folder exists in the set, mark as sub-folder
                if (folderSet.contains(prefix)) {
                    isSubFolder = true;
                    break;
                }
            }

            // If not a sub-folder, add it to the result
            if (!isSubFolder) {
                result.add(f);
            }
        }

        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1233_RemoveSubFoldersFromTheFilesystem_Approach2.java`](./Solution1233_RemoveSubFoldersFromTheFilesystem_Approach2.java)

```java
import java.util.*;

public class Solution1233_RemoveSubFoldersFromTheFilesystem_Approach2 {

    public List<String> removeSubfolders(String[] folder) {
        // Sort the folders alphabetically
        Arrays.sort(folder);

        // Initialize the result list and add the first folder
        List<String> result = new ArrayList<>();
        result.add(folder[0]);

        // Iterate through each folder and check if it's a sub-folder of the last added folder in the result
        for (int i = 1; i < folder.length; i++) {
            String lastFolder = result.get(result.size() - 1);
            lastFolder += '/';

            // Check if the current folder starts with the last added folder path
            if (!folder[i].startsWith(lastFolder)) {
                result.add(folder[i]);
            }
        }

        // Return the result containing only non-sub-folders
        return result;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1233_RemoveSubFoldersFromTheFilesystem_Approach3.java`](./Solution1233_RemoveSubFoldersFromTheFilesystem_Approach3.java)

```java
import java.util.*;

public class Solution1233_RemoveSubFoldersFromTheFilesystem_Approach3 {

    static class TrieNode {

        boolean isEndOfFolder;
        HashMap<String, TrieNode> children;

        TrieNode() {
            this.isEndOfFolder = false;
            this.children = new HashMap<>();
        }
    }

    TrieNode root;

    Solution1233_RemoveSubFoldersFromTheFilesystem_Approach3() {
        this.root = new TrieNode();
    }

    public List<String> removeSubfolders(String[] folder) {
        // Build Trie from folder paths
        for (String path : folder) {
            TrieNode currentNode = root;
            String[] folderNames = path.split("/");

            for (String folderName : folderNames) {
                // Skip empty folder names
                if (folderName.equals("")) continue;
                // Create new node if it doesn't exist
                if (!currentNode.children.containsKey(folderName)) {
                    currentNode.children.put(folderName, new TrieNode());
                }
                currentNode = currentNode.children.get(folderName);
            }
            // Mark the end of the folder path
            currentNode.isEndOfFolder = true;
        }

        // Check each path for subfolders
        List<String> result = new ArrayList<>();
        for (String path : folder) {
            TrieNode currentNode = root;
            String[] folderNames = path.split("/");
            boolean isSubfolder = false;

            for (int i = 0; i < folderNames.length; i++) {
                // Skip empty folder names
                if (folderNames[i].equals("")) continue;

                TrieNode nextNode = currentNode.children.get(folderNames[i]);
                // Check if the current folder path is a subfolder of an
                // existing folder
                if (nextNode.isEndOfFolder && i != folderNames.length - 1) {
                    isSubfolder = true;
                    break; // Found a sub-folder
                }

                currentNode = nextNode;
            }
            // If not a sub-folder, add to the result
            if (!isSubfolder) result.add(path);
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1233_RemoveSubFoldersFromTheFilesystem_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1233_remove_sub_folders_from_the_filesystem/java/Solution1233_RemoveSubFoldersFromTheFilesystem_Approach1Test.java)
- [`Solution1233_RemoveSubFoldersFromTheFilesystem_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1233_remove_sub_folders_from_the_filesystem/java/Solution1233_RemoveSubFoldersFromTheFilesystem_Approach2Test.java)
- [`Solution1233_RemoveSubFoldersFromTheFilesystem_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1233_remove_sub_folders_from_the_filesystem/java/Solution1233_RemoveSubFoldersFromTheFilesystem_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

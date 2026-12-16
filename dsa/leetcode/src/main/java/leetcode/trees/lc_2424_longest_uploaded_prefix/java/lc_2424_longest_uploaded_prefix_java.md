<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2424 — Longest Uploaded Prefix

### *Trees & Tries · Hash Table, Binary Search, Union-Find, Design, Binary Indexed Tree, Segment Tree, Heap (Priority Queue), Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2424** | 🟡 Medium | Hash Table, Binary Search, Union-Find, Design, Binary Indexed Tree, Segment Tree, Heap (Priority Queue), Ordered Set | [`Solution2424_LongestUploadedPrefix.java`](./Solution2424_LongestUploadedPrefix.java) | [Open Problem](https://leetcode.com/problems/longest-uploaded-prefix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a stream of `n` videos, each represented by a **distinct** number from `1` to `n` that you need to "upload" to a server. You need to implement a data structure that calculates the length of the **longest uploaded prefix** at various points in the upload process.

We consider `i` to be an uploaded prefix if all videos in the range `1` to `i` (**inclusive**) have been uploaded to the server. The longest uploaded prefix is the **maximum** value of `i` that satisfies this definition.  
  
Implement the `LUPrefix `class:

  * `LUPrefix(int n)` Initializes the object for a stream of `n` videos.
  * `void upload(int video)` Uploads `video` to the server.
  * `int longest()` Returns the length of the **longest uploaded prefix** defined above.



**Example 1:**
    
    
    **Input**
    ["LUPrefix", "upload", "longest", "upload", "longest", "upload", "longest"]
    [[4], [3], [], [1], [], [2], []]
    **Output**
    [null, null, 0, null, 1, null, 3]
    
    **Explanation**
    LUPrefix server = new LUPrefix(4);   // Initialize a stream of 4 videos.
    server.upload(3);                    // Upload video 3.
    server.longest();                    // Since video 1 has not been uploaded yet, there is no prefix.
                                         // So, we return 0.
    server.upload(1);                    // Upload video 1.
    server.longest();                    // The prefix [1] is the longest uploaded prefix, so we return 1.
    server.upload(2);                    // Upload video 2.
    server.longest();                    // The prefix [1,2,3] is the longest uploaded prefix, so we return 3.
    

**Constraints:**

  * `1 <= n <= 10^5`
  * `1 <= video <= n`
  * All values of `video` are **distinct**.
  * At most `2 * 10^5` calls **in total** will be made to `upload` and `longest`.
  * At least one call will be made to `longest`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2424_LongestUploadedPrefix.java`](./Solution2424_LongestUploadedPrefix.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Self explanatory solution**

meme :

***let\'s connect :***

\uD83D\uDE80 [www.linkedin.com/in/harshitmaurya](https://www.linkedin.com/in/harshitmaurya/)
\uD83D\uDE80 [twitter.com/HarshitMaurya_](https://twitter.com/HarshitMaurya_)

_Explanation source: [original post](https://leetcode.com/problems/longest-uploaded-prefix/solutions/2646491/)_

```java
import java.util.*;

public class Solution2424_LongestUploadedPrefix {
    class LUPrefix {
    
        public LUPrefix(int n) {
            
        }
        
        public void upload(int video) {
            
        }
        
        public int longest() {
            
        }
    }
    
    /**
     * Your LUPrefix object will be instantiated and called as such:
     * LUPrefix obj = new LUPrefix(n);
     * obj.upload(video);
     * int param_2 = obj.longest();
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2424_LongestUploadedPrefixTest.java`](../../../../../../test/java/leetcode/trees/lc_2424_longest_uploaded_prefix/java/Solution2424_LongestUploadedPrefixTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

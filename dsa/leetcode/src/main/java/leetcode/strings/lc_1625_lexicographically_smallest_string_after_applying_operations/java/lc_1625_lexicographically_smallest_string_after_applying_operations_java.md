<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1625 — Lexicographically Smallest String After Applying Operations

### *Strings · String, Depth-First Search, Breadth-First Search, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1625** | 🟡 Medium | String, Depth-First Search, Breadth-First Search, Enumeration | [`Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach1.java`](./Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach1.java) · [`Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach2.java`](./Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach2.java) · [`Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach3.java`](./Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach3.java) | [Open Problem](https://leetcode.com/problems/lexicographically-smallest-string-after-applying-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` of **even length** consisting of digits from `0` to `9`, and two integers `a` and `b`.

You can apply either of the following two operations any number of times and in any order on `s`:

  * Add `a` to all odd indices of `s` **(0-indexed)**. Digits post `9` are cycled back to `0`. For example, if `s = "3456"` and `a = 5`, `s` becomes `"3951"`.
  * Rotate `s` to the right by `b` positions. For example, if `s = "3456"` and `b = 1`, `s` becomes `"6345"`.



Return _the**lexicographically smallest** string you can obtain by applying the above operations any number of times on_ `s`.

A string `a` is lexicographically smaller than a string `b` (of the same length) if in the first position where `a` and `b` differ, string `a` has a letter that appears earlier in the alphabet than the corresponding letter in `b`. For example, `"0158"` is lexicographically smaller than `"0190"` because the first position they differ is at the third letter, and `'5'` comes before `'9'`.

**Example 1:**
    
    
    **Input:** s = "5525", a = 9, b = 2
    **Output:** "2050"
    **Explanation:** We can apply the following operations:
    Start:  "5525"
    Rotate: "2555"
    Add:    "2454"
    Add:    "2353"
    Rotate: "5323"
    Add:    "5222"
    Add:    "5121"
    Rotate: "2151"
    Add:    "2050"​​​​​
    There is no way to obtain a string that is lexicographically smaller than "2050".
    

**Example 2:**
    
    
    **Input:** s = "74", a = 5, b = 1
    **Output:** "24"
    **Explanation:** We can apply the following operations:
    Start:  "74"
    Rotate: "47"
    ​​​​​​​Add:    "42"
    ​​​​​​​Rotate: "24"​​​​​​​​​​​​
    There is no way to obtain a string that is lexicographically smaller than "24".
    

**Example 3:**
    
    
    **Input:** s = "0011", a = 4, b = 2
    **Output:** "0011"
    **Explanation:** There are no sequence of operations that will give us a lexicographically smaller string than "0011".
    

**Constraints:**

  * `2 <= s.length <= 100`
  * `s.length` is even.
  * `s` consists of digits from `0` to `9` only.
  * `1 <= a <= 9`
  * `1 <= b <= s.length - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach1.java`](./Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Method 1: BFS**

**Q & A:**

Q1: When does the queue becomes empty? I mean, how can we be sure that the BFS dosen't go into infinite loop?
A1: When all possible strings that created after operations have already been in the set `seen`, no string can be put into queue any more; After that, the queue will deplete sooner or later.
Since the input string `s` has limited size and each digit has at most 10 options, there are finite strings created during the whole BFS.

Q2:  Why this solution works?
A2: BFS traverse all possible strings and update the smallest string whenever polling out a string from the Queue. Therefore, the algorithm guarantees to output correct solution.

**End of Q & A**

----

1. Use a `Queue` / `deque` to hold the strings after applying operations;
2. Use a `Set` to avoid duplication;
3. During BFS, for each polled out string, compare it to the currently smallest string and update the smallest  if necessary; apply the 2 operations and put the resulted 2 strings into the `Queue` / `deque` if never seen them before;
4. The smallest string found after BFS is the solution.

In case you you prefer `list` to `deque`, here  is the `list` version:

----

**Method 2: DFS**

The follows are two variants of DFS, use whichever you are comfortable with.

The ideas behind the codes are similar:
1. Use a set to avoid duplications, and
2. Starting from input string, apply the two operations; for each created string, compare it with the previous string to update the smallest string; recurse and repeat the procedure till all possible created strings have been visited.

void/None return type of `dfs()` method

String return type of `dfs()` method:

----

**Analysis:**

1. Without rotation, in worst case we have 10 strings due to "add a" operation;
2. With rotations, for each string in step 1, in worst case we can have `n` new strings, where `n = s.length()`;
3. For each string in step 2, if `b` is odd, in worst case we can create 10 strings due to "add a" operation; (Note: if `b` is even, then no new strings can be created during this step.)

Combine the above 3 steps, the time and space cost `10 * n * 10`; Therefore, the complexities are as follows:-

Time & space: `O(n * base ^ 2)`, where `n = s.length()`, base = 10.

_Explanation source: [original post](https://leetcode.com/problems/lexicographically-smallest-string-after-applying-operations/solutions/899511/)_

```java
import java.util.*;

public class Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach1 {

    public String findLexSmallestString(String s, int a, int b) {
        int n = s.length();
        boolean[] vis = new boolean[n];
        String res = s;
        // double the length of s for convenience in extracting the rotated string t
        s = s + s;
        for (int i = 0; !vis[i]; i = (i + b) % n) {
            vis[i] = true;
            for (int j = 0; j < 10; j++) {
                int kLimit = b % 2 == 0 ? 0 : 9;
                for (int k = 0; k <= kLimit; k++) {
                    // before each accumulation, re-truncate t
                    char[] t = s.substring(i, i + n).toCharArray();
                    for (int p = 1; p < n; p += 2) {
                        t[p] = (char) ('0' + ((t[p] - '0' + j * a) % 10));
                    }
                    for (int p = 0; p < n; p += 2) {
                        t[p] = (char) ('0' + ((t[p] - '0' + k * a) % 10));
                    }
                    String tStr = new String(t);
                    if (tStr.compareTo(res) < 0) {
                        res = tStr;
                    }
                }
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach2.java`](./Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach2.java)

```java
import java.util.*;

public class Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach2 {

    public String findLexSmallestString(String s, int a, int b) {
        int n = s.length();
        String res = s;
        s = s + s;
        int g = gcd(b, n);
        for (int i = 0; i < n; i += g) {
            for (int j = 0; j < 10; j++) {
                int kLimit = b % 2 == 0 ? 0 : 9;
                for (int k = 0; k <= kLimit; k++) {
                    char[] t = s.substring(i, i + n).toCharArray();
                    for (int p = 1; p < n; p += 2) {
                        t[p] = (char) ('0' + ((t[p] - '0' + j * a) % 10));
                    }
                    for (int p = 0; p < n; p += 2) {
                        t[p] = (char) ('0' + ((t[p] - '0' + k * a) % 10));
                    }
                    String tStr = new String(t);
                    if (tStr.compareTo(res) < 0) {
                        res = tStr;
                    }
                }
            }
        }
        return res;
    }

    public int gcd(int num1, int num2) {
        while (num2 != 0) {
            int temp = num1;
            num1 = num2;
            num2 = temp % num2;
        }
        return num1;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach3.java`](./Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach3.java)

```java
import java.util.*;

public class Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach3 {

    public String findLexSmallestString(String s, int a, int b) {
        int n = s.length();
        String res = s;
        s = s + s;
        int g = gcd(b, n);

        for (int i = 0; i < n; i += g) {
            char[] t = s.substring(i, i + n).toCharArray();
            add(t, n, a, 1);
            if (b % 2 != 0) {
                add(t, n, a, 0);
            }
            String tStr = new String(t);
            if (tStr.compareTo(res) < 0) {
                res = tStr;
            }
        }
        return res;
    }

    public void add(char[] t, int n, int a, int start) {
        int minVal = 10;
        int times = 0;
        for (int i = 0; i < 10; i++) {
            int added = ((t[start] - '0') + i * a) % 10;
            if (added < minVal) {
                minVal = added;
                times = i;
            }
        }
        for (int i = start; i < n; i += 2) {
            t[i] = (char) ('0' + (((t[i] - '0') + times * a) % 10));
        }
    }

    public int gcd(int num1, int num2) {
        while (num2 != 0) {
            int temp = num1;
            num1 = num2;
            num2 = temp % num2;
        }
        return num1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1625_lexicographically_smallest_string_after_applying_operations/java/Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach1Test.java)
- [`Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1625_lexicographically_smallest_string_after_applying_operations/java/Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach2Test.java)
- [`Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1625_lexicographically_smallest_string_after_applying_operations/java/Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

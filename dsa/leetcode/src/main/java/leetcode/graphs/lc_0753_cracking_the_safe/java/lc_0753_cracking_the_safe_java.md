<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #753 — Cracking the Safe

### *Graphs & Shortest Path · String, Depth-First Search, Graph Theory, Eulerian Circuit, Eulerian Path, Eulerian Graph*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#753** | 🔴 Hard | String, Depth-First Search, Graph Theory, Eulerian Circuit, Eulerian Path, Eulerian Graph | [`Solution0753_CrackingTheSafe.java`](./Solution0753_CrackingTheSafe.java) | [Open Problem](https://leetcode.com/problems/cracking-the-safe/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a safe protected by a password. The password is a sequence of `n` digits where each digit can be in the range `[0, k - 1]`.

The safe has a peculiar way of checking the password. When you enter in a sequence, it checks the **most recent**`n`**digits** that were entered each time you type a digit.

  * For example, the correct password is `"345"` and you enter in `"012345"`: 
    * After typing `0`, the most recent `3` digits is `"0"`, which is incorrect.
    * After typing `1`, the most recent `3` digits is `"01"`, which is incorrect.
    * After typing `2`, the most recent `3` digits is `"012"`, which is incorrect.
    * After typing `3`, the most recent `3` digits is `"123"`, which is incorrect.
    * After typing `4`, the most recent `3` digits is `"234"`, which is incorrect.
    * After typing `5`, the most recent `3` digits is `"345"`, which is correct and the safe unlocks.



Return _any string of**minimum length** that will unlock the safe **at some point** of entering it_.

**Example 1:**
    
    
    **Input:** n = 1, k = 2
    **Output:** "10"
    **Explanation:** The password is a single digit, so enter each digit. "01" would also unlock the safe.
    

**Example 2:**
    
    
    **Input:** n = 2, k = 2
    **Output:** "01100"
    **Explanation:** For each possible password:
    - "00" is typed in starting from the 4^th digit.
    - "01" is typed in starting from the 1^st digit.
    - "10" is typed in starting from the 3^rd digit.
    - "11" is typed in starting from the 2^nd digit.
    Thus "01100" will unlock the safe. "10011", and "11001" would also unlock the safe.
    

**Constraints:**

  * `1 <= n <= 4`
  * `1 <= k <= 10`
  * `1 <= k^n <= 4096`

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 100% | Efficient | Easy Explanation — [`Solution0753_CrackingTheSafe.java`](./Solution0753_CrackingTheSafe.java)

#### 📝 Explanation

**Intuition**

To generate a minimal string that contains every possible length-`n` code over an alphabet of size `k`, we can build a **de Bruijn sequence** B(k, n).  Think of each length-(n–1) string as a node in a directed graph; each node has `k` outgoing edges labeled by the next digit.  An Eulerian circuit through this graph visits every edge (i.e. every n-length code) exactly once.

**Approach**

1. **Graph setup**
   - Number of nodes = $$(k^{\,n-1})$$.  Index each node by interpreting the $$(n–1)$$ digits in base-k as an integer `u`.
   - From node `u`, for digit `d=0…k-1`, the edge leads to
     $$[
       \text{next} \;=\; (u \times k + d) \bmod k^{\,n-1}.
     ]$$
2. **Hierholzer’s algorithm via DFS**
   - Maintain an array `seen[u]` = how many outgoing digits from `u` have been used so far.
   - Recursively do:

   - Start at node `0` (i.e. “000…0”), build the post-order of digits, then reverse.
3. **Finalize**
   - After the DFS, append the initial `n–1` zeros to close the cycle.
   - Reverse the whole string to obtain the correct order.

**Complexity**

- **Time complexity:**
  We traverse each of the \(k^n\) edges exactly once in the DFS, doing O(1) work per edge → $$O(k^n).$$
- **Space complexity:**
  We store an array of size \(k^{\,n-1}\) for `seen[]`, plus store the output of length \(k^n + n - 1\) and recursion stack up to depth \(k^n\) in the worst case → $$O(k^n).$$

_Explanation source: [original post](https://leetcode.com/problems/cracking-the-safe/solutions/6724904/)_

```java
import java.util.*;

public class Solution0753_CrackingTheSafe {
    public String crackSafe(int n, int k) {
        int t = (int) Math.pow(k, n-1);
        int[] seen = new int[t];

        StringBuilder s = new StringBuilder();
    
        Runnable dfs = new Runnable() {
            
        void bldSeq(int u) {
            while (seen[u] < k) {
                int d = seen[u]++;
                bldSeq((u * k + d) % t);
                s.append((char)('0' + d));
            }
        }
        public void run() { bldSeq(0); }
        };
        dfs.run();
    
        for (int i = 0; i < n-1; i++) s.append('0');
        return s.reverse().toString();
    }

}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0753_CrackingTheSafeTest.java`](../../../../../../test/java/leetcode/graphs/lc_0753_cracking_the_safe/java/Solution0753_CrackingTheSafeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

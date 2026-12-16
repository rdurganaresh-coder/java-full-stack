<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3031 — Minimum Time to Revert Word to Initial State II

### *Strings · String, Rolling Hash, String Matching, Hash Function*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3031** | 🔴 Hard | String, Rolling Hash, String Matching, Hash Function | [`Solution3031_MinimumTimeToRevertWordToInitialStateIi.java`](./Solution3031_MinimumTimeToRevertWordToInitialStateIi.java) | [Open Problem](https://leetcode.com/problems/minimum-time-to-revert-word-to-initial-state-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `word` and an integer `k`.

At every second, you must perform the following operations:

  * Remove the first `k` characters of `word`.
  * Add any `k` characters to the end of `word`.



**Note** that you do not necessarily need to add the same characters that you removed. However, you must perform **both** operations at every second.

Return _the**minimum** time greater than zero required for_ `word` _to revert to its**initial** state_.

**Example 1:**
    
    
    **Input:** word = "abacaba", k = 3
    **Output:** 2
    **Explanation:** At the 1st second, we remove characters "aba" from the prefix of word, and add characters "bac" to the end of word. Thus, word becomes equal to "cababac".
    At the 2nd second, we remove characters "cab" from the prefix of word, and add "aba" to the end of word. Thus, word becomes equal to "abacaba" and reverts to its initial state.
    It can be shown that 2 seconds is the minimum time greater than zero required for word to revert to its initial state.
    

**Example 2:**
    
    
    **Input:** word = "abacaba", k = 4
    **Output:** 1
    **Explanation:** At the 1st second, we remove characters "abac" from the prefix of word, and add characters "caba" to the end of word. Thus, word becomes equal to "abacaba" and reverts to its initial state.
    It can be shown that 1 second is the minimum time greater than zero required for word to revert to its initial state.
    

**Example 3:**
    
    
    **Input:** word = "abcbabcd", k = 2
    **Output:** 4
    **Explanation:** At every second, we will remove the first 2 characters of word, and add the same characters to the end of word.
    After 4 seconds, word becomes equal to "abcbabcd" and reverts to its initial state.
    It can be shown that 4 seconds is the minimum time greater than zero required for word to revert to its initial state.
    

**Constraints:**

  * `1 <= word.length <= 10^6`
  * `1 <= k <= word.length`
  * `word` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: 100% beat lps kmp java code  — [`Solution3031_MinimumTimeToRevertWordToInitialStateIi.java`](./Solution3031_MinimumTimeToRevertWordToInitialStateIi.java)

#### 📝 Explanation

**Intuition**

**What does one operation do?**
Each operation deletes the first `k` characters. After `t` operations you will have deleted `t * k` characters from the front. The string that remains is the **suffix**:

For the string to be “back to its initial state” (for the remaining length), the current string must look exactly like the **prefix** of the original word of the same length:

So the condition we need is:

This means **L is a border** of the string — a length for which the prefix of length `L` equals the suffix of length `L`.

Now notice:

So a valid `t` exists **iff** `(n - L)` is divisible by `k`.

**Key reduction:**

> We just need to find a (non-empty) **border length `L`** of `word` such that `(n - L)` is divisible by `k`.
> Among all such borders, the **largest L** gives the **smallest t** (because `t = (n - L)/k` decreases as `L` increases).

That’s the whole game:

1. Enumerate border lengths `L`.
2. Pick the **largest** `L` with `(n - L) % k == 0`.
3. Answer is `t = (n - L) / k`.
4. If no border works, we must keep deleting until nothing remains — i.e., `ceil(n/k)` operations.

**Why KMP/LPS?**
KMP’s **LPS array** gives you exactly these border lengths efficiently.

* `lps[i]` = length of the longest proper prefix of `word[0..i]` that is also a suffix of it.
* For the full string (`i = n-1`), `lps[n-1]` is the **longest border**.
* All **shorter borders** can be found by repeatedly jumping: `L = lps[L - 1]` (this walks the “border chain”).

So we:

* Start from `L = lps[n-1]` (longest border).
* While `(n - L) % k != 0`, set `L = lps[L - 1]` to try the next shorter border.
* If some `L` works → return `(n - L)/k`.
* Otherwise → return `ceil(n/k)`.

This is optimal because we try borders from longest to shortest, and `t` is monotonic in `L`.

---

**Approach**

1. Build the **LPS array** for `word` (standard KMP preprocessing).
2. Let `suffix = lps[n-1]` (longest border length).
3. While `suffix > 0` and `(n - suffix) % k != 0`, shrink to the next border: `suffix = lps[suffix - 1]`.
4. If `(n - suffix) % k == 0`, return `(n - suffix) / k`.
5. Else, return `ceil(n/k)` → implemented as `(n + k - 1) / k`.

---

**Complexity**

* **Time:** `O(n)` (build LPS in `O(n)`; the border chain is traversed in total `O(n)`).
* **Space:** `O(n)` for the `lps` array.

---

**Tiny sanity checks (to build confidence)**

* `word="abcabc", k=3` → `lps[n-1]=3`, `(6-3)%3==0` → answer `1`.
* `word="aaaaaa", k=2` → try `L=5` (fails), `L=4` works → `(6-4)/2=1`.
* `word="abcdef", k=2` → no border works → `ceil(6/2)=3`.

This should make the “why it works” crystal clear.

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-revert-word-to-initial-state-ii/solutions/7092260/)_

```java
import java.util.*;

public class Solution3031_MinimumTimeToRevertWordToInitialStateIi {
    public int minimumTimeToInitialState(String word, int k) {
        int n = word.length();
        int[] lps = computeLPS(word.toCharArray());
        int suffix = lps[n - 1]; // longest border length

        // Try borders from longest to shorter until divisible condition holds
        while (suffix > 0 && (n - suffix) % k != 0) {
            suffix = lps[suffix - 1];
        }

        // If a valid border works, minimal t = (n - suffix)/k
        if ((n - suffix) % k == 0) {
            return (n - suffix) / k;
        }

        // Otherwise, delete the whole string in chunks of k
        return (n + k - 1) / k; // ceil(n/k)
    }

    // Standard KMP LPS computation
    private int[] computeLPS(char[] s) {
        int n = s.length;
        int[] lps = new int[n];
        int len = 0; // current length of matched prefix-suffix
        int i = 1;

        while (i < n) {
            if (s[i] == s[len]) {
                lps[i] = ++len;
                i++;
            } else if (len != 0) {
                len = lps[len - 1];
            } else {
                lps[i] = 0;
                i++;
            }
        }
        return lps;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3031_MinimumTimeToRevertWordToInitialStateIiTest.java`](../../../../../../test/java/leetcode/strings/lc_3031_minimum_time_to_revert_word_to_initial_state_ii/java/Solution3031_MinimumTimeToRevertWordToInitialStateIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

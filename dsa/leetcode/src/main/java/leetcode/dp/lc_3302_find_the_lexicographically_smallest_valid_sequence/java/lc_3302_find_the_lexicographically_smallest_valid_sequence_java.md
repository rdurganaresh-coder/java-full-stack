<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3302 — Find the Lexicographically Smallest Valid Sequence

### *Dynamic Programming · Two Pointers, String, Dynamic Programming, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3302** | 🟡 Medium | Two Pointers, String, Dynamic Programming, Greedy | [`Solution3302_FindTheLexicographicallySmallestValidSequence_Approach1.java`](./Solution3302_FindTheLexicographicallySmallestValidSequence_Approach1.java) · [`Solution3302_FindTheLexicographicallySmallestValidSequence_Approach2.java`](./Solution3302_FindTheLexicographicallySmallestValidSequence_Approach2.java) · [`Solution3302_FindTheLexicographicallySmallestValidSequence_Approach3.java`](./Solution3302_FindTheLexicographicallySmallestValidSequence_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-lexicographically-smallest-valid-sequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `word1` and `word2`.

A string `x` is called **almost equal** to `y` if you can change **at most** one character in `x` to make it _identical_ to `y`.

A sequence of indices `seq` is called **valid** if:

  * The indices are sorted in **ascending** order.
  * _Concatenating_ the characters at these indices in `word1` in **the same** order results in a string that is **almost equal** to `word2`.



Return an array of size `word2.length` representing the lexicographically smallest **valid** sequence of indices. If no such sequence of indices exists, return an **empty** array.

**Note** that the answer must represent the _lexicographically smallest array_ , **not** the corresponding string formed by those indices.

**Example 1:**

**Input:** word1 = "vbcca", word2 = "abc"

**Output:** [0,1,2]

**Explanation:**

The lexicographically smallest valid sequence of indices is `[0, 1, 2]`:

  * Change `word1[0]` to `'a'`.
  * `word1[1]` is already `'b'`.
  * `word1[2]` is already `'c'`.



**Example 2:**

**Input:** word1 = "bacdc", word2 = "abc"

**Output:** [1,2,4]

**Explanation:**

The lexicographically smallest valid sequence of indices is `[1, 2, 4]`:

  * `word1[1]` is already `'a'`.
  * Change `word1[2]` to `'b'`.
  * `word1[4]` is already `'c'`.



**Example 3:**

**Input:** word1 = "aaaaaa", word2 = "aaabc"

**Output:** []

**Explanation:**

There is no valid sequence of indices.

**Example 4:**

**Input:** word1 = "abc", word2 = "ab"

**Output:** [0,1]

**Constraints:**

  * `1 <= word2.length < word1.length <= 3 * 10^5`
  * `word1` and `word2` consist only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3302_FindTheLexicographicallySmallestValidSequence_Approach1.java`](./Solution3302_FindTheLexicographicallySmallestValidSequence_Approach1.java)

```java
import java.util.*;

public class Solution3302_FindTheLexicographicallySmallestValidSequence_Approach1 {

    public int[] validSequence(String word1, String word2) {
        int n = word1.length(),
            m = word2.length();
        int[] last = new int[m];
        Arrays.fill(last, -1);
        int j = m - 1;
        for (int i = n - 1; i >= 0; --i) {
            if (j >= 0 && word1.charAt(i) == word2.charAt(j)) {
                last[j] = i;
                j -= 1;
            }
        }
        int[] res = new int[m];
        int skip = 0;
        j = 0;
        for (int i = 0; i < n; ++i) {
            if (j == m) break;
            if (
                word1.charAt(i) == word2.charAt(j) ||
                (skip == 0 && (j == m - 1 || i < last[j + 1]))
            ) {
                skip += word1.charAt(i) != word2.charAt(j) ? 1 : 0;
                res[j] = i;
                j += 1;
            }
        }
        return j == m ? res : new int[0];
    }
}
```

### 💡 Approach 2: 35ms | Beats 90.43% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3302_FindTheLexicographicallySmallestValidSequence_Approach2.java`](./Solution3302_FindTheLexicographicallySmallestValidSequence_Approach2.java)

#### 📝 Explanation

---

**Approach**

I use two passes.

In the first pass, I move from right to left.

I keep a pointer `j` at the last character of `word2`.

Whenever `word1[i] == word2[j]`, I store `i` in `last[j]` and move `j` left.

This builds a valid rightmost matching arrangement of `word2`.

The important meaning of `last[j]` is:

`last[j]` is the position used for `word2[j]` when I greedily match the suffix `word2[j ...]` from the right.

Then I make a second pass from left to right.

I keep `j` as the next character of `word2` that I need to match.

If `word1[i] == word2[j]`, I take index `i`.

If they are different, I can use the mismatch only if:

* I have not used the mismatch yet.
* Either this is the last character of `word2`, or `i < last[j + 1]`.

The second condition is important.

If `i < last[j + 1]`, then after using `i` as the mismatching character, I still have a position at `last[j + 1]` available for the next character of `word2`, and the rest of the suffix can continue to be matched.

I never need to reconsider an earlier choice. Once I take an index, taking a later index at the same position would only make the answer lexicographically larger.

---

_Explanation source: [original post](https://leetcode.com/problems/find-the-lexicographically-smallest-valid-sequence/solutions/8448169/)_

```java
import java.util.*;

public class Solution3302_FindTheLexicographicallySmallestValidSequence_Approach2 {
    public int[] validSequence(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();

        int[] last = new int[m];

        java.util.Arrays.fill(last, -1);

        int i = n - 1;
        int j = m - 1;

        while (i >= 0 && j >= 0) {
            if (word1.charAt(i) == word2.charAt(j)) {
                last[j] = i;
                --j;
            }

            --i;
        }

        int[] ans = new int[m];
        int size = 0;

        boolean canSkip = true;
        j = 0;

        for (i = 0; i < n && j < m; ++i) {
            if (word1.charAt(i) == word2.charAt(j)) {
                ans[size++] = i;
                ++j;
            }
            else if (canSkip &&
                     (j == m - 1 || i < last[j + 1])) {
                canSkip = false;
                ans[size++] = i;
                ++j;
            }
        }

        if (j == m) {
            return ans;
        }

        return new int[0];
    }
}
```

### 💡 Approach 3: Solution that Beats 100% — [`Solution3302_FindTheLexicographicallySmallestValidSequence_Approach3.java`](./Solution3302_FindTheLexicographicallySmallestValidSequence_Approach3.java)

#### 📝 Explanation

**Intuition**

We need to find indices in `word1` that form `word2` as a subsequence, where **at most one character can be different**.

The key idea is to determine how many characters of `word2` can still be matched using the **suffix** of `word1`.

We build a `suffix` array where `suffix[i]` represents the maximum number of characters that can be matched between `word2` and `word1[i...]` while preserving their order.

Then, while scanning from left to right:

* If `word1[i] == word2[j]`, we use the current character normally.
* Otherwise, we can use this position as the **one allowed mismatch**.
* Before using it as a mismatch, we check `suffix[i + 1]` to make sure all remaining characters of `word2` can still be matched.
* If the remaining part is feasible, we choose this index as the mismatching position.

This greedy approach ensures that we select the earliest possible indices.

**Approach**

1. Convert both strings into character arrays.

2. Build the `suffix` array from right to left.

   * `suffix[i]` stores how many characters of `word2` can be matched from `word1[i...]`.
   * Whenever `s[i] == t[j]`, we increase the matched count and move `j` backward.

3. Scan `word1` from left to right.

   * If the current characters match, store the index in `ans`.
   * If they don't match, try using this position as the **single allowed changed character**.
   * We can use it only if:

     This means enough matching characters remain after the current position.

4. Once the mismatch is selected, continue normally and match the remaining characters.

5. If all `m` characters are successfully selected, return `ans`.
   Otherwise, return an empty array.

**Complexity**

* **Time complexity:** $$O(n + m)$$

  We construct the suffix array in `O(n)` and scan `word1` at most twice, giving overall linear complexity.

* **Space complexity:** $$O(n + m)$$

  The `suffix` array requires `O(n)` space and the answer array requires `O(m)` space.

_Explanation source: [original post](https://leetcode.com/problems/find-the-lexicographically-smallest-valid-sequence/solutions/8448097/)_

```java
import java.util.*;

public class Solution3302_FindTheLexicographicallySmallestValidSequence_Approach3 {
    public int[] validSequence(String word1, String word2) {

        char[] s = word1.toCharArray();
        char[] t = word2.toCharArray();

        int n = s.length;
        int m = t.length;

        int[] suffix = new int[n + 1];

        int j = m - 1;

        int matched = 0;

        for (int i = n - 1; i >= 0; i--) {

            if (j >= 0 && s[i] == t[j]) {
                matched++;
                j--;
            }

            suffix[i] = matched;
        }

        int[] ans = new int[m];

        int i = 0;
        j = 0;

        while (i < n && j < m) {

            if (s[i] == t[j]) {

                ans[j] = i;
                j++;

            } else {

                if (suffix[i + 1] >= m - j - 1) {

                    ans[j] = i;
                    j++;
                    i++;
                    break;
                }
            }

            i++;
        }

        if (j < m && i == n)
            return new int[0];

        while (i < n && j < m) {

            if (s[i] == t[j]) {
                ans[j] = i;
                j++;
            }

            i++;
        }

        if (j != m)
            return new int[0];

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3302_FindTheLexicographicallySmallestValidSequence_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3302_find_the_lexicographically_smallest_valid_sequence/java/Solution3302_FindTheLexicographicallySmallestValidSequence_Approach1Test.java)
- [`Solution3302_FindTheLexicographicallySmallestValidSequence_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3302_find_the_lexicographically_smallest_valid_sequence/java/Solution3302_FindTheLexicographicallySmallestValidSequence_Approach2Test.java)
- [`Solution3302_FindTheLexicographicallySmallestValidSequence_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3302_find_the_lexicographically_smallest_valid_sequence/java/Solution3302_FindTheLexicographicallySmallestValidSequence_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

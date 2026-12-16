<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2565 — Subsequence With the Minimum Score

### *Binary Search · Two Pointers, String, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2565** | 🔴 Hard | Two Pointers, String, Binary Search | [`Solution2565_SubsequenceWithTheMinimumScore_Approach1.java`](./Solution2565_SubsequenceWithTheMinimumScore_Approach1.java) · [`Solution2565_SubsequenceWithTheMinimumScore_Approach2.java`](./Solution2565_SubsequenceWithTheMinimumScore_Approach2.java) | [Open Problem](https://leetcode.com/problems/subsequence-with-the-minimum-score/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `s` and `t`.

You are allowed to remove any number of characters from the string `t`.

The score of the string is `0` if no characters are removed from the string `t`, otherwise:

  * Let `left` be the minimum index among all removed characters.
  * Let `right` be the maximum index among all removed characters.



Then the score of the string is `right - left + 1`.

Return _the minimum possible score to make_`t` _a subsequence of_`s` _._

A **subsequence** of a string is a new string that is formed from the original string by deleting some (can be none) of the characters without disturbing the relative positions of the remaining characters. (i.e., `"ace"` is a subsequence of `"_a_ b _c_ d _e_ "` while `"aec"` is not).

**Example 1:**
    
    
    **Input:** s = "abacaba", t = "bzaa"
    **Output:** 1
    **Explanation:** In this example, we remove the character "z" at index 1 (0-indexed).
    The string t becomes "baa" which is a subsequence of the string "abacaba" and the score is 1 - 1 + 1 = 1.
    It can be proven that 1 is the minimum score that we can achieve.
    

**Example 2:**
    
    
    **Input:** s = "cde", t = "xyz"
    **Output:** 3
    **Explanation:** In this example, we remove characters "x", "y" and "z" at indices 0, 1, and 2 (0-indexed).
    The string t becomes "" which is a subsequence of the string "cde" and the score is 2 - 0 + 1 = 3.
    It can be proven that 3 is the minimum score that we can achieve.
    

**Constraints:**

  * `1 <= s.length, t.length <= 10^5`
  * `s` and `t` consist of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Turning Hard Into Easy - The Art of Silent Optimization. — [`Solution2565_SubsequenceWithTheMinimumScore_Approach1.java`](./Solution2565_SubsequenceWithTheMinimumScore_Approach1.java)

#### 📝 Explanation

**Intuition**

Suppose we remove the segment `t[left...right]`, leaving the rest of `'t'` as a subsequence of `'s'`. Does that imply the substrings `t[0...left)` and `t(right...n-1]` individually form subsequences of s?

> m = s.size()
> n = t.size()

That means, if we can locate the **left substring** and then the **right substring** relative to it, both of which being subsequence of string `'s'`, we can directly determine the minimum length of the segment to be removed from string `'t'`.

> Why am I saying `right substring` should be *relative* to `left substring`?

Let’s take an example:
s = `"abecdebe"`, and t = `"eaebceae"`.

The left substring `"e"` and the right substring `"ae"` from `'t'` are both subsequences of `'s'`. However, they overlap, the left substring appears in the range [2..2], while the right one appears in [0..7] in `'s'`, and these ranges intersect.

That’s why we need to consider the right substring relative to the position of the left substring.

---

**Approach (Binary Search)**

* Initialize variables `sIdx` & `tIdx` to 0, and `ans` to n. The variable `ans` stores the final result.
* Enter into a while loop until `sIdx < m` and `tIdx < n`.
	* If `s[sIdx] == t[tIdx]`, it means `t[0...tIdx]` is subsequence of `'s'`.
	  * In that case, the left index of the segment to remove is `tIdx + 1`.
	  * Next, find the *relative* right index of segment to remove for substrings `s[sIdx + 1...m)` and `t[tIdx + 1...n)`. To do that we can perform a binary search over string `'t'`, considering the new boundaries of both strings.
	  * Update your answer with the minimum length found so far.
	  * Increment `'tIdx'`
	* Increment `'sIdx'`
* Return ans.

> How to perform the binary search :)

* Initialize variables `start` with `tIdx + 1`, `end` with `n - 1`.
* Enter into a while loop until `start <= end`
	* Find the mid index.
	* Check whether the substring `t[mid...n)` exists as a subsequence within `s[sIdx + 1...m)`.
	* If it's, do `end = mid - 1`, to look for a better result.
	* else, do `start = mid + 1`.

**Opt!mi$ati0n**

If you’ve made it this far, great job! With a small tweak, we can make the whole approach more efficient.
The main bottleneck lies in our binary search, we’re checking the substring of string `'t'` as a subsequence of string `'s'` every single time. To make it efficient, we will perform some precomputation.

Iterate backward through the original string `'t'` to find the maximum index (say, `'maxIdx'`) in `'s'` such that `t[idx...n)` is a subsequence of `s[maxIdx...m)`.
Now, instead of checking each time whether `t[mid...n)` exists as a subsequence within `s[sIdx + 1...m)`, we can simply check if `precompute[mid] > sIdx`. Easy peasy!

That’s all, my friend. Happy coding! 🚀

---

**Complexity**

- Time complexity:
$O(m * log(n))$

- Space complexity:
$O(n)$

---

_Explanation source: [original post](https://leetcode.com/problems/subsequence-with-the-minimum-score/solutions/7317689/)_

```java
import java.util.*;

public class Solution2565_SubsequenceWithTheMinimumScore_Approach1 {
    private ArrayList<Integer> preCompute = new ArrayList<>();
    private int findRight(String s, String t, int sStart, int sEnd, int tStart, int tEnd) {
        int start = tStart, end = tEnd;
        int mid, ansIdx = tEnd + 1;

        while (start <= end) {
            mid = start + (end - start) / 2;
            if (preCompute.get(mid) >= sStart) {
                ansIdx = mid;
                end = mid - 1;
            } else
                start = mid + 1;
        }

        return ansIdx;
    }

    public int minimumScore(String s, String t) {
        int m = s.length(), n = t.length(), ans = n;

        // Performing precomputation
        for (int i = 0; i < n; ++i)
            preCompute.add(-1);
        int sIdx = m - 1, tIdx = n - 1;
        while (sIdx >= 0 && tIdx >= 0) {
            if (s.charAt(sIdx) == t.charAt(tIdx)) 
                preCompute.set(tIdx--, sIdx);
            sIdx--;
        }

        // Ignore any left substring
        ans = findRight(s, t, 0, m - 1, 0, n - 1);

        sIdx = 0;
        tIdx = 0;
        while (sIdx < m && tIdx < n) {
            if (s.charAt(sIdx) == t.charAt(tIdx)) {
                tIdx++;

                int left = tIdx;
                int right = findRight(s, t, sIdx + 1, m - 1, tIdx, n - 1);
                right -= 1;
                
                ans = Math.min(ans, right - left + 1);
            }

            sIdx++;
        }

        return ans;
    }
}
```

### 💡 Approach 2: easy solution | beats almost everyone |O(n)  — [`Solution2565_SubsequenceWithTheMinimumScore_Approach2.java`](./Solution2565_SubsequenceWithTheMinimumScore_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

Based on the problem description, we need to find the longest prefix + suffix of t that is a subsequence of s.

We first match t starting from the right.

For each matched character in t, we remember the corresponding point in s in the dp array. This is our suffix.

Then we go left-to-right building our prefix. For each prefix, we determine the longest suffix using dp

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/subsequence-with-the-minimum-score/solutions/7125998/)_

```java
import java.util.*;

public class Solution2565_SubsequenceWithTheMinimumScore_Approach2 {
    public int minimumScore(String s, String t) {
        int ss = s.length(), st = t.length(), k = st - 1;
    int[] dp = new int[st];
    Arrays.fill(dp, -1);
    for (int i = ss - 1; i >= 0 && k >= 0; --i)
        if (s.charAt(i) == t.charAt(k))
            dp[k--] = i;
    int res = k + 1;
    for (int i = 0, j = 0; i < ss && j < st && res > 0; ++i)
        if (s.charAt(i) == t.charAt(j)) {
            for (; k < st && dp[k] <= i; ++k);
            res = Math.min(res, k - (++j));
        }
    return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2565_SubsequenceWithTheMinimumScore_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2565_subsequence_with_the_minimum_score/java/Solution2565_SubsequenceWithTheMinimumScore_Approach1Test.java)
- [`Solution2565_SubsequenceWithTheMinimumScore_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2565_subsequence_with_the_minimum_score/java/Solution2565_SubsequenceWithTheMinimumScore_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

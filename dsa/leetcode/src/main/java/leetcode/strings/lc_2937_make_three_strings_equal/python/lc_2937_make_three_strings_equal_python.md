[← Back to Strings](../../README.md)

# 🧩 #2937 — Make Three Strings Equal (Python)

## 📖 Problem Statement

You are given three strings: `s1`, `s2`, and `s3`. In one operation you can choose one of these strings and delete its **rightmost** character. Note that you **cannot** completely empty a string.

Return the _minimum number of operations_ required to make the strings equal _._ If it is impossible to make them equal, return `-1`.

**Example 1:**

**Input:** s1 = "abc", s2 = "abb", s3 = "ab"

**Output:** 2

**Explanation:** Deleting the rightmost character from both `s1` and `s2` will result in three equal strings.

**Example 2:**

**Input:** s1 = "dac", s2 = "bac", s3 = "cac"

**Output:** -1

**Explanation:** Since the first letters of `s1` and `s2` differ, they cannot be made equal.

**Constraints:**

  * `1 <= s1.length, s2.length, s3.length <= 100`
  * `s1`, `s2` and `s3` consist only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2937_MakeThreeStringsEqual_test.py`](../../../../../../test/python/strings/lc_2937_make_three_strings_equal/Solution2937_MakeThreeStringsEqual_test.py)

### 🐍 Python 1: 2937. Make Three Strings Equal, Time complexity: O(N), Space complexity: O(1) — [`Solution2937_MakeThreeStringsEqual.py`](./Solution2937_MakeThreeStringsEqual.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/make-three-strings-equal/solutions/6177984/)_

```python
class Solution2937_MakeThreeStringsEqual:
    def findMinimumOperations(self, s1: str, s2: str, s3: str) -> int:
        len_s1 = len(s1)
        len_s2 = len(s2)
        len_s3 = len(s3)

        i = 0
        len_startswith_substr = 0
        while (i < min(len_s1, len_s2, len_s3)):
            if (s1[i] == s2[i] == s3[i]):
                len_startswith_substr += 1
            else:
                break

            i += 1

        if (len_startswith_substr > 0):
            return len_s1 + len_s2 + len_s3 - 3 * len_startswith_substr
        else:
            return -1
```

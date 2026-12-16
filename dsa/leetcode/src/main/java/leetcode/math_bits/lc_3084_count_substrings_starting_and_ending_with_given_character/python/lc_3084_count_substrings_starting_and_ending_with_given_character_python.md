[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3084 — Count Substrings Starting and Ending with Given Character (Python)

## 📖 Problem Statement

You are given a string `s` and a character `c`. Return _the total number of substrings of _`s` _that start and end with_`c` _._

**Example 1:**

**Input:** s = "abada", c = "a"

**Output:** 6

**Explanation:** Substrings starting and ending with `"a"` are: `"**_a_** bada"`, `"_**aba**_ da"`, `"_**abada**_ "`, `"ab _**a**_ da"`, `"ab _**ada**_ "`, `"abad _**a**_ "`.

**Example 2:**

**Input:** s = "zzz", c = "z"

**Output:** 6

**Explanation:** There are a total of `6` substrings in `s` and all start and end with `"z"`.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` and `c` consist only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3084_CountSubstringsStartingAndEndingWithGivenCharacter_test.py`](../../../../../../test/python/math_bits/lc_3084_count_substrings_starting_and_ending_with_given_character/Solution3084_CountSubstringsStartingAndEndingWithGivenCharacter_test.py)

### 🐍 Python 1: A quick Mathematical Approach || 0ms!! — [`Solution3084_CountSubstringsStartingAndEndingWithGivenCharacter.py`](./Solution3084_CountSubstringsStartingAndEndingWithGivenCharacter.py)

#### 📝 Explanation

**Intuition**

The problem requires counting the number of substrings in a given string `s` that contain a specific character `c`. First, we observe that each occurrence of `c` in `s` contributes to multiple substrings. If we count all occurrences of `c`, we can determine how many valid substrings can be formed.

**Approach**

1. **Count occurrences of `c`**:
   - Iterate through the string `s` and count how many times `c` appears. Let this count be `n`.

2. **Calculate the number of valid substrings**:
   - Each occurrence of `c` contributes to forming a substring by itself.
   - Additionally, every pair of occurrences can form substrings, meaning we count all possible selections of one or more `c`s in different positions.
   - The total number of substrings that contain at least one `c` can be computed using the combination formula:

   - This follows from the fact that there are `n` ways to pick a single `c`, and the number of ways to pick any pair `(i, j)` where `i < j` is given by the combination formula `C(n,2) = (n * (n-1)) / 2`.

**Complexity**

- **Time complexity**:
  - `O(n)`, where `n` is the length of the string `s`, because we iterate over the string once to count occurrences of `c`.

- **Space complexity**:
  - `O(1)`, as we use only a single integer variable to store the count.

_Explanation source: [original post](https://leetcode.com/problems/count-substrings-starting-and-ending-with-given-character/solutions/6437040/)_

```python
class Solution3084_CountSubstringsStartingAndEndingWithGivenCharacter:
    def countSubstrings(self, s: str, c: str) -> int:
        n = 0
        for i in s:
            if i == c:
                n += 1
        return n + (n - 1) * n // 2
```

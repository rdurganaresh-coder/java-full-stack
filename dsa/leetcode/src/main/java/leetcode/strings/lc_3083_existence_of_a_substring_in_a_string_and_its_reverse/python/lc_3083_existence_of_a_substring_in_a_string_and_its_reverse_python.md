[← Back to Strings](../../README.md)

# 🧩 #3083 — Existence of a Substring in a String and Its Reverse (Python)

## 📖 Problem Statement

Given a**** string `s`, find any substring of length `2` which is also present in the reverse of `s`.

Return `true` _if such a substring exists, and_`false` _otherwise._

**Example 1:**

**Input:** s = "leetcode"

**Output:** true

**Explanation:** Substring `"ee"` is of length `2` which is also present in `reverse(s) == "edocteel"`.

**Example 2:**

**Input:** s = "abcba"

**Output:** true

**Explanation:** All of the substrings of length `2` `"ab"`, `"bc"`, `"cb"`, `"ba"` are also present in `reverse(s) == "abcba"`.

**Example 3:**

**Input:** s = "abcd"

**Output:** false

**Explanation:** There is no substring of length `2` in `s`, which is also present in the reverse of `s`.

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3083_ExistenceOfASubstringInAStringAndItsReverse_test.py`](../../../../../../test/python/strings/lc_3083_existence_of_a_substring_in_a_string_and_its_reverse/Solution3083_ExistenceOfASubstringInAStringAndItsReverse_test.py)

### 🐍 Python 1: ✅ One Line Solution — [`Solution3083_ExistenceOfASubstringInAStringAndItsReverse.py`](./Solution3083_ExistenceOfASubstringInAStringAndItsReverse.py)

#### 📝 Explanation

**Code #1 - Fancy Regex**

[Ref](https://leetcode.com/problems/existence-of-a-substring-in-a-string-and-its-reverse/solutions/4904273/1-line-java-python-regex/)

**Code #2 - Simple Regex**

**Code #3 - Sets Intersection**

Time complexity: $$O(n)$$. Space complexity: $$O(n)$$.

**Code #4 - Checking All Pairs**

Time complexity: $$O(n^2)$$. Space complexity: $$O(1)$$.

_Explanation source: [original post](https://leetcode.com/problems/existence-of-a-substring-in-a-string-and-its-reverse/solutions/5144891/)_

```python
class Solution3083_ExistenceOfASubstringInAStringAndItsReverse:
    def isSubstringPresent(self, s: str) -> bool:
        return search(r'(?=(.)(.)).*\2\1',s)
```

[← Back to Strings](../../README.md)

# 🧩 #1805 — Number of Different Integers in a String (Python)

## 📖 Problem Statement

You are given a string `word` that consists of digits and lowercase English letters.

You will replace every non-digit character with a space. For example, `"a123bc34d8ef34"` will become `" 123 34 8 34"`. Notice that you are left with some integers that are separated by at least one space: `"123"`, `"34"`, `"8"`, and `"34"`.

Return _the number of**different** integers after performing the replacement operations on _`word`.

Two integers are considered different if their decimal representations **without any leading zeros** are different.

**Example 1:**
    
    
    **Input:** word = "a _123_ bc _34_ d _8_ ef _34_ "
    **Output:** 3
    **Explanation:** The three different integers are "123", "34", and "8". Notice that "34" is only counted once.
    

**Example 2:**
    
    
    **Input:** word = "leet _1234_ code _234_ "
    **Output:** 2
    

**Example 3:**
    
    
    **Input:** word = "a _1_ b _01_ c _001_ "
    **Output:** 1
    **Explanation:** The three integers "1", "01", and "001" all represent the same integer because
    the leading zeros are ignored when comparing their decimal values.
    

**Constraints:**

  * `1 <= word.length <= 1000`
  * `word` consists of digits and lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1805_NumberOfDifferentIntegersInAString_Approach1_test.py`](../../../../../../test/python/strings/lc_1805_number_of_different_integers_in_a_string/Solution1805_NumberOfDifferentIntegersInAString_Approach1_test.py) · [`Solution1805_NumberOfDifferentIntegersInAString_Approach2_test.py`](../../../../../../test/python/strings/lc_1805_number_of_different_integers_in_a_string/Solution1805_NumberOfDifferentIntegersInAString_Approach2_test.py)

### 🐍 Python 1: [Python3] Short and easy to understand — [`Solution1805_NumberOfDifferentIntegersInAString_Approach1.py`](./Solution1805_NumberOfDifferentIntegersInAString_Approach1.py)

#### 📝 Explanation

We want to return only the part that matches the condition **('\d+)'** (matches one or more digits), then convert every element  to **int** and the length of the **set(nums)** will be the answer.

_Explanation source: [original post](https://leetcode.com/problems/number-of-different-integers-in-a-string/solutions/1491046/)_

```python
class Solution1805_NumberOfDifferentIntegersInAString_Approach1:
    def numDifferentIntegers(self, word: str) -> int:
        word = re.findall('(\d+)', word)
        nums = [int(i) for i in word]

        return len(set(nums))
```

### 🐍 Python 2: Easy to understand || Python || Regex || 0.00 ms — [`Solution1805_NumberOfDifferentIntegersInAString_Approach2.py`](./Solution1805_NumberOfDifferentIntegersInAString_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-different-integers-in-a-string/solutions/7549580/)_

```python
class Solution1805_NumberOfDifferentIntegersInAString_Approach2:
    def numDifferentIntegers(self, word: str) -> int:
        matches = re.findall(r'-?\d*\.?\d+', word)
        ans=[int(i) for i in matches]
        return len(set(ans))
```

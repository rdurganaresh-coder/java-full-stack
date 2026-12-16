[← Back to Strings](../../README.md)

# 🧩 #2710 — Remove Trailing Zeros From a String (Python)

## 📖 Problem Statement

Given a **positive** integer `num` represented as a string, return _the integer_`num` _without trailing zeros as a string_.

**Example 1:**
    
    
    **Input:** num = "51230100"
    **Output:** "512301"
    **Explanation:** Integer "51230100" has 2 trailing zeros, we remove them and return integer "512301".
    

**Example 2:**
    
    
    **Input:** num = "123"
    **Output:** "123"
    **Explanation:** Integer "123" has no trailing zeros, we return integer "123".
    

**Constraints:**

  * `1 <= num.length <= 1000`
  * `num` consists of only digits.
  * `num` doesn't have any leading zeros.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2710_RemoveTrailingZerosFromAString_Approach1_test.py`](../../../../../../test/python/strings/lc_2710_remove_trailing_zeros_from_a_string/Solution2710_RemoveTrailingZerosFromAString_Approach1_test.py) · [`Solution2710_RemoveTrailingZerosFromAString_Approach2_test.py`](../../../../../../test/python/strings/lc_2710_remove_trailing_zeros_from_a_string/Solution2710_RemoveTrailingZerosFromAString_Approach2_test.py)

### 🐍 Python 1: 2710. Remove Trailing Zeros From a String, Time complexity: O(N), Space complexity: O(1) — [`Solution2710_RemoveTrailingZerosFromAString_Approach1.py`](./Solution2710_RemoveTrailingZerosFromAString_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/remove-trailing-zeros-from-a-string/solutions/6177095/)_

```python
class Solution2710_RemoveTrailingZerosFromAString_Approach1:
    def removeTrailingZeros(self, num_str):
        len_num_str = len(num_str)
        len_trailing_zeros = 0
        i = len_num_str - 1
        while (i >= 0):
            if (num_str[i] == '0'):
                len_trailing_zeros += 1
            else:
                break

            i -= 1

        return num_str[:len_num_str-len_trailing_zeros]
```

### 🐍 Python 2: easy python 3 — [`Solution2710_RemoveTrailingZerosFromAString_Approach2.py`](./Solution2710_RemoveTrailingZerosFromAString_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/remove-trailing-zeros-from-a-string/solutions/7481283/)_

```python
class Solution2710_RemoveTrailingZerosFromAString_Approach2:
    def removeTrailingZeros(self, num: str) -> str:
        n = len(num)
        i = n-1
        while i>=0:
            if num[i] != '0':
                break
            i -= 1
        return num[:i+1]
```

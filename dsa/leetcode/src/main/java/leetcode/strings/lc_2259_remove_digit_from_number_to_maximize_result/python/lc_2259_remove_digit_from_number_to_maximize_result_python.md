[← Back to Strings](../../README.md)

# 🧩 #2259 — Remove Digit From Number to Maximize Result (Python)

## 📖 Problem Statement

You are given a string `number` representing a **positive integer** and a character `digit`.

Return _the resulting string after removing**exactly one occurrence** of _`digit` _from_`number` _such that the value of the resulting string in**decimal** form is **maximized**_. The test cases are generated such that `digit` occurs at least once in `number`.

**Example 1:**
    
    
    **Input:** number = "123", digit = "3"
    **Output:** "12"
    **Explanation:** There is only one '3' in "123". After removing '3', the result is "12".
    

**Example 2:**
    
    
    **Input:** number = "1231", digit = "1"
    **Output:** "231"
    **Explanation:** We can remove the first '1' to get "231" or remove the second '1' to get "123".
    Since 231 > 123, we return "231".
    

**Example 3:**
    
    
    **Input:** number = "551", digit = "5"
    **Output:** "51"
    **Explanation:** We can remove either the first or second '5' from "551".
    Both result in the string "51".
    

**Constraints:**

  * `2 <= number.length <= 100`
  * `number` consists of digits from `'1'` to `'9'`.
  * `digit` is a digit from `'1'` to `'9'`.
  * `digit` occurs at least once in `number`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2259_RemoveDigitFromNumberToMaximizeResult_test.py`](../../../../../../test/python/strings/lc_2259_remove_digit_from_number_to_maximize_result/Solution2259_RemoveDigitFromNumberToMaximizeResult_test.py)

### 🐍 Python 1: 2259. Remove Digit From Number to Maximi..., Time complexity: O(N), Space complexity: O(1) — [`Solution2259_RemoveDigitFromNumberToMaximizeResult.py`](./Solution2259_RemoveDigitFromNumberToMaximizeResult.py)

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

_Explanation source: [original post](https://leetcode.com/problems/remove-digit-from-number-to-maximize-result/solutions/6169242/)_

```python
class Solution2259_RemoveDigitFromNumberToMaximizeResult:
    def removeDigit(self, num_str, digit_str):
        prev_i = 0
        i = num_str.find(digit_str, prev_i)
        max_num = None
        while (i >= 0):
            curr_num_str = num_str[:i] + num_str[i+1:]
            curr_num = int(curr_num_str)
            if (max_num is None or curr_num >= max_num):
                max_num = curr_num

            prev_i = i + 1
            i = num_str.find(digit_str, prev_i)

        return str(max_num)
```

[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2119 — A Number After a Double Reversal (Python)

## 📖 Problem Statement

**Reversing** an integer means to reverse all its digits.

  * For example, reversing `2021` gives `1202`. Reversing `12300` gives `321` as the **leading zeros are not retained**.



Given an integer `num`, **reverse** `num` to get `reversed1`, **then reverse** `reversed1` to get `reversed2`. Return `true` _if_ `reversed2` _equals_ `num`. Otherwise return `false`.

**Example 1:**
    
    
    **Input:** num = 526
    **Output:** true
    **Explanation:** Reverse num to get 625, then reverse 625 to get 526, which equals num.
    

**Example 2:**
    
    
    **Input:** num = 1800
    **Output:** false
    **Explanation:** Reverse num to get 81, then reverse 81 to get 18, which does not equal num.
    

**Example 3:**
    
    
    **Input:** num = 0
    **Output:** true
    **Explanation:** Reverse num to get 0, then reverse 0 to get 0, which equals num.
    

**Constraints:**

  * `0 <= num <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2119_ANumberAfterADoubleReversal_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2119_a_number_after_a_double_reversal/Solution2119_ANumberAfterADoubleReversal_Approach1_test.py) · [`Solution2119_ANumberAfterADoubleReversal_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2119_a_number_after_a_double_reversal/Solution2119_ANumberAfterADoubleReversal_Approach2_test.py)

### 🐍 Python 1: 2119. A Number After a Double Reversal, Time complexity: O(1), Space complexity: O(1) — [`Solution2119_ANumberAfterADoubleReversal_Approach1.py`](./Solution2119_ANumberAfterADoubleReversal_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/a-number-after-a-double-reversal/solutions/6166568/)_

```python
class Solution2119_ANumberAfterADoubleReversal_Approach1:
    def isSameAfterReversals(self, num):
        if (num == 0):
            return True

        num_str = str(num)
        len_num_str = len(num_str)

        return num_str[0] != '0' and num_str[len_num_str - 1] != '0'
```

### 🐍 Python 2: Clean ✅ | Simple ✨ | Beats 💯% | One-Liner 📝| O(1) Complexity | Easy to Understand 💡  — [`Solution2119_ANumberAfterADoubleReversal_Approach2.py`](./Solution2119_ANumberAfterADoubleReversal_Approach2.py)

#### 📝 Explanation

---
**Approach 1 - My approach**

---

**Intuition**

This problem asks us to determine if a number remains the same after being reversed twice. The key insight is that reversing a number twice should return the original number unless trailing zeros are present. Numbers with trailing zeros will lose those zeros after the first reversal (e.g., 120 → 021 → 21), so they won't match the original.

**Approach**

We'll use a double reversal comparison strategy:
1. **Reversal function**: Create helper to reverse digits using modulo and division
2. **Digit extraction**: Extract rightmost digit with num % 10
3. **Build reversed**: Multiply running result by 10 and add new digit
4. **Double application**: Apply reversal twice: reverse(reverse(num))
5. **Equality check**: Compare double-reversed result with original

This approach directly implements the problem statement to check the property.

**Complexity**

- Time complexity: $$O(d)$$
  Where d is the number of digits, as we process each digit twice (two reversals).

- Space complexity: $$O(1)$$
  We use only constant extra space for variables during reversal operations.

**Approach 2 - One Liner and O(1) complexity**

---

**Only numbers with trailing zeros (except 0 itself) fail**

**Please note that all the code was written entirely by me. The explanation of the solution has been rephrased by AI to enhance clarity and understanding. Thank you for your understanding.**

_Explanation source: [original post](https://leetcode.com/problems/a-number-after-a-double-reversal/solutions/7518918/)_

```python
class Solution2119_ANumberAfterADoubleReversal_Approach2:
    def reverse(self, num):
        temp = num
        rem = 0
        while temp > 0:
            rem = rem * 10 + temp % 10
            temp //= 10
        return rem

    def isSameAfterReversals(self, num):
        return self.reverse(self.reverse(num)) == num
```

[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1432 — Max Difference You Can Get From Changing an Integer (Python)

## 📖 Problem Statement

You are given an integer `num`. You will apply the following steps to `num` **two** separate times:

  * Pick a digit `x (0 <= x <= 9)`.
  * Pick another digit `y (0 <= y <= 9)`. Note `y` can be equal to `x`.
  * Replace all the occurrences of `x` in the decimal representation of `num` by `y`.



Let `a` and `b` be the two results from applying the operation to `num` _independently_.

Return _the max difference_ between `a` and `b`.

Note that neither `a` nor `b` may have any leading zeros, and **must not** be 0.

**Example 1:**
    
    
    **Input:** num = 555
    **Output:** 888
    **Explanation:** The first time pick x = 5 and y = 9 and store the new integer in a.
    The second time pick x = 5 and y = 1 and store the new integer in b.
    We have now a = 999 and b = 111 and max difference = 888
    

**Example 2:**
    
    
    **Input:** num = 9
    **Output:** 8
    **Explanation:** The first time pick x = 9 and y = 9 and store the new integer in a.
    The second time pick x = 9 and y = 1 and store the new integer in b.
    We have now a = 9 and b = 1 and max difference = 8
    

**Constraints:**

  * `1 <= num <= 10^8`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1432_max_difference_you_can_get_from_changing_an_integer/Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach1_test.py) · [`Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1432_max_difference_you_can_get_from_changing_an_integer/Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach2_test.py) · [`Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1432_max_difference_you_can_get_from_changing_an_integer/Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach1.py`](./Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach1.py)

```python
class Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach1:
    def maxDiff(self, num: int) -> int:
        def change(x, y):
            return str(num).replace(str(x), str(y))

        min_num = max_num = num
        for x in range(10):
            for y in range(10):
                res = change(x, y)
                # Check if there are leading zeros
                if res[0] != "0":
                    res_i = int(res)
                    min_num = min(min_num, res_i)
                    max_num = max(max_num, res_i)

        return max_num - min_num
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach2.py`](./Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach2.py)

```python
class Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach2:
    def maxDiff(self, num: int) -> int:
        min_num, max_num = str(num), str(num)

        # Find a high position and replace it with 9.
        for digit in max_num:
            if digit != "9":
                max_num = max_num.replace(digit, "9")
                break

        # Replace the most significant bit with 1
        # Or find a high-order digit that is not equal to the highest digit and replace it with 0.
        for i, digit in enumerate(min_num):
            if i == 0:
                if digit != "1":
                    min_num = min_num.replace(digit, "1")
                    break
            else:
                if digit != "0" and digit != min_num[0]:
                    min_num = min_num.replace(digit, "0")
                    break

        return int(max_num) - int(min_num)
```

### 🐍 Python 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach3.py`](./Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach3.py)

#### 📝 Explanation

**NOTE* :  ***Submission in Dart language**

----
----

---

**✅ Intuition**

The goal is to find the **maximum difference** between two numbers that can be created by replacing **all occurrences of one digit** in the number with **another digit**.

We try replacing each **unique digit** in the number with **digits 0 through 9**, making sure the result is valid (no leading zeros), and track the max and min values.

---

**✅ Approach**

1. Convert the number to a string to access individual digits.
2. For each **unique digit** in the number:

   * Try replacing it with every digit from `0` to `9`.
   * Skip invalid replacements that would cause a leading zero.
   * Calculate the new number, and update the max and min values accordingly.
3. Return the difference between `maxVal` and `minVal`.

---

**✅ Complexity**

* **Time complexity:**
  $O(d \cdot 10 \cdot d) = O(100) = O(1)$
  where `d` is the number of digits in the number (max 10 for int).
* **Space complexity:**
  $O(d)$
  for storing the string version and sets.

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/max-difference-you-can-get-from-changing-an-integer/solutions/6845360/)_

```python
class Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach3:
    def maxDiff(self, num: int) -> int:
        numStr = str(num)
        uniqueDigits = set(numStr)
        maxVal = num
        minVal = num

        for digit in uniqueDigits:
            for newDigit in '0123456789':
                if numStr[0] == digit and newDigit == '0':
                    continue
                newNumStr = numStr.replace(digit, newDigit)
                newNum = int(newNumStr)
                maxVal = max(maxVal, newNum)
                minVal = min(minVal, newNum)

        return maxVal - minVal
```

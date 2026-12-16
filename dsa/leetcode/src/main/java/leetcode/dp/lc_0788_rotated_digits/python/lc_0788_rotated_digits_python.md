[← Back to Dynamic Programming](../../README.md)

# 🧩 #788 — Rotated Digits (Python)

## 📖 Problem Statement

An integer `x` is a **good** if after rotating each digit individually by 180 degrees, we get a valid number that is different from `x`. Each digit must be rotated - we cannot choose to leave it alone.

A number is valid if each digit remains a digit after rotation. For example:

  * `0`, `1`, and `8` rotate to themselves,
  * `2` and `5` rotate to each other (in this case they are rotated in a different direction, in other words, `2` or `5` gets mirrored),
  * `6` and `9` rotate to each other, and
  * the rest of the numbers do not rotate to any other number and become invalid.



Given an integer `n`, return _the number of**good** integers in the range _`[1, n]`.

**Example 1:**
    
    
    **Input:** n = 10
    **Output:** 4
    **Explanation:** There are four good numbers in the range [1, 10] : 2, 5, 6, 9.
    Note that 1 and 10 are not good numbers, since they remain unchanged after rotating.
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** 0
    

**Example 3:**
    
    
    **Input:** n = 2
    **Output:** 1
    

**Constraints:**

  * `1 <= n <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0788_RotatedDigits_Approach1_test.py`](../../../../../../test/python/dp/lc_0788_rotated_digits/Solution0788_RotatedDigits_Approach1_test.py) · [`Solution0788_RotatedDigits_Approach2_test.py`](../../../../../../test/python/dp/lc_0788_rotated_digits/Solution0788_RotatedDigits_Approach2_test.py) · [`Solution0788_RotatedDigits_Approach3_test.py`](../../../../../../test/python/dp/lc_0788_rotated_digits/Solution0788_RotatedDigits_Approach3_test.py)

### 🐍 Python 1: Digit DP | Explained Brute to Optimal | Video solution available — [`Solution0788_RotatedDigits_Approach1.py`](./Solution0788_RotatedDigits_Approach1.py)

#### 📝 Explanation

**Intuition**

steps:
1. dp state
dp[i] =
0 => invalid number (has 3,4,7)
1 => valid but unchanged (only 0,1,8)
2 => valid and changed (GOOD number)
2. dp transition
For any number i:
a = dp[i / 10]  => result of prefix
b = dp[i % 10] => result of last digit
3. different cases of a and b
if(a == 1 && b == 1) dp[i] = 1 // unchanged digits
else if(a>=1 && b>=1) dp[i] = 2 // both valid and atleast one digit changes, so a good number
else dp[i]=0 // means invalid digit
4. return the count of good numbers

_Explanation source: [original post](https://leetcode.com/problems/rotated-digits/solutions/8126686/)_

```python
class Solution0788_RotatedDigits_Approach1:
    def rotatedDigits(self, n: int) -> int:
        dp = [0] * (n + 1)
        count = 0

        for i in range(n + 1):
            if i < 10:
                if i in (0, 1, 8):
                    dp[i] = 1
                elif i in (2, 5, 6, 9):
                    dp[i] = 2
                    count += 1
                else:
                    dp[i] = 0
            else:
                a = dp[i // 10]
                b = dp[i % 10]

                if a == 1 and b == 1:
                    dp[i] = 1
                elif a >= 1 and b >= 1:
                    dp[i] = 2
                    count += 1
                else:
                    dp[i] = 0

        return count
```

### 🐍 Python 2: One-Liner Brute Force with Digit Checks | Explained — [`Solution0788_RotatedDigits_Approach2.py`](./Solution0788_RotatedDigits_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem is about identifying numbers that remain valid after rotation and also change to a different number.

Each digit behaves in one of three ways:

* '0','1','8' - valid but no change
* '2','5','6','9' - valid and changes
* '3','4','7' - invalid

So a number is good if:

* It contains no invalid digits.
* It contains at least one changing digit.

___

**Approach**

We iterate through all numbers from 1 to n and:

* Convert each number to string

* Check two conditions:

    * It should not contain invalid digits ('3','4','7')
    * It should contain at least one changing digit ('2','5','6','9')

* Count how many numbers satisfy both conditions

___

**Explanation**

Convert each number into a string for digit-wise checking.

    for s in map(str, range(1, n+1)):

Checks if the number has at least one digit that changes after rotation.

    not any(c in '347' for c in s)

Counts all numbers satisfying both conditions.

    sum(...)
___

**Complexity**

- Time complexity: O(n log n) (Each number is processed digit by digit)

- Space complexity: O(1)

___

_Explanation source: [original post](https://leetcode.com/problems/rotated-digits/solutions/8126672/)_

```python
class Solution0788_RotatedDigits_Approach2:
    def rotatedDigits(self, n: int) -> int:
        return sum(
            any(c in '2569' for c in s) and not any(c in '347' for c in s)
            for s in map(str, range(1, n+1))
        )
```

### 🐍 Python 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0788_RotatedDigits_Approach3.py`](./Solution0788_RotatedDigits_Approach3.py)

#### 📝 Explanation

---

**Approach**

I loop from 1 to n.

For each number:

* I break it into digits using modulo and division.
* I track two things:

  * Whether the number is valid.
  * Whether it actually changes after rotation.

For each digit:

* If it's 3, 4, or 7 → invalid → stop checking this number.
* If it's 2, 5, 6, or 9 → mark that it changes.
* Otherwise (0,1,8) → valid but no change.

At the end:

* If the number is valid AND has at least one changing digit → count it.

Finally, return the total count.

---

_Explanation source: [original post](https://leetcode.com/problems/rotated-digits/solutions/8126808/)_

```python
class Solution0788_RotatedDigits_Approach3:
    def rotatedDigits(self, n: int) -> int:
        count = 0

        for i in range(1, n + 1):
            num = i
            isValid = True
            hasChange = False

            while num > 0:
                digit = num % 10

                if digit in [3, 4, 7]:
                    isValid = False
                    break

                if digit in [2, 5, 6, 9]:
                    hasChange = True

                num //= 10

            if isValid and hasChange:
                count += 1

        return count
```

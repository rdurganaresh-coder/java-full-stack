[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3232 — Find if Digit Game Can Be Won (Python)

## 📖 Problem Statement

You are given an array of **positive** integers `nums`.

Alice and Bob are playing a game. In the game, Alice can choose **either** all single-digit numbers or all double-digit numbers from `nums`, and the rest of the numbers are given to Bob. Alice wins if the sum of her numbers is **strictly greater** than the sum of Bob's numbers.

Return `true` if Alice can win this game, otherwise, return `false`.

**Example 1:**

**Input:** nums = [1,2,3,4,10]

**Output:** false

**Explanation:**

Alice cannot win by choosing either single-digit or double-digit numbers.

**Example 2:**

**Input:** nums = [1,2,3,4,5,14]

**Output:** true

**Explanation:**

Alice can win by choosing single-digit numbers which have a sum equal to 15.

**Example 3:**

**Input:** nums = [5,5,5,25]

**Output:** true

**Explanation:**

Alice can win by choosing double-digit numbers which have a sum equal to 25.

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 99`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3232_FindIfDigitGameCanBeWon_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3232_find_if_digit_game_can_be_won/Solution3232_FindIfDigitGameCanBeWon_Approach1_test.py) · [`Solution3232_FindIfDigitGameCanBeWon_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3232_find_if_digit_game_can_be_won/Solution3232_FindIfDigitGameCanBeWon_Approach2_test.py)

### 🐍 Python 1: 🎯 Alice vs Numbers – Can She Win? – Accurate & Beginner-Friendly ✅ — [`Solution3232_FindIfDigitGameCanBeWon_Approach1.py`](./Solution3232_FindIfDigitGameCanBeWon_Approach1.py)

#### 📝 Explanation

**Title: 🎯 Alice vs Numbers – Can She Win? – Accurate & Beginner-Friendly ✅**

**Intuition**

We need to determine if Alice can win a game based on the array of numbers:
- Numbers with more than one digit contribute to `dd` (double-digit sum).
- Numbers with a single digit contribute to `sd` (single-digit sum).
- Alice wins if the absolute difference `abs(dd - sd)` is greater than 0.

**Approach**

- Initialize `dd` and `sd` as 0.
- Traverse the array:
  - If the number has more than one digit (`i // 10 != 0`), add it to `dd`.
  - Otherwise, add it to `sd`.
- Return `True` if `abs(dd - sd) > 0`, else `False`.

**Complexity**

- Time complexity: $$O(n)$$✅
  We traverse the array once.
- Space complexity: $$O(1)$$✅
  Only two variables are used.

**Code (C++)✅**

**Code (Python)✅**

**Code (Java)✅**

**Code (C)✅**

_Explanation source: [original post](https://leetcode.com/problems/find-if-digit-game-can-be-won/solutions/7208089/)_

```python
class Solution3232_FindIfDigitGameCanBeWon_Approach1:
    def canAliceWin(self, nums):
        dd, sd = 0, 0
        for i in nums:
            if i // 10 != 0:
                dd += i
            else:
                sd += i
        if abs(dd - sd) > 0:
            return True
        return False
```

### 🐍 Python 2: Easy Solutions  — [`Solution3232_FindIfDigitGameCanBeWon_Approach2.py`](./Solution3232_FindIfDigitGameCanBeWon_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/find-if-digit-game-can-be-won/solutions/7094881/)_

```python
class Solution3232_FindIfDigitGameCanBeWon_Approach2:
    def canAliceWin(self, nums: List[int]) -> bool:
        sum1 = 0
        sum2 = 0

        for num in nums:
            if num > 9:
                sum1 += num
            else:
                sum2 += num
        if sum1 == sum2:
            return False
        return True
```

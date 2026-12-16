[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2897 — Apply Operations on Array to Maximize Sum of Squares (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and a **positive** integer `k`.

You can do the following operation on the array **any** number of times:

  * Choose any two distinct indices `i` and `j` and **simultaneously** update the values of `nums[i]` to `(nums[i] AND nums[j])` and `nums[j]` to `(nums[i] OR nums[j])`. Here, `OR` denotes the bitwise `OR` operation, and `AND` denotes the bitwise `AND` operation.



You have to choose `k` elements from the final array and calculate the sum of their **squares**.

Return _the**maximum** sum of squares you can achieve_.

Since the answer can be very large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** nums = [2,6,5,8], k = 2
    **Output:** 261
    **Explanation:** We can do the following operations on the array:
    - Choose i = 0 and j = 3, then change nums[0] to (2 AND 8) = 0 and nums[3] to (2 OR 8) = 10. The resulting array is nums = [0,6,5,10].
    - Choose i = 2 and j = 3, then change nums[2] to (5 AND 10) = 0 and nums[3] to (5 OR 10) = 15. The resulting array is nums = [0,6,0,15].
    We can choose the elements 15 and 6 from the final array. The sum of squares is 15^2 + 6^2 = 261.
    It can be shown that this is the maximum value we can get.
    

**Example 2:**
    
    
    **Input:** nums = [4,5,4,7], k = 3
    **Output:** 90
    **Explanation:** We do not need to apply any operations.
    We can choose the elements 7, 5, and 4 with a sum of squares: 7^2 + 5^2 + 4^2 = 90.
    It can be shown that this is the maximum value we can get.
    

**Constraints:**

  * `1 <= k <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2897_apply_operations_on_array_to_maximize_sum_of_squares/Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach1_test.py) · [`Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2897_apply_operations_on_array_to_maximize_sum_of_squares/Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach2_test.py) · [`Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2897_apply_operations_on_array_to_maximize_sum_of_squares/Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach1.py`](./Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach1.py)

```python
class Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach1:
    def maxSum(self, nums: List[int], k: int) -> int:
        MOD = 10**9 + 7
        cnt = [0] * 30

        # Count the number of 1 bits at each position
        for num in nums:
            for i in range(30):
                if num & (1 << i):
                    cnt[i] += 1

        res = 0
        for _ in range(k):
            cur = 0
            # Construct the current number from the most significant bit to the least significant bit
            for j in range(29, -1, -1):
                if cnt[j] > 0:
                    cur |= 1 << j
                    cnt[j] -= 1
            res = (res + cur * cur) % MOD

        return res
```

### 🐍 Python 2: ✅ Bits Are Coins, Stack Them Up Explained | O(n + k) | 2 Lines — [`Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach2.py`](./Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach2.py)

#### 📝 Explanation

**Intuition**

Picture every 1-bit as a **coin**, sitting in the column for its bit position.

Example 1 is :

**Step 1: The Operation Only Moves Coins**

 leaves the coins both numbers share where they are. Every coin that only one of them has goes to the  number. Coins never appear or disappear, so , the number of coins in each column, **never changes**.

Apply the operation to enough pairs and every column's coins can be pushed into the top rows:

**Step 2: Stacking Is Optimal**

Squares reward unevenness. With the same total of 3, $3^2 + 0^2 = 9$ beats $2^2 + 1^2 = 5$. In general, moving an amount $d$ from a smaller number $b$ to a bigger number $a$ changes the sum of squares by

$(a + d)^2 + (b - d)^2 - a^2 - b^2 = 2d(a - b) + 2d^2 > 0$

So a coin is always worth more in a bigger number, and coins left in numbers we don't choose are wasted.

A number can hold at most one coin per column. So the biggest number takes one coin from **every** column, the next one takes one from every column that still has a coin, and so on.

**Step 3: Read the Rows**

Row  gets a coin from column  exactly when . Build the first  rows and add up their squares.

For Example 1 with , that's $15^2 + 6^2 = 261$ ✅

**Complexity**

- Time: $O(30 \cdot (n + k)) = O(n + k)$
- Space: $O(30) = O(1)$

**2 Lines**

**At Most 30 Different Rows | Beats 100%**

*Idea by [@Deniska](https://leetcode.com/u/Someth1ngFunny/) in the comments, thanks!*

A row only changes when some column runs out of coins. There are only 30 columns, so most of the  rows are repeats.

Walk the columns in the order they run out. A column with  coins feeds rows , so all rows from  to  are equal: add  in one step, then drop the empty column's bit from . Cap  at  so we stop after  rows. Columns that run out together just add zero rows.

For Example 1,  is 1 for bit0 and bit3 and 2 for bit1 and bit2:

$225 + 36 = 261$ ✅

- Time: $O(30 \cdot n + 30 \log 30) = O(n)$
- Space: $O(30) = O(1)$

Since , the main solution is $O(n)$ too. This one just skips the $30 \cdot k$ row loop, which makes it roughly 2× faster at .

_Explanation source: [original post](https://leetcode.com/problems/apply-operations-on-array-to-maximize-sum-of-squares/solutions/8568541/)_

```python
class Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach2:
    def maxSum(self, nums: list[int], k: int) -> int:
        cnt = [sum(x >> b & 1 for x in nums) for b in range(30)]  # coins in each bit column, never changes
        total = 0
        for i in range(k):  # build row i of the stacked picture
            row = sum(1 << b for b in range(30) if cnt[b] > i)  # a coin from every column with more than i coins
            total += row * row
        return total % (10**9 + 7)
```

### 🐍 Python 3: God is Great 491 — [`Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach3.py`](./Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/apply-operations-on-array-to-maximize-sum-of-squares/solutions/8567993/)_

```python
class Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach3:
     def maxSum(self, A: List[int], k: int) -> int:
        count = [0] * 35
        for a in A:
            for i in range(35):
                if a & (1 << i):
                    count[i] += 1
        res = 0
        mod = 10 ** 9 + 7
        for j in range(k):
            cur = 0
            for i in range(35):
                if count[i]:
                    count[i] -= 1
                    cur += 1 << i
            res += cur * cur % mod
        return res % mod
```

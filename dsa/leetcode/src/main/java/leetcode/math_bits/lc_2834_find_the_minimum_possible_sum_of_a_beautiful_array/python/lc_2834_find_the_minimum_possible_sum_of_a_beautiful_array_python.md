[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2834 — Find the Minimum Possible Sum of a Beautiful Array (Python)

## 📖 Problem Statement

You are given positive integers `n` and `target`.

An array `nums` is **beautiful** if it meets the following conditions:

  * `nums.length == n`.
  * `nums` consists of pairwise **distinct** **positive** integers.
  * There doesn't exist two **distinct** indices, `i` and `j`, in the range `[0, n - 1]`, such that `nums[i] + nums[j] == target`.



Return _the**minimum** possible sum that a beautiful array could have modulo _`10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 2, target = 3
    **Output:** 4
    **Explanation:** We can see that nums = [1,3] is beautiful.
    - The array nums has length n = 2.
    - The array nums consists of pairwise distinct positive integers.
    - There doesn't exist two distinct indices, i and j, with nums[i] + nums[j] == 3.
    It can be proven that 4 is the minimum possible sum that a beautiful array could have.
    

**Example 2:**
    
    
    **Input:** n = 3, target = 3
    **Output:** 8
    **Explanation:** We can see that nums = [1,3,4] is beautiful.
    - The array nums has length n = 3.
    - The array nums consists of pairwise distinct positive integers.
    - There doesn't exist two distinct indices, i and j, with nums[i] + nums[j] == 3.
    It can be proven that 8 is the minimum possible sum that a beautiful array could have.
    

**Example 3:**
    
    
    **Input:** n = 1, target = 1
    **Output:** 1
    **Explanation:** We can see, that nums = [1] is beautiful.
    

**Constraints:**

  * `1 <= n <= 10^9`
  * `1 <= target <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2834_FindTheMinimumPossibleSumOfABeautifulArray_test.py`](../../../../../../test/python/math_bits/lc_2834_find_the_minimum_possible_sum_of_a_beautiful_array/Solution2834_FindTheMinimumPossibleSumOfABeautifulArray_test.py)

### 🐍 Python 1: [C++ / Python 3] 🏆 O(1) Time & Space | Pure Math & Greedy | Detailed Explanation — [`Solution2834_FindTheMinimumPossibleSumOfABeautifulArray.py`](./Solution2834_FindTheMinimumPossibleSumOfABeautifulArray.py)

#### 📝 Explanation

**Content**

> **Key Insight:** > Since `n` and `target` can be as large as $10^9$, an $O(n)$ simulation array or loop will result in a **Time Limit Exceeded (TLE)**. We must use a Greedy mathematical approach by calculating the sum of arithmetic progressions in $O(1)$ time.

**Problem Analysis & Intuition**

To build a "beautiful array" with the strictly minimum possible sum, we must greedily select the smallest available positive integers.
The core constraint states that no two elements can sum up to `target`. Therefore, if we pick an integer `x`, we are strictly forbidden from picking `target - x`.

To minimize the total sum, between the conflicting pair `(x, target - x)`, we must always choose the smaller value. This means we can safely pick all integers from $1$ up to $\lfloor \text{target} / 2 \rfloor$. Let's denote this safe upper boundary as `mid`. No two numbers in the range $[1, \text{mid}]$ will ever sum to `target`.

**Approach**

We can divide the construction of our array into two distinct parts:

**Part 1: The Safe Lower Half**
We greedily take numbers starting from $1, 2, 3, \dots$ up to `mid`.

* If the required number of elements `n` is less than or equal to `mid` ($n \le \text{mid}$), we simply take the first `n` integers.
* The sum is the standard arithmetic progression formula:

$$ \text{Sum} = \frac{n \times (n + 1)}{2} $$

**Part 2: Bypassing the Forbidden Range**
If $n > \text{mid}$, we take all `mid` elements from the safe lower half. We are now forced to skip all numbers from $\text{mid} + 1$ to $\text{target} - 1$ because picking any of them would form a pair summing to `target` with the numbers we already chose.

* We must fulfill the remaining $k = n - \text{mid}$ elements by starting our selection from `target` upwards: $\text{target}, \text{target} + 1, \dots, \text{target} + k - 1$.
* The sum of these remaining $k$ elements is an arithmetic progression where the first term is $a = \text{target}$ and the last term is $l = \text{target} + k - 1$:

$$ \text{Sum}_2 = \frac{k \times (2 \times \text{target} + k - 1)}{2} $$

*Note: All calculations must be done using 64-bit integers to prevent overflow before applying the modulo $10^9 + 7$.*

**Complexity**

* **Time Complexity:** $O(1)$
We utilize pure mathematical formulas to compute the sums directly in constant time, entirely eliminating the need for iterative loops.
* **Space Complexity:** $O(1)$
Only a few variables are allocated to store intermediate calculations, using constant extra space.

_Explanation source: [original post](https://leetcode.com/problems/find-the-minimum-possible-sum-of-a-beautiful-array/solutions/7647893/)_

```python
class Solution2834_FindTheMinimumPossibleSumOfABeautifulArray:
    def minimumPossibleSum(self, n: int, target: int) -> int:
        MOD = 1_000_000_007
        mid = target // 2

        # Case 1: All required elements fall within the safe lower half
        if n <= mid:
            return (n * (n + 1) // 2) % MOD

        # Case 2: We need elements beyond the safe lower half
        sum_first_half = mid * (mid + 1) // 2

        k = n - mid # Remaining elements needed
        sum_second_half = k * (2 * target + k - 1) // 2

        return (sum_first_half + sum_second_half) % MOD
```

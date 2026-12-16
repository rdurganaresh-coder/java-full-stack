[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3115 — Maximum Prime Difference (Python)

## 📖 Problem Statement

You are given an integer array `nums`.

Return an integer that is the **maximum** distance between the **indices** of two (not necessarily different) prime numbers in `nums` _._

**Example 1:**

**Input:** nums = [4,2,9,5,3]

**Output:** 3

**Explanation:** `nums[1]`, `nums[3]`, and `nums[4]` are prime. So the answer is `|4 - 1| = 3`.

**Example 2:**

**Input:** nums = [4,8,2,8]

**Output:** 0

**Explanation:** `nums[2]` is prime. Because there is just one prime number, the answer is `|2 - 2| = 0`.

**Constraints:**

  * `1 <= nums.length <= 3 * 10^5`
  * `1 <= nums[i] <= 100`
  * The input is generated such that the number of prime numbers in the `nums` is at least one.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3115_MaximumPrimeDifference_test.py`](../../../../../../test/python/math_bits/lc_3115_maximum_prime_difference/Solution3115_MaximumPrimeDifference_test.py)

### 🐍 Python 1: Sieve Of Eratosthenes || Number Theory — [`Solution3115_MaximumPrimeDifference.py`](./Solution3115_MaximumPrimeDifference.py)

#### 📝 Explanation

**Intuition**

1️⃣ We want the distance between the first prime element (from the left) and the last prime element (from the right).
2️⃣ Use Sieve of Eratosthenes to precompute primes up to 100.
3️⃣ Traverse from the start until we find the first prime → ptr1.
4️⃣ Traverse from the end until we find the last prime → ptr2.
5️⃣ The answer is simply ptr2 - ptr1 (index difference).

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

1️⃣ Build a prime lookup array using sieve up to 100.
2️⃣ Initialize two pointers: ptr1 = 0, ptr2 = n-1.
3️⃣ Move ptr1 forward until nums[ptr1] is prime.
4️⃣ Move ptr2 backward until nums[ptr2] is prime.
5️⃣ Return ptr2 - ptr1.

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(n + m log log m) → n for scanning array, m=100 for sieve
≈ O(n) in practice

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(m) → prime array of size 101

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-prime-difference/solutions/8428896/)_

```python
class Solution3115_MaximumPrimeDifference:
    def maximumPrimeDifference(self, nums):
        # sieve up to 100
        prime = [True] * 101
        prime[0] = prime[1] = False
        for i in range(2, 11):
            if prime[i]:
                for j in range(i*i, 101, i):
                    prime[j] = False

        ptr1, ptr2 = 0, len(nums)-1
        while ptr1 < len(nums) and not prime[nums[ptr1]]:
            ptr1 += 1
        while ptr2 >= 0 and not prime[nums[ptr2]]:
            ptr2 -= 1
        return ptr2 - ptr1
```

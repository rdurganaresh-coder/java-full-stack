[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3470 — Permutations IV (Python)

## 📖 Problem Statement

Given two integers, `n` and `k`, an **alternating permutation** is a permutation of the first `n` positive integers such that no **two** adjacent elements are both odd or both even.

Return the **k-th** **alternating permutation** sorted in _lexicographical order_. If there are fewer than `k` valid **alternating permutations** , return an empty list.

**Example 1:**

**Input:** n = 4, k = 6

**Output:** [3,4,1,2]

**Explanation:**

The lexicographically-sorted alternating permutations of `[1, 2, 3, 4]` are:

  1. `[1, 2, 3, 4]`
  2. `[1, 4, 3, 2]`
  3. `[2, 1, 4, 3]`
  4. `[2, 3, 4, 1]`
  5. `[3, 2, 1, 4]`
  6. `[3, 4, 1, 2]` ← 6th permutation
  7. `[4, 1, 2, 3]`
  8. `[4, 3, 2, 1]`



Since `k = 6`, we return `[3, 4, 1, 2]`.

**Example 2:**

**Input:** n = 3, k = 2

**Output:** [3,2,1]

**Explanation:**

The lexicographically-sorted alternating permutations of `[1, 2, 3]` are:

  1. `[1, 2, 3]`
  2. `[3, 2, 1]` ← 2nd permutation



Since `k = 2`, we return `[3, 2, 1]`.

**Example 3:**

**Input:** n = 2, k = 3

**Output:** []

**Explanation:**

The lexicographically-sorted alternating permutations of `[1, 2]` are:

  1. `[1, 2]`
  2. `[2, 1]`



There are only 2 alternating permutations, but `k = 3`, which is out of range. Thus, we return an empty list `[]`.

**Constraints:**

  * `1 <= n <= 100`
  * `1 <= k <= 10^15`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3470_PermutationsIv_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3470_permutations_iv/Solution3470_PermutationsIv_Approach1_test.py) · [`Solution3470_PermutationsIv_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3470_permutations_iv/Solution3470_PermutationsIv_Approach2_test.py) · [`Solution3470_PermutationsIv_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3470_permutations_iv/Solution3470_PermutationsIv_Approach3_test.py)

### 🐍 Python 1: 🔥🔥🔥 Easy Python Solution with Video 🔥🔥🔥 — [`Solution3470_PermutationsIv_Approach1.py`](./Solution3470_PermutationsIv_Approach1.py)

```python
class Solution3470_PermutationsIv_Approach1:
    def permute(self, n: int, k: int) -> List[int]:
        if n % 2:
            # 1 2 3 4 5
            return self.permute_rec(n, k, [i for i in range(1, n+1)], True, False)
        else:
            # 1 2 3 4
            return self.permute_rec(n, k, [i for i in range(1, n+1)], True, True)

    def permute_rec(self, n: int, k: int, left_over_numbers: list[int], can_use_odd: bool, can_use_even: bool):
        if n == 0:
            return []
        # un => number of alternating permutations of length n with n//2 odd numbers and n//2 even numbers (n%2==0)
        # vn => number of alternating permutations of length n with n//2 odd numbers and n//2 + 1 even numbers (n%2==1)
        # wn => number of alternating permutations of length n with n//2 + 1 odd numbers and n//2 even numbers (n%2==1)

        # Recursive relation:
        # un = n//2 * vn-1 + n//2 * wn-1
        # vn = (n//2 + 1) * (un-1 // 2)
        # wn = (n//2 + 1) * (un-1 // 2)

        u: list[int] = [0 for _ in range(n+1)]
        u[0] = 2
        v: list[int] = [0 for _ in range(n+1)]
        w: list[int] = [0 for _ in range(n+1)]

        for i in range(1, n+1):
            if i % 2:
                # if i is odd
                v[i] = (i // 2 + 1) * (u[i-1] // 2)
                w[i] = (i // 2 + 1) * (u[i-1] // 2)
            else:
                # if i is even
                u[i] = i // 2 * v[i-1] + i // 2 * w[i-1]

        if n % 2:
            # if n is odd
            if k > w[n]:
                return []
        else:
            # if n is even
            if k > u[n]:
                return []

        if n % 2:
            # if n is odd
            bucket_size: int = w[n] // (n // 2 + 1)
            bucket: int = (k - 1) // bucket_size
            bucket_copy: int = bucket
            prefix_number = -1
            for i in range(len(left_over_numbers)):
                if left_over_numbers[i] % 2 and can_use_odd:
                    bucket_copy -= 1
                    if bucket_copy == -1:
                        prefix_number = left_over_numbers[i]
                        break
                if left_over_numbers[i] % 2 == 0 and can_use_even:
                    bucket_copy -= 1
                    if bucket_copy == -1:
                        prefix_number = left_over_numbers[i]
                        break
            assert prefix_number != -1
            left_over_numbers.remove(prefix_number)  # O(n)
            return [prefix_number] + self.permute_rec(
                n - 1,
                k - bucket * bucket_size,
                left_over_numbers,
                prefix_number % 2 == 0,
                prefix_number % 2 == 1
            )
        else:
            # if n is even
            bucket_size: int = u[n] // n
            bucket: int = (k - 1) // bucket_size
            bucket_copy: int = bucket
            prefix_number = -1
            for i in range(len(left_over_numbers)):
                if left_over_numbers[i] % 2 and can_use_odd:
                    bucket_copy -= 1
                    if bucket_copy == -1:
                        prefix_number = left_over_numbers[i]
                        break
                if left_over_numbers[i] % 2 == 0 and can_use_even:
                    bucket_copy -= 1
                    if bucket_copy == -1:
                        prefix_number = left_over_numbers[i]
                        break
            assert prefix_number != -1
            left_over_numbers.remove(prefix_number)  # O(n)
            return [prefix_number] + self.permute_rec(
                n - 1,
                k - bucket * bucket_size,
                left_over_numbers,
                prefix_number % 2 == 0,
                prefix_number % 2 == 1
            )
```

### 🐍 Python 2: [Python] Value by Value — [`Solution3470_PermutationsIv_Approach2.py`](./Solution3470_PermutationsIv_Approach2.py)

#### 📝 Explanation

We build the permutation value by value with the same algorithm as if we are writing the k-th permutation with no restrictions.

`want` stores the parity of the next desired digit. Except when N is even, the very first digit could be odd or even.

`ways` stores the number of permutations given we select value `v` next.

_Explanation source: [original post](https://leetcode.com/problems/permutations-iv/solutions/6483324/)_

```python
class Solution3470_PermutationsIv_Approach2:
    def permute(self, N, K):
        ans = []
        vals = list(range(1, N + 1))
        want = 1

        for t in range(N):
            ways = factorial(N - 1 - t >> 1) * factorial(N - t >> 1)

            for i, v in enumerate(vals):
                if v % 2 != want and (t or N % 2):
                    continue
                if K <= ways:
                    break
                K -= ways
            else:
                return []

            ans.append(vals.pop(i))
            want = ans[-1] & 1 ^ 1

        return ans
```

### 🐍 Python 3: Python Solution using DP — [`Solution3470_PermutationsIv_Approach3.py`](./Solution3470_PermutationsIv_Approach3.py)

```python
from functools import lru_cache
class Solution3470_PermutationsIv_Approach3:
    def permute(self, n: int, k: int) -> List[int]:
        @lru_cache(maxsize=None)
        def dp(o: int, e: int, p: int) -> int:
            if o == 0 and e == 0:
                return 1
            if p:
                if o == 0:
                    return 0
                return o * dp(o - 1, e, 0)
            if e == 0:
                return 0
            return e * dp(o, e - 1, 1)
        oddCount = (n + 1) // 2
        evenCount = n // 2
        tot = 0
        for x in range(1, n + 1):
            if x & 1:
                tot += dp(oddCount - 1, evenCount, 0)
            else:
                tot += dp(oddCount, evenCount - 1, 1)
        if k > tot:
            return []
        nums = list(range(1, n + 1))
        ans = []
        o = oddCount
        e = evenCount
        for i in range(n):
            for j in range(len(nums)):
                x = nums[j]
                if i and (x & 1) == (ans[-1] & 1):
                    continue
                ways = dp(o - 1, e, 0) if (x & 1) else dp(o, e - 1, 1)
                if k > ways:
                    k -= ways
                else:
                    ans.append(x)
                    nums.pop(j)
                    if x & 1:
                        o -= 1
                    else:
                        e -= 1
                    break
        return ans
```

[← Back to Dynamic Programming](../../README.md)

# 🧩 #1434 — Number of Ways to Wear Different Hats to Each Other (Python)

## 📖 Problem Statement

There are `n` people and `40` types of hats labeled from `1` to `40`.

Given a 2D integer array `hats`, where `hats[i]` is a list of all hats preferred by the `i^th` person.

Return the number of ways that `n` people can wear **different** hats from each other.

Since the answer may be too large, return it modulo `10^9 + 7`.

**Example 1:**
    
    
    **Input:** hats = [[3,4],[4,5],[5]]
    **Output:** 1
    **Explanation:** There is only one way to choose hats given the conditions. 
    First person chooses hat 3, Second person chooses hat 4 and last one hat 5.
    

**Example 2:**
    
    
    **Input:** hats = [[3,5,1],[3,5]]
    **Output:** 4
    **Explanation:** There are 4 ways to choose hats:
    (3,5), (5,3), (1,3) and (1,5)
    

**Example 3:**
    
    
    **Input:** hats = [[1,2,3,4],[1,2,3,4],[1,2,3,4],[1,2,3,4]]
    **Output:** 24
    **Explanation:** Each person can choose hats labeled from 1 to 4.
    Number of Permutations of (1,2,3,4) = 24.
    

**Constraints:**

  * `n == hats.length`
  * `1 <= n <= 10`
  * `1 <= hats[i].length <= 40`
  * `1 <= hats[i][j] <= 40`
  * `hats[i]` contains a list of **unique** integers.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach1_test.py`](../../../../../../test/python/dp/lc_1434_number_of_ways_to_wear_different_hats_to_each_other/Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach1_test.py) · [`Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach2_test.py`](../../../../../../test/python/dp/lc_1434_number_of_ways_to_wear_different_hats_to_each_other/Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach2_test.py) · [`Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach3_test.py`](../../../../../../test/python/dp/lc_1434_number_of_ways_to_wear_different_hats_to_each_other/Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach1.py`](./Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach1.py)

```python
class Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach1:
    def numberWays(self, hats: List[List[int]]) -> int:
        @cache
        def dp(hat, mask):
            if mask == done:
                return 1

            if hat > 40:
                return 0

            ans = dp(hat + 1, mask)

            for person in hats_to_people[hat]:
                if mask & (1 << person) == 0:
                    ans = (ans + dp(hat + 1, mask | (1 << person))) % MOD

            return ans

        hats_to_people = defaultdict(list)
        for i in range(len(hats)):
            for hat in hats[i]:
                hats_to_people[hat].append(i)

        n = len(hats)
        MOD = 10 ** 9 + 7
        done = 2 ** n - 1
        return dp(1, 0)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach2.py`](./Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach2.py)

```python
class Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach2:
    def numberWays(self, hats: List[List[int]]) -> int:        
        hats_to_people = defaultdict(list)
        for i in range(len(hats)):
            for hat in hats[i]:
                hats_to_people[hat].append(i)

        n = len(hats)
        MOD = 10 ** 9 + 7
        done = 2 ** n - 1

        dp = [[0] * (done + 1) for _ in range(42)]
        for i in range(len(dp)):
            dp[i][done] = 1

        for mask in range(done, -1, -1):
            for hat in range(40, 0, -1):
                ans = dp[hat + 1][mask]
                for person in hats_to_people[hat]:
                    if mask & (1 << person) == 0:
                        ans = (ans + dp[hat + 1][mask | (1 << person)]) % MOD

                dp[hat][mask] = ans

        return dp[1][0]
```

### 🐍 Python 3: Number of Ways to Wear Different Hats to Each Other-Bitmask DP & Combinatorial Assignment Optimized. — [`Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach3.py`](./Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-wear-different-hats-to-each-other/solutions/7975218/)_

```python
import numpy as np

class Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach3:
    def numberWays(self, hats: List[List[int]]) -> int:
        n = len(hats)
        MOD = 10**9 + 7

        # 1. Map Hats to People
        hat_to_people = [[] for _ in range(41)]
        for i, h_list in enumerate(hats):
            for h in h_list:
                hat_to_people[h].append(i)

        # 2. Initialize the State Field (Uint64 for speed and overflow safety)
        dp = np.zeros(1 << n, dtype=np.uint64)
        dp[0] = 1

        # 3. The Tensor-Shift Propagation
        for h in range(1, 41):
            people_who_like_h = hat_to_people[h]
            if not people_who_like_h:
                continue

            # We must work on a copy to ensure 'one hat per person' in this step
            # This is the "Temporal Slice" of our state space
            new_updates = np.zeros_like(dp)

            for person_id in people_who_like_h:
                person_bit = 1 << person_id

                # VECTORIZED MASKING: 
                # Find all states where this person IS NOT yet wearing a hat
                # (~arange & person_bit) would be slow, so we use a slice or a boolean mask
                mask = (np.arange(1 << n) & person_bit) == 0

                # SHIFTED ADDITION:
                # All valid states 'mask' transition to 'mask | person_bit'
                # This is a bulk update of the entire field
                indices_to_update = np.where(mask)[0]
                target_indices = indices_to_update | person_bit

                new_updates[target_indices] += dp[indices_to_update]

            # Merge the updates back into the main field
            dp = (dp + new_updates) % MOD

        return int(dp[(1 << n) - 1])
```

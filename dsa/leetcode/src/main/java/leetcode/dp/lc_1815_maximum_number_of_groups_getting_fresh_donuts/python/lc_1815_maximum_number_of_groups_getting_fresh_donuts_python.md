[← Back to Dynamic Programming](../../README.md)

# 🧩 #1815 — Maximum Number of Groups Getting Fresh Donuts (Python)

## 📖 Problem Statement

There is a donuts shop that bakes donuts in batches of `batchSize`. They have a rule where they must serve **all** of the donuts of a batch before serving any donuts of the next batch. You are given an integer `batchSize` and an integer array `groups`, where `groups[i]` denotes that there is a group of `groups[i]` customers that will visit the shop. Each customer will get exactly one donut.

When a group visits the shop, all customers of the group must be served before serving any of the following groups. A group will be happy if they all get fresh donuts. That is, the first customer of the group does not receive a donut that was left over from the previous group.

You can freely rearrange the ordering of the groups. Return _the**maximum** possible number of happy groups after rearranging the groups._

**Example 1:**
    
    
    **Input:** batchSize = 3, groups = [1,2,3,4,5,6]
    **Output:** 4
    **Explanation:** You can arrange the groups as [6,2,4,5,1,3]. Then the 1^st, 2^nd, 4^th, and 6^th groups will be happy.
    

**Example 2:**
    
    
    **Input:** batchSize = 4, groups = [1,3,2,5,2,2,1,6]
    **Output:** 4
    

**Constraints:**

  * `1 <= batchSize <= 9`
  * `1 <= groups.length <= 30`
  * `1 <= groups[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1815_MaximumNumberOfGroupsGettingFreshDonuts_Approach1_test.py`](../../../../../../test/python/dp/lc_1815_maximum_number_of_groups_getting_fresh_donuts/Solution1815_MaximumNumberOfGroupsGettingFreshDonuts_Approach1_test.py) · [`Solution1815_MaximumNumberOfGroupsGettingFreshDonuts_Approach2_test.py`](../../../../../../test/python/dp/lc_1815_maximum_number_of_groups_getting_fresh_donuts/Solution1815_MaximumNumberOfGroupsGettingFreshDonuts_Approach2_test.py) · [`Solution1815_MaximumNumberOfGroupsGettingFreshDonuts_Approach3_test.py`](../../../../../../test/python/dp/lc_1815_maximum_number_of_groups_getting_fresh_donuts/Solution1815_MaximumNumberOfGroupsGettingFreshDonuts_Approach3_test.py)

### 🐍 Python 1: Maximum Number of Groups Getting Fresh Donuts: Geometric Contraction & MAP Inference — [`Solution1815_MaximumNumberOfGroupsGettingFreshDonuts_Approach1.py`](./Solution1815_MaximumNumberOfGroupsGettingFreshDonuts_Approach1.py)

#### 📝 Explanation

**The Core Insight: Aggregation vs. Differentiation**

If we treat each group as a unique entity **(Differentiation)**, we face a factorial complexity $O(N!)$, which is computationally impossible. Instead, we use **Integration (Aggregation)** to collapse the identity of the groups into their remainders modulo `batchSize`.

1. **Identity Privacy**: We don't care if a group has 10 or 19 people if the `batchSize` is 9. Both are "integrated" into the remainder $r=1$.
2. **State Reduction**: This reduces our problem from $N$ groups to at most $B-1$ types of groups, creating a much smaller, manageable state space.

**The Strategy: Del Pezzo Contractions**

In algebraic geometry, we simplify complex surfaces (like Del Pezzo surfaces) by "contracting" curves. We apply a similar logic here:
- **Zero-Remainder Groups**: These are the "base plane." They are happy by default.
- **Complementary Pairs**: Groups with remainders $r$ and $B-r$ are "exceptional curves" that we can contract together. Pairing them immediately yields a happy group and returns our "surface" to a flat state (0 leftovers) for the next group.

After these greedy contractions, we perform **MAP (Maximum A Posteriori)** Inference—finding the single best sequence of the remaining remainders using a memoized Viterbi-style search.

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-groups-getting-fresh-donuts/solutions/8132046/)_

```python
from functools import lru_cache

class Solution1815_MaximumNumberOfGroupsGettingFreshDonuts_Approach1:
    def maxHappyGroups(self, batchSize: int, groups: List[int]) -> int:
        # 1. Reduction to the Modulo Manifold
        counts = [0] * batchSize
        happy_count = 0
        for g in groups:
            rem = g % batchSize
            if rem == 0:
                happy_count += 1
            else:
                counts[rem] += 1

        # 2. Greedy Contractions (The "Exceptional Curves" Pairing)
        # Pairs that sum to batchSize immediately yield 1 happy group
        for i in range(1, (batchSize // 2) + 1):
            if i == batchSize - i: # Self-pairing (e.g., 2+2=4)
                pair_count = counts[i] // 2
                happy_count += pair_count
                counts[i] %= 2
            else:
                pair_count = min(counts[i], counts[batchSize - i])
                happy_count += pair_count
                counts[i] -= pair_count
                counts[batchSize - i] -= pair_count

        # 3. MAP Inference on the remaining State Vector
        # The state is a tuple of remaining counts for each remainder 1..B-1
        state_vector = tuple(counts[1:])

        @lru_cache(None)
        def viterbi_search(current_counts, leftover):
            if sum(current_counts) == 0:
                return 0

            res = 0
            # Try taking one group of remainder 'r'
            for i, count in enumerate(current_counts):
                if count > 0:
                    rem = i + 1
                    # New counts after "consuming" this group
                    next_counts = list(current_counts)
                    next_counts[i] -= 1

                    # If leftovers were 0, this group is happy (+1)
                    is_happy = 1 if leftover == 0 else 0
                    new_leftover = (leftover + rem) % batchSize

                    res = max(res, is_happy + viterbi_search(tuple(next_counts), new_leftover))
            return res

        return happy_count + viterbi_search(state_vector, 0)
```

### 🐍 Python 2: Maximizing Happy Customer Groups via Batch Scheduling — [`Solution1815_MaximumNumberOfGroupsGettingFreshDonuts_Approach2.py`](./Solution1815_MaximumNumberOfGroupsGettingFreshDonuts_Approach2.py)

#### 📝 Explanation

**Intuition**

We want to maximize the number of groups that receive fresh donuts, meaning their order starts with a new batch. If the number of leftover donuts (modulo `batchSize`) is `0` before a group arrives, the group is happy. We can use modulo arithmetic to group and optimize the serving order. Some greedy pre-processing and then a recursive + memoized search gives us the solution.

**Approach**

1. Count the number of groups by the remainder of their size modulo `batchSize`.
2. Every group with a remainder of 0 is automatically happy.
3. Try to pair remainders that complement each other (i.e., `i` and `batchSize - i`) to form complete batches and increase happy groups.
4. For the remaining unpaired groups, use DFS with memoization (`@lru_cache`) to simulate serving orders and maximize the number of happy groups.
5. If the leftover donuts before a group is 0, that group is happy.
6. Use recursion to explore all valid serving orders and track the best result.

**Complexity**

- **Time complexity:**
  $O((n+batchSize) \cdot batchSize^k)$ where `k` is `batchSize - 1` (number of possible non-zero remainders). Due to memoization and pruning, the actual number of states is manageable.

- **Space complexity:**
  $O(batchSize^k)$ for the memoization cache, where `k` is the number of unique non-zero remainders.

> **Note** : Due to the problem constraints,`batchSize`≤ 9, so this approach is efficient in practice.

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-groups-getting-fresh-donuts/solutions/6638951/)_

```python
from functools import lru_cache
from collections import Counter

class Solution1815_MaximumNumberOfGroupsGettingFreshDonuts_Approach2:
    def maxHappyGroups(self, batchSize: int, groups: List[int]) -> int:
        # Step 1: Count how many groups give each remainder
        remainder_counts = [0] * batchSize
        for g in groups:
            remainder_counts[g % batchSize] += 1

        happy = remainder_counts[0]  # groups that perfectly match batchSize

        # Step 2: Try to pair complementary remainders
        for i in range(1, (batchSize + 1) // 2):
            if i != batchSize - i:
                match = min(remainder_counts[i], remainder_counts[batchSize - i])
                happy += match
                remainder_counts[i] -= match
                remainder_counts[batchSize - i] -= match
            else:
                # Middle remainder (like 3 in batchSize 6): pair within itself
                match = remainder_counts[i] // 2
                happy += match
                remainder_counts[i] -= match * 2

        # Now we solve the remaining with DFS
        @lru_cache(None)
        def dfs(state, leftover):
            best = 0
            for r in range(1, batchSize):
                if state[r] == 0:
                    continue
                new_state = list(state)
                new_state[r] -= 1
                next_leftover = (leftover + r) % batchSize
                score = dfs(tuple(new_state), next_leftover)
                if leftover == 0:
                    score += 1
                best = max(best, score)
            return best

        return happy + dfs(tuple(remainder_counts), 0)
```

### 🐍 Python 3: 1815. Maximum Number of Groups Getting Fresh Donuts — [`Solution1815_MaximumNumberOfGroupsGettingFreshDonuts_Approach3.py`](./Solution1815_MaximumNumberOfGroupsGettingFreshDonuts_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-groups-getting-fresh-donuts/solutions/6282949/)_

```python
from functools import lru_cache

class Solution1815_MaximumNumberOfGroupsGettingFreshDonuts_Approach3:
    def maxHappyGroups(self, B, groups):
        full_sets = 0
        remainder_counts = [0] * B

        for group in groups:
            remainder = group % B
            if remainder == 0:
                full_sets += 1
            else:
                remainder_counts[remainder] += 1

        for i in range(1, B):
            complement = B - i
            if i < complement:
                matched_pairs = min(remainder_counts[i], remainder_counts[complement])
                full_sets += matched_pairs
                remainder_counts[i] -= matched_pairs
                remainder_counts[complement] -= matched_pairs
            elif i == complement:
                full_sets += remainder_counts[i] // 2
                remainder_counts[i] %= 2

        if sum(remainder_counts) == 0:
            return full_sets

        @lru_cache(None)
        def find_max(state, remaining):
            if not any(state):
                return 0

            best = 0
            for i in range(B):
                if state[i] > 0:
                    new_state = list(state)
                    new_state[i] -= 1
                    penalty = 1 if remaining == 0 else 0
                    next_remaining = (remaining - i) % B
                    best = max(best, find_max(tuple(new_state), next_remaining) + penalty)
            return best

        return full_sets + max(find_max(tuple(remainder_counts), i) for i in range(B))
```

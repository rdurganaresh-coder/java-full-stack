[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2551 — Put Marbles in Bags (Python)

## 📖 Problem Statement

You have `k` bags. You are given a **0-indexed** integer array `weights` where `weights[i]` is the weight of the `i^th` marble. You are also given the integer `k.`

Divide the marbles into the `k` bags according to the following rules:

  * No bag is empty.
  * If the `i^th` marble and `j^th` marble are in a bag, then all marbles with an index between the `i^th` and `j^th` indices should also be in that same bag.
  * If a bag consists of all the marbles with an index from `i` to `j` inclusively, then the cost of the bag is `weights[i] + weights[j]`.



The **score** after distributing the marbles is the sum of the costs of all the `k` bags.

Return _the**difference** between the **maximum** and **minimum** scores among marble distributions_.

**Example 1:**
    
    
    **Input:** weights = [1,3,5,1], k = 2
    **Output:** 4
    **Explanation:** 
    The distribution [1],[3,5,1] results in the minimal score of (1+1) + (3+1) = 6. 
    The distribution [1,3],[5,1], results in the maximal score of (1+3) + (5+1) = 10. 
    Thus, we return their difference 10 - 6 = 4.
    

**Example 2:**
    
    
    **Input:** weights = [1, 3], k = 2
    **Output:** 0
    **Explanation:** The only distribution possible is [1],[3]. 
    Since both the maximal and minimal score are the same, we return 0.
    

**Constraints:**

  * `1 <= k <= weights.length <= 10^5`
  * `1 <= weights[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2551_PutMarblesInBags_Approach1_test.py`](../../../../../../test/python/heaps/lc_2551_put_marbles_in_bags/Solution2551_PutMarblesInBags_Approach1_test.py) · [`Solution2551_PutMarblesInBags_Approach2_test.py`](../../../../../../test/python/heaps/lc_2551_put_marbles_in_bags/Solution2551_PutMarblesInBags_Approach2_test.py) · [`Solution2551_PutMarblesInBags_Approach3_test.py`](../../../../../../test/python/heaps/lc_2551_put_marbles_in_bags/Solution2551_PutMarblesInBags_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2551_PutMarblesInBags_Approach1.py`](./Solution2551_PutMarblesInBags_Approach1.py)

```python
class Solution2551_PutMarblesInBags_Approach1:
    def putMarbles(self, weights: List[int], k: int) -> int:
        # We collect and sort the value of all n - 1 pairs.
        n = len(weights)
        pairWeights = [weights[i] + weights[i + 1] for i in range(n - 1)]

        # Since python's sort function sorts the whole list, we don't limit it to the first n-1 elements here.
        pairWeights.sort()

        # Get the difference between the largest k - 1 values and the smallest k - 1 values.
        answer = 0
        for i in range(k - 1):
            answer += pairWeights[n - 2 - i] - pairWeights[i]

        return answer
```

### 🐍 Python 2: ✔️ Easy | Sorting | Python | C++ | Java | JS |C# |Go |Rust |Swift |Kotlin |Ruby |PHP |Scala |Dart... — [`Solution2551_PutMarblesInBags_Approach2.py`](./Solution2551_PutMarblesInBags_Approach2.py)

#### 📝 Explanation

**SUPPORT BY UPVOTING THE POST ⬆️**

**Intuition**

The key insight is to understand what happens when we divide the marbles into different bags. When we split the array between indices `i` and `i+1`, we create a boundary where `weights[i]` and `weights[i+1]` will be at the ends of their respective bags, contributing to the cost.
For k bags, we need `(k-1)` cutting points. To maximize the score, we want to cut at positions that result in the highest boundary costs, and to minimize the score, we want to cut at positions with the lowest boundary costs.

**Approach**

1. First, handle the edge case where `k=1` (only one possible distribution).
2. For each potential cutting point between adjacent elements, calculate the pair sum `(weights[i] + weights[i+1])`.
3. Sort these pair sums.
4. For minimum score: use the `(k-1)` smallest pair sums.
5. For maximum score: use the `(k-1)` largest pair sums.
6. Return their difference.

**Complexity**

- Time complexity: `O(n log n)`

- Space complexity: `O(n)`

_Explanation source: [original post](https://leetcode.com/problems/put-marbles-in-bags/solutions/6598045/)_

```python
class Solution2551_PutMarblesInBags_Approach2:
    def putMarbles(self, weights: List[int], k: int) -> int:
        if k == 1:
            return 0

        pair_sums = []
        for i in range(len(weights) - 1):
            pair_sums.append(weights[i] + weights[i + 1])

        pair_sums.sort()

        min_score = sum(pair_sums[:k-1])
        max_score = sum(pair_sums[-(k-1):])

        return max_score - min_score
```

### 🐍 Python 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2551_PutMarblesInBags_Approach3.py`](./Solution2551_PutMarblesInBags_Approach3.py)

#### 📝 Explanation

----

----

**Intuition**

The problem involves **dividing an array into k parts** while minimizing and maximizing the sum of adjacent weights. By considering **adjacent pairs' sums**, we can sort them to compute the **minimum and maximum** possible partition sums efficiently.

---

**Approach**

1. Compute the **adjacent sums** of weights and store them in a list.
2. **Sort the list in ascending order** to obtain the **minimum partition sum**.
3. **Sort the list in descending order** to obtain the **maximum partition sum**.
4. The **difference between the maximum and minimum sums** gives the final answer.

---

**Complexity**

- **Time Complexity:**
  - Sorting takes **O(n log n)**.
  - Other operations take **O(n)**.
  - **Overall: O(n log n)**.

- **Space Complexity:**
  - We use an extra list of size **O(n)** for storing adjacent sums.
  - **Overall: O(n)**.

---

**Code Implementations**

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/put-marbles-in-bags/solutions/6598915/)_

```python
from typing import List

class Solution2551_PutMarblesInBags_Approach3:
    def putMarbles(self, weights: List[int], k: int) -> int:
        splits = [weights[i] + weights[i + 1] for i in range(len(weights) - 1)]

        # Min Partition Sum
        splits.sort()
        minSplit = sum(splits[:k - 1])

        # Max Partition Sum
        maxSplit = sum(splits[-(k - 1):])

        return maxSplit - minSplit
```

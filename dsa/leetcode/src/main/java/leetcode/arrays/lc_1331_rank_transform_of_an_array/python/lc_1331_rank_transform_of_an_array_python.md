[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1331 — Rank Transform of an Array (Python)

## 📖 Problem Statement

Given an array of integers `arr`, replace each element with its rank.

The rank represents how large the element is. The rank has the following rules:

  * Rank is an integer starting from 1.
  * The larger the element, the larger the rank. If two elements are equal, their rank must be the same.
  * Rank should be as small as possible.



**Example 1:**
    
    
    **Input:** arr = [40,10,20,30]
    **Output:** [4,1,2,3]
    **Explanation** : 40 is the largest element. 10 is the smallest. 20 is the second smallest. 30 is the third smallest.

**Example 2:**
    
    
    **Input:** arr = [100,100,100]
    **Output:** [1,1,1]
    **Explanation** : Same elements share the same rank.
    

**Example 3:**
    
    
    **Input:** arr = [37,12,28,9,100,56,80,5,12]
    **Output:** [5,3,4,2,8,6,7,1,3]
    

**Constraints:**

  * `0 <= arr.length <= 10^5`
  * `-10^9 <= arr[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1331_RankTransformOfAnArray_Approach1_test.py`](../../../../../../test/python/arrays/lc_1331_rank_transform_of_an_array/Solution1331_RankTransformOfAnArray_Approach1_test.py) · [`Solution1331_RankTransformOfAnArray_Approach2_test.py`](../../../../../../test/python/arrays/lc_1331_rank_transform_of_an_array/Solution1331_RankTransformOfAnArray_Approach2_test.py) · [`Solution1331_RankTransformOfAnArray_Approach3_test.py`](../../../../../../test/python/arrays/lc_1331_rank_transform_of_an_array/Solution1331_RankTransformOfAnArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1331_RankTransformOfAnArray_Approach1.py`](./Solution1331_RankTransformOfAnArray_Approach1.py)

```python
class Solution1331_RankTransformOfAnArray_Approach1:
    def arrayRankTransform(self, arr: List[int]) -> List[int]:
        # Store the rank for each number in arr
        num_to_rank = {}
        sorted_arr = sorted(arr)
        rank = 1
        for i in range(len(sorted_arr)):
            if i > 0 and sorted_arr[i] > sorted_arr[i - 1]:
                rank += 1
            num_to_rank[sorted_arr[i]] = rank
        for i in range(len(arr)):
            arr[i] = num_to_rank[arr[i]]
        return arr
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1331_RankTransformOfAnArray_Approach2.py`](./Solution1331_RankTransformOfAnArray_Approach2.py)

```python
class Solution1331_RankTransformOfAnArray_Approach2:
    def arrayRankTransform(self, arr: List[int]) -> List[int]:
        # Store the rank for each number in arr
        num_to_rank = {}
        # Deduplicate and sort arr
        nums = sorted(set(arr))
        rank = 1
        for num in nums:
            num_to_rank[num] = rank
            rank += 1
        for i in range(len(arr)):
            arr[i] = num_to_rank[arr[i]]
        return arr
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1331_RankTransformOfAnArray_Approach3.py`](./Solution1331_RankTransformOfAnArray_Approach3.py)

```python
class Solution1331_RankTransformOfAnArray_Approach3:
    def arrayRankTransform(self, arr: List[int]) -> List[int]:
        # Store the rank for each number in arr
        num_to_indices = {k: [] for k in sorted(set(arr))}

        for i, num in enumerate(arr):
            num_to_indices[num].append(i)

        rank = 1
        for num in num_to_indices.keys():
            for index in num_to_indices[num]:
                arr[index] = rank
            rank += 1

        return arr
```

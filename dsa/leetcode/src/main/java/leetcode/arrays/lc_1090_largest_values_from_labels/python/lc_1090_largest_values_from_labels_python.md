[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1090 — Largest Values From Labels (Python)

## 📖 Problem Statement

You are given `n` item's value and label as two integer arrays `values` and `labels`. You are also given two integers `numWanted` and `useLimit`.

Your task is to find a subset of items with the **maximum sum** of their values such that:

  * The number of items is **at most** `numWanted`.
  * The number of items with the same label is **at most** `useLimit`.



Return the maximum sum.

**Example 1:**

**Input:** values = [5,4,3,2,1], labels = [1,1,2,2,3], numWanted = 3, useLimit = 1

**Output:** 9

**Explanation:**

The subset chosen is the first, third, and fifth items with the sum of values 5 + 3 + 1.

**Example 2:**

**Input:** values = [5,4,3,2,1], labels = [1,3,3,3,2], numWanted = 3, useLimit = 2

**Output:** 12

**Explanation:**

The subset chosen is the first, second, and third items with the sum of values 5 + 4 + 3.

**Example 3:**

**Input:** values = [9,8,8,7,6], labels = [0,0,0,1,1], numWanted = 3, useLimit = 1

**Output:** 16

**Explanation:**

The subset chosen is the first and fourth items with the sum of values 9 + 7.

**Constraints:**

  * `n == values.length == labels.length`
  * `1 <= n <= 2 * 10^4`
  * `0 <= values[i], labels[i] <= 2 * 10^4`
  * `1 <= numWanted, useLimit <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1090_LargestValuesFromLabels_Approach1_test.py`](../../../../../../test/python/arrays/lc_1090_largest_values_from_labels/Solution1090_LargestValuesFromLabels_Approach1_test.py) · [`Solution1090_LargestValuesFromLabels_Approach2_test.py`](../../../../../../test/python/arrays/lc_1090_largest_values_from_labels/Solution1090_LargestValuesFromLabels_Approach2_test.py)

### 🐍 Python 1: Python solution || Using Priority Queue — [`Solution1090_LargestValuesFromLabels_Approach1.py`](./Solution1090_LargestValuesFromLabels_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
Using heaps, get the maximum element from the values array. Keep track of frequency of label in a map.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/largest-values-from-labels/solutions/6383592/)_

```python
class Solution1090_LargestValuesFromLabels_Approach1:
    def largestValsFromLabels(self, values: List[int], labels: List[int], numWanted: int, useLimit: int) -> int:
        maxi=[(-values[0],-labels[0])]
        heapq.heapify(maxi)
        for i in range(1,len(values)):
            heapq.heappush(maxi,(-values[i],-labels[i]))
        maps={}
        lim=useLimit
        ans=0
        while numWanted!=0:
            if maxi==[]:
                return ans
            val,lab=heapq.heappop(maxi)
            if -lab in maps and maps[-lab]<lim:
                maps[-lab]+=1
                ans+=(-val)  
                numWanted-=1
            elif -lab not in maps:
                maps[-lab]=1
                ans+=(-val)
                numWanted-=1
        return ans
```

### 🐍 Python 2: python3 — [`Solution1090_LargestValuesFromLabels_Approach2.py`](./Solution1090_LargestValuesFromLabels_Approach2.py)

```python
class Solution1090_LargestValuesFromLabels_Approach2:
    def largestValsFromLabels(self, values: List[int], labels: List[int], numWanted: int, useLimit: int) -> int:
        n = len(values)
        pairs = [(values[i], labels[i]) for i in range(n)]
        pairs.sort(key=lambda x: x[0], reverse=True)
        res = 0
        freq = {}
        for value, label in pairs:
            if numWanted == 0:
                break
            if label not in freq or freq[label] < useLimit:
                res += value
                freq[label] = freq.get(label, 0) + 1
                numWanted -= 1
        return res
```

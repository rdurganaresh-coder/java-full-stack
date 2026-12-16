[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #3572 — Maximize Y‑Sum by Picking a Triplet of Distinct X‑Values (Python)

## 📖 Problem Statement

You are given two integer arrays `x` and `y`, each of length `n`. You must choose three **distinct** indices `i`, `j`, and `k` such that:

  * `x[i] != x[j]`
  * `x[j] != x[k]`
  * `x[k] != x[i]`



Your goal is to **maximize** the value of `y[i] + y[j] + y[k]` under these conditions. Return the **maximum** possible sum that can be obtained by choosing such a triplet of indices.

If no such triplet exists, return -1.

**Example 1:**

**Input:** x = [1,2,1,3,2], y = [5,3,4,6,2]

**Output:** 14

**Explanation:**

  * Choose `i = 0` (`x[i] = 1`, `y[i] = 5`), `j = 1` (`x[j] = 2`, `y[j] = 3`), `k = 3` (`x[k] = 3`, `y[k] = 6`).
  * All three values chosen from `x` are distinct. `5 + 3 + 6 = 14` is the maximum we can obtain. Hence, the output is 14.



**Example 2:**

**Input:** x = [1,2,1,2], y = [4,5,6,7]

**Output:** -1

**Explanation:**

  * There are only two distinct values in `x`. Hence, the output is -1.



**Constraints:**

  * `n == x.length == y.length`
  * `3 <= n <= 10^5`
  * `1 <= x[i], y[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach1_test.py`](../../../../../../test/python/heaps/lc_3572_maximize_y_sum_by_picking_a_triplet_of_distinct_x_values/Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach1_test.py) · [`Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach2_test.py`](../../../../../../test/python/heaps/lc_3572_maximize_y_sum_by_picking_a_triplet_of_distinct_x_values/Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach2_test.py) · [`Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach3_test.py`](../../../../../../test/python/heaps/lc_3572_maximize_y_sum_by_picking_a_triplet_of_distinct_x_values/Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach3_test.py)

### 🐍 Python 1: Python3 ||  nlargest ||  T/S: 75% / 85% — [`Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach1.py`](./Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach1.py)

#### 📝 Explanation

[https://leetcode.com/problems/maximize-ysum-by-picking-a-triplet-of-distinct-xvalues/submissions/1656800013/](https://leetcode.com/problems/maximize-ysum-by-picking-a-triplet-of-distinct-xvalues/submissions/1656800013/)

I could be wrong, but I think that time complexity is *O*(*N* log *N*) and space complexity is *O*(*N*), in which *N* ~ `len(x)`.

_Explanation source: [original post](https://leetcode.com/problems/maximize-ysum-by-picking-a-triplet-of-distinct-xvalues/solutions/6820608/)_

```python
class Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach1:
    def maxSumDistinctTriplet(self, x: List[int], y: List[int]) -> int:

        d = defaultdict(int)

        for numX, numY in zip(x, y):
            d[numX] = max(d[numX], numY)

        if len(d.values()) < 3: return -1

        return sum(nlargest(3, d.values()))
```

### 🐍 Python 2: Easy code✅👍easy to understand 👍👍 in python 🌟 O(NlogN)  — [`Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach2.py`](./Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
explained in code
**Complexity**

- Time complexity:O(N log (N))
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximize-ysum-by-picking-a-triplet-of-distinct-xvalues/solutions/6820624/)_

```python
class Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach2:
    def maxSumDistinctTriplet(self, x: List[int], y: List[int]) -> int:
        d={} # taking a dictionary
        for i in x:
            d[i]=0 # taking all distinct x[i] at min values 
        n=len(x)
        for i in range(n):
            d[x[i]]=max(d[x[i]],y[i])
# take max values of y[i] at x[i]
        l=list(d.values()) 
# l is list of values in dictionary
        l.sort() 
# l is sorted to get maximum 3 values
# if l does not have required length return -1 
        if len(l)<3:
            return -1
# return sum of 3 max values
        return l[-1]+l[-2]+l[-3]
```

### 🐍 Python 3: my python solution  — [`Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach3.py`](./Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(NlogN)

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximize-ysum-by-picking-a-triplet-of-distinct-xvalues/solutions/6820964/)_

```python
class Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach3:
    def maxSumDistinctTriplet(self, x: List[int], y: List[int]) -> int:
        k = [(b, a) for a, b in zip(x, y)]
        k.sort()
        res = 0
        used = set()
        cnt = 0
        while cnt != 3 and len(k)>0:
            b, a = k.pop()
            if a not in used:
                res+=b
                used.add(a)
                cnt+=1

        return res if cnt == 3 else -1
```

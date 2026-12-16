[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2121 — Intervals Between Identical Elements (Python)

## 📖 Problem Statement

You are given a **0-indexed** array of `n` integers `arr`.

The **interval** between two elements in `arr` is defined as the **absolute difference** between their indices. More formally, the **interval** between `arr[i]` and `arr[j]` is `|i - j|`.

Return _an array_ `intervals` _of length_ `n` _where_ `intervals[i]` _is**the sum of intervals** between _`arr[i]`_and each element in_`arr` _with the same value as_`arr[i]`_._

**Note:** `|x|` is the absolute value of `x`.

**Example 1:**
    
    
    **Input:** arr = [2,1,3,1,2,3,3]
    **Output:** [4,2,7,2,4,4,5]
    **Explanation:**
    - Index 0: Another 2 is found at index 4. |0 - 4| = 4
    - Index 1: Another 1 is found at index 3. |1 - 3| = 2
    - Index 2: Two more 3s are found at indices 5 and 6. |2 - 5| + |2 - 6| = 7
    - Index 3: Another 1 is found at index 1. |3 - 1| = 2
    - Index 4: Another 2 is found at index 0. |4 - 0| = 4
    - Index 5: Two more 3s are found at indices 2 and 6. |5 - 2| + |5 - 6| = 4
    - Index 6: Two more 3s are found at indices 2 and 5. |6 - 2| + |6 - 5| = 5
    

**Example 2:**
    
    
    **Input:** arr = [10,5,10,10]
    **Output:** [5,0,3,4]
    **Explanation:**
    - Index 0: Two more 10s are found at indices 2 and 3. |0 - 2| + |0 - 3| = 5
    - Index 1: There is only one 5 in the array, so its sum of intervals to identical elements is 0.
    - Index 2: Two more 10s are found at indices 0 and 3. |2 - 0| + |2 - 3| = 3
    - Index 3: Two more 10s are found at indices 0 and 2. |3 - 0| + |3 - 2| = 4
    

**Constraints:**

  * `n == arr.length`
  * `1 <= n <= 10^5`
  * `1 <= arr[i] <= 10^5`



**Note:** This question is the same as [ 2615: Sum of Distances.](https://leetcode.com/problems/sum-of-distances/description/)

---

## 🐍 Python Solutions

**Python tests:** [`Solution2121_IntervalsBetweenIdenticalElements_Approach1_test.py`](../../../../../../test/python/arrays/lc_2121_intervals_between_identical_elements/Solution2121_IntervalsBetweenIdenticalElements_Approach1_test.py) · [`Solution2121_IntervalsBetweenIdenticalElements_Approach2_test.py`](../../../../../../test/python/arrays/lc_2121_intervals_between_identical_elements/Solution2121_IntervalsBetweenIdenticalElements_Approach2_test.py)

### 🐍 Python 1: [ Kotlin | Java | C++ | Python ] Simple Hash Map solution, detailed explanation, beats 100% 🚀 — [`Solution2121_IntervalsBetweenIdenticalElements_Approach1.py`](./Solution2121_IntervalsBetweenIdenticalElements_Approach1.py)

#### 📝 Explanation

**Intuition**

Indices sharing the same value form an independent sub-problem: for each group we need $\sum_{k \ne p} |i_p - i_k|$ at every position $p$. Since the indices are naturally collected in ascending order, absolute values disappear and the expression becomes a linear function of the prefix sum. That lets us sweep through each group once with a running value instead of recomputing $O(n^2)$ pairwise distances.

**Approach**

Group indices by their value using a hash map. For each group of sorted indices $i_0 < i_1 < \dots < i_{n-1}$:

$$\text{arr}[i_p] = \sum_{k<p}(i_p - i_k) + \sum_{k>p}(i_k - i_p) = (2p - n)\,i_p \;-\; 2\!\!\sum_{k<p} i_k \;+\; S$$

where $S$ is the sum of all indices in the group. Consecutive answers are related by the simple recurrence

$$\text{arr}[i_p] - \text{arr}[i_{p-1}] = (2p - n)\,(i_p - i_{p-1})$$

so one left-to-right pass updates the running total. A clever initialization — start `current = S` and treat `prev = 0` on the first iteration — folds the base case $\text{arr}[i_0] = S - n\,i_0$ into the same loop: `current += (i_0 - 0) * (0 - n)`. No special case needed.

Each original index is touched exactly twice (once to bucket it, once to write its answer), so the work is linear in `nums.length`.

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/intervals-between-identical-elements/solutions/8065339/)_

```python
class Solution2121_IntervalsBetweenIdenticalElements_Approach1:
    def processIndices(self, indices: List[int], ans: List[int]) -> None:
        current = sum(indices)
        prev = 0
        n = len(indices)
        for i in range(n):
            current += (indices[i] - prev) * (2 * i - n)
            ans[indices[i]] = current
            prev = indices[i]

    def getDistances(self, nums: List[int]) -> List[int]:
        dict = {}
        for i, num in enumerate(nums):
            dict.setdefault(num, []).append(i)
        ans = [0] * len(nums)
        for indices in dict.values():
            self.processIndices(indices, ans)
        return ans
```

### 🐍 Python 2: [Python3] Index Lookup + Prefix Sum — [`Solution2121_IntervalsBetweenIdenticalElements_Approach2.py`](./Solution2121_IntervalsBetweenIdenticalElements_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem statement is not super clear, so let's rephrase: Given an array $arr$, generate an array $intervals$ where each element $intervals[i]$ is the **sum of intervals from index $i$ to every index $j$** where $arr[i] = arr[j]$. The interval between two indices $i$ and $j$ is their absolute difference $|i-j|$.

What then do we need to generate $intervals$? For a given index $i$, this problem is clear:

- Find all other indices $j$ where $arr[i] = arr[j]$.
- Sum up all $|i-j|$, and store the result in $intervals[i]$.

If we were to naïvely perform this computation for all possible indices $[0, N)$, we end up with an $O(N^2)$ algorithm. This is not efficient enough and will lead to TLE.

**Approach**

To do better, first understand that **we can memoize the list of corresponding indices based on the value of $arr[i]$**. In other words, suppose that for some index $i=2$, the corresponding indices $j$ are ${1, 4, 5}$. By symmetry, this means that the mappings $i=1 \rightarrow j={2,4,5}$, $i=4 \rightarrow j={1,2,5}$, and $i=5 \rightarrow j={1,2,4}$ become immediately known. We do not need to query $nums$ at each of these indices; we only need to query **once** and store the result.

Once we have obtained a list of indices for each unique value in $arr$, we can compute the corresponding elements in $intervals$. To do this, suppose we have a sorted list of indices ${i_1, i_2, ..., i_k}$. **At some index $i_j$, we will know which indices (if any) are smaller than $i_j$ (i.e., ${i_1, i_2, ..., i_{j-1}}$), and which indices (if any) are larger than $i_j$ (i.e., ${i_{j+1}, i_{j+2}, ..., i_{k-1}, i_k}$)**. Thus, the sum of intervals becomes much easier to compute as we can get rid of the modulus:

$$\sum_{t=1}^k{|i_t-i_j|} \\
\,\,\,\,\,\,\,\,\,= |i_1-i_j| \,\,+ |i_2-i_j| \,\,+ ... + \,|i_{j-1}-i_j| \,\,+ |i_j-i_j| + |i_{j+1}-i_j| \,\,+ ... + \,|i_{k-1}-i_j| \,\,+ |i_k-i_j| \\
\,\,\,\,\,\,\,\,\,= (i_j-i_1) \,+ (i_j-i_2) \,+ ... + (i_j-i_{j-1}) \,+ \,\,\,\,\,\,\,\,0\,\,\,\,\,\,\,\, + (i_{j+1}-i_j) \,+ ... + (i_{k-1}-i_j) \,+ (i_k-i_j) \\
\,\,\,\,\,\,\,\,\,= (j-1) \cdot i_j - (i_1 + i_2 + ... + i_{j-1}) \,\,\,\,\,\,\,\,\,\,\,\,\,\,+ \,\,\,\,\,\,\,\,0\,\,\,\,\,\,\, + (i_{j+1}+...+i_{k-1}+i_k) - (k-j) \cdot i_j \\
\,\,\,\,\,\,\,\,\,= (j-1) \cdot i_j - \sum_{t=1}^{j-1}{i_t} \,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,\,+ \sum_{t=j+1}^k{i_t} - (k-j) \cdot i_j \\
\,\,\,\,\,\,\,\,\,= \sum_{t=j+1}^k{i_t} - \sum_{t=1}^{j-1}{i_t} + (2j-k-1) \cdot i_j$$

The two summations correspond to the **right half sum and left half sum of the sorted list of indices** respectively. By using a left and right variable to keep track of the left (prefix) and right (suffix) sums, we can compute the corresponding elements ${intervals[i_1], intervals[i_2], ..., intervals[i_k]}$ **in linear ($O(k)$) time, for all indices across all unique values in $arr$**, via the prefix sum method (subtract from suffix, add to prefix).

**Implementation**

**TC: $O(N)$**; each index $0 \le i < N$ is accessed twice (once in $arr$ and once in $intervals$).
**SC: $O(N)$**; each index $0 \le i < N$ is stored twice (once in $d$ and once in $intervals$).

---

_Explanation source: [original post](https://leetcode.com/problems/intervals-between-identical-elements/solutions/8070760/)_

```python
class Solution2121_IntervalsBetweenIdenticalElements_Approach2:
    def distance(self, arr: List[int]) -> List[int]:
        d = defaultdict(list)
        for i, num in enumerate(arr):
            d[num].append(i)
        intervals = [0] * len(arr)
        for idxs in d.values():
            k = len(idxs)
            l = 0          # prefix sum
            r = sum(idxs)  # suffix sum
            for j, idx in enumerate(idxs, start=1):
                r -= idx
                intervals[idx] = r - l + idx * (2 * j - k - 1)
                l += idx
        return intervals
```

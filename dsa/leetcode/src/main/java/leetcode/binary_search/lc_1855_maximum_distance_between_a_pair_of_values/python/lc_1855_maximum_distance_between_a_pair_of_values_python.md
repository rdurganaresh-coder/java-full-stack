[← Back to Binary Search](../../README.md)

# 🧩 #1855 — Maximum Distance Between a Pair of Values (Python)

## 📖 Problem Statement

You are given two **non-increasing 0-indexed** integer arrays `nums1`​​​​​​ and `nums2`​​​​​​.

A pair of indices `(i, j)`, where `0 <= i < nums1.length` and `0 <= j < nums2.length`, is **valid** if both `i <= j` and `nums1[i] <= nums2[j]`. The **distance** of the pair is `j - i`​​​​.

Return _the**maximum distance** of any **valid** pair _`(i, j)`_. If there are no valid pairs, return_`0`.

An array `arr` is **non-increasing** if `arr[i-1] >= arr[i]` for every `1 <= i < arr.length`.

**Example 1:**
    
    
    **Input:** nums1 = [55,30,5,4,2], nums2 = [100,20,10,10,5]
    **Output:** 2
    **Explanation:** The valid pairs are (0,0), (2,2), (2,3), (2,4), (3,3), (3,4), and (4,4).
    The maximum distance is 2 with pair (2,4).
    

**Example 2:**
    
    
    **Input:** nums1 = [2,2,2], nums2 = [10,10,1]
    **Output:** 1
    **Explanation:** The valid pairs are (0,0), (0,1), and (1,1).
    The maximum distance is 1 with pair (0,1).
    

**Example 3:**
    
    
    **Input:** nums1 = [30,29,19,5], nums2 = [25,25,25,25,25]
    **Output:** 2
    **Explanation:** The valid pairs are (2,2), (2,3), (2,4), (3,3), and (3,4).
    The maximum distance is 2 with pair (2,4).
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 10^5`
  * `1 <= nums1[i], nums2[j] <= 10^5`
  * Both `nums1` and `nums2` are **non-increasing**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1855_MaximumDistanceBetweenAPairOfValues_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1855_maximum_distance_between_a_pair_of_values/Solution1855_MaximumDistanceBetweenAPairOfValues_Approach1_test.py) · [`Solution1855_MaximumDistanceBetweenAPairOfValues_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1855_maximum_distance_between_a_pair_of_values/Solution1855_MaximumDistanceBetweenAPairOfValues_Approach2_test.py) · [`Solution1855_MaximumDistanceBetweenAPairOfValues_Approach3_test.py`](../../../../../../test/python/binary_search/lc_1855_maximum_distance_between_a_pair_of_values/Solution1855_MaximumDistanceBetweenAPairOfValues_Approach3_test.py)

### 🐍 Python 1: solved using two pointer | video solution available — [`Solution1855_MaximumDistanceBetweenAPairOfValues_Approach1.py`](./Solution1855_MaximumDistanceBetweenAPairOfValues_Approach1.py)

#### 📝 Explanation

**Intuition**

steps:
1. use two pointer one for nums1 and other for nums2
2. then check if it is a valid pair
3. if yes then we find distance and update answer and increase pointer of nums2 to maximize the distance
4. if not then we want a smaller element from nums1 so we increase i and then we want i<=jso we check if i>j then we make them equal

_Explanation source: [original post](https://leetcode.com/problems/maximum-distance-between-a-pair-of-values/solutions/7990029/)_

```python
class Solution1855_MaximumDistanceBetweenAPairOfValues_Approach1:
    def maxDistance(self, nums1: List[int], nums2: List[int]) -> int:
        i, j = 0, 0
        ans = 0

        while i < len(nums1) and j < len(nums2):
            if nums1[i] <= nums2[j]:
                ans = max(ans, j - i)
                j += 1
            else:
                i += 1
                if i > j:
                    j = i

        return ans
```

### 🐍 Python 2: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1855_MaximumDistanceBetweenAPairOfValues_Approach2.py`](./Solution1855_MaximumDistanceBetweenAPairOfValues_Approach2.py)

#### 📝 Explanation

**Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

1. Start with two pointers:

   * `i = 0`
   * `j = 0`

2. Traverse both arrays while both pointers are inside bounds.

3. If `i > j`, move `j` because valid pairs need `i <= j`.

4. If `nums1[i] <= nums2[j]`:

   * This is a valid pair
   * Update answer with `j - i`
   * Move `j` forward to try for a larger distance

5. Otherwise:

   * `nums1[i] > nums2[j]`
   * Current pair is invalid
   * Move `i` forward

6. Return the maximum distance found.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-distance-between-a-pair-of-values/solutions/7990293/)_

```python
class Solution1855_MaximumDistanceBetweenAPairOfValues_Approach2:
    def maxDistance(self, nums1: List[int], nums2: List[int]) -> int:
        i = 0
        j = 0
        ans = 0

        while i < len(nums1) and j < len(nums2):

            if i > j:
                j += 1
                continue

            if nums1[i] <= nums2[j]:
                ans = max(ans, j - i)
                j += 1
            else:
                i += 1

        return ans
```

### 🐍 Python 3: Mathematical Optimization: Manifold Compression via Finite Difference Sparsity 📉 — [`Solution1855_MaximumDistanceBetweenAPairOfValues_Approach3.py`](./Solution1855_MaximumDistanceBetweenAPairOfValues_Approach3.py)

#### 📝 Explanation

**The Numerical Bottleneck**

Standard solutions for monotonic pairs rely on two-pointer sweeps or nested binary searches. While $O(N)$, these methods are bottlenecked by **Scalar Execution**: the CPU must evaluate every single index, including long "plateaus" where the values don't change. This leads to high instruction counts and frequent branch mispredictions.

**The Sparse Support Rescue 💰**

We leverage the fact that $nums2$ is a step function. By applying a **Finite Difference Operator** $\Delta$, we collapse the dense array into a **Support Manifold** $\mathcal{S}$ consisting only of the transition points:

$$\Delta nums_i = nums_{i+1} - nums_i$$
$$\mathcal{S} = \{j \mid \Delta nums_j \neq 0\} \cup \{n-1\}$$

By performing our search on $\mathcal{S}$, we skip the redundant plateaus entirely.

**Why the NumPy Architecture is Fast 🏎️**

- **Instruction Level Parallelism (ILP)**: NumPy offloads the negation and search to C-compiled kernels. This allows the CPU to use **SIMD registers** to compare multiple values in a single clock cycle, rather than checking indices one-by-one in the Python VM.
- **Cache-Line Efficiency**: The `support_points` array is significantly smaller than the original input, meaning the core search happens entirely within the **L1 Cache**, eliminating the latency of hitting main memory.
- **Branchless Flow**: By using a vectorized approach, we eliminate the `if/else` logic of a two-pointer loop, which prevents **CPU Pipeline Stalls** caused by branch mispredictions on "staircase" data.

_Explanation source: [original post](https://leetcode.com/problems/maximum-distance-between-a-pair-of-values/solutions/7989507/)_

```python
import numpy as np

class Solution1855_MaximumDistanceBetweenAPairOfValues_Approach3:
    def maxDistance(self, nums1: List[int], nums2: List[int]) -> int:
        n1 = np.array(nums1)
        n2 = np.array(nums2)

        # 1. Finite Difference Operator
        # We find the indices where the value actually changes in nums2
        # This reduces the search manifold to only the 'step' points.
        diffs = np.diff(n2)
        change_indices = np.where(diffs != 0)[0]

        # Append the last index to complete the manifold
        support_points = np.append(change_indices, len(n2) - 1)

        # 2. Sparse Basis Search
        # Instead of searching the full n2, we search the sparse support manifold
        sparse_n2_neg = -n2[support_points]
        n1_neg = -n1

        # Vectorized search on the sparse manifold
        sparse_j_indices = np.searchsorted(sparse_n2_neg, n1_neg, side='right') - 1

        # Map back from sparse indices to the original coordinate manifold
        # If j_idx is -1 (no match), we handle it by filtering later
        valid_mask = sparse_j_indices >= 0
        j_coords = np.full(len(n1), -1)
        j_coords[valid_mask] = support_points[sparse_j_indices[valid_mask]]

        # 3. Maximum Shift Calculation
        i_coords = np.arange(len(n1))
        distances = j_coords - i_coords

        return int(np.max(distances, initial=0))
```

[← Back to Trees & Tries](../../README.md)

# 🧩 #1157 — Online Majority Element In Subarray (Python)

## 📖 Problem Statement

Design a data structure that efficiently finds the **majority element** of a given subarray.

The **majority element** of a subarray is an element that occurs `threshold` times or more in the subarray.

Implementing the `MajorityChecker` class:

  * `MajorityChecker(int[] arr)` Initializes the instance of the class with the given array `arr`.
  * `int query(int left, int right, int threshold)` returns the element in the subarray `arr[left...right]` that occurs at least `threshold` times, or `-1` if no such element exists.



**Example 1:**
    
    
    **Input**
    ["MajorityChecker", "query", "query", "query"]
    [[[1, 1, 2, 2, 1, 1]], [0, 5, 4], [0, 3, 3], [2, 3, 2]]
    **Output**
    [null, 1, -1, 2]
    
    **Explanation**
    MajorityChecker majorityChecker = new MajorityChecker([1, 1, 2, 2, 1, 1]);
    majorityChecker.query(0, 5, 4); // return 1
    majorityChecker.query(0, 3, 3); // return -1
    majorityChecker.query(2, 3, 2); // return 2
    

**Constraints:**

  * `1 <= arr.length <= 2 * 10^4`
  * `1 <= arr[i] <= 2 * 10^4`
  * `0 <= left <= right < arr.length`
  * `threshold <= right - left + 1`
  * `2 * threshold > right - left + 1`
  * At most `10^4` calls will be made to `query`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1157_OnlineMajorityElementInSubarray_Approach1_test.py`](../../../../../../test/python/trees/lc_1157_online_majority_element_in_subarray/Solution1157_OnlineMajorityElementInSubarray_Approach1_test.py) · [`Solution1157_OnlineMajorityElementInSubarray_Approach2_test.py`](../../../../../../test/python/trees/lc_1157_online_majority_element_in_subarray/Solution1157_OnlineMajorityElementInSubarray_Approach2_test.py)

### 🐍 Python 1: MajorityChecker: Optimized Subarray Queries via Random Sampling and Index Mapping — [`Solution1157_OnlineMajorityElementInSubarray_Approach1.py`](./Solution1157_OnlineMajorityElementInSubarray_Approach1.py)

#### 📝 Explanation

**Intuition**

This solution for **LeetCode 1157. Online Majority Element In Subarray** applies **Stochastic Sampling** and **Logarithmic Search** to handle high-frequency queries in large datasets. By treating the array as a volumetric intensity map, we can use probabilistic methods—similar to those used in low-dose CT image quality assessment—to identify dominant features in specific regions of interest (ROIs) without re-processing the entire dataset.

**The Algorithm: Probabilistic ROI Analysis**

To achieve $O(\log N)$ query performance, we avoid scanning the subarray linearly. Instead, we use a two-part architectural design:

**- Spatial Indexing (Preprocessing):**
We construct an index map (a dictionary of sorted lists) where every unique value points to the indices where it appears. This allows us to determine the exact frequency of any value within a range $[left, right]$ using two binary searches (specifically `bisect_left` and `bisect_right`). The frequency is simply the difference between the insertion points of the boundaries.

**- Stochastic Candidate Selection (Query):**
A "majority element" in a subarray must, by definition, occupy a significant portion of the range. If we pick a random element from the subarray, there is a high probability that we will pick the majority element. By repeating this sampling process a fixed number of times (e.g., 20), the probability of missing a true majority element becomes negligible ($< 10^{-6}$).

**Complexity Analysis**

- **Initialization Time**: $O(N)$, where $N$ is the size of the array. We perform a single pass to populate the index map.
- **Query Time**: $O(K \log N)$, where $K$ is our constant number of samples (20). This ensures the data structure remains highly responsive regardless of the subarray size.
- **Space Complexity**: $O(N)$ to store the index map.

**Methodological Insight: Precision vs Performance**

In medical imaging research, particularly when optimizing for **Future Recoverability of Logic**, it is often more robust to use a verified index than to re-calculate statistics from raw data. This solution honors that principle: the index map provides a "ground truth" coordinate system, while the stochastic sampling provides a high-speed entry point. This "Sampling + Verification" pattern is a hallmark of **Quality over Clickbait** design—it uses mathematical properties to guarantee accuracy while maintaining industry-leading performance.

_Explanation source: [original post](https://leetcode.com/problems/online-majority-element-in-subarray/solutions/7789806/)_

```python
import bisect
import random
from collections import defaultdict

class MajorityChecker:

    def __init__(self, arr: List[int]):
        # Step 1: Create an Index Map (Voxel-like Indexing)
        # Maps each "intensity" (value) to its sorted list of "coordinates" (indices)
        self.indices = defaultdict(list)
        for i, val in enumerate(arr):
            self.indices[val].append(i)
        self.arr = arr        

    def query(self, left: int, right: int, threshold: int) -> int:
        # Step 2: Stochastic Sampling (Inspired by Monte Carlo methods)
        # We pick 20 random samples to find a potential majority candidate.
        for _ in range(20):
            candidate = self.arr[random.randint(left, right)]

            # Step 3: Precise Verification (Geometric Boundary Check)
            # Use binary search to find the number of occurrences in the range
            idx_list = self.indices[candidate]
            # Equivalent to finding the "width" of the structure in 1D
            count = bisect.bisect_right(idx_list, right) - bisect.bisect_left(idx_list, left)

            if count >= threshold:
                return candidate

        return -1        


# Your MajorityChecker object will be instantiated and called as such:
# obj = MajorityChecker(arr)
# param_1 = obj.query(left,right,threshold)
```

### 🐍 Python 2: Online Majority Element In Subarray — Segment Tree & Frequency Query Optimization. — [`Solution1157_OnlineMajorityElementInSubarray_Approach2.py`](./Solution1157_OnlineMajorityElementInSubarray_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/online-majority-element-in-subarray/solutions/7806024/)_

```python
import bisect
import random
from collections import defaultdict

class MajorityChecker:

    def __init__(self, arr: List[int]):
        self.indices = defaultdict(list)
        for i, val in enumerate(arr):
            self.indices[val].append(i)
        self.arr = arr        

    def query(self, left: int, right: int, threshold: int) -> int:
        # Step 2: Stochastic Sampling (Inspired by Monte Carlo methods)
        # We pick 20 random samples to find a potential majority candidate.
        for _ in range(20):
            candidate = self.arr[random.randint(left, right)]

            # Step 3: Precise Verification (Geometric Boundary Check)
            # Use binary search to find the number of occurrences in the range
            idx_list = self.indices[candidate]
            # Equivalent to finding the "width" of the structure in 1D
            count = bisect.bisect_right(idx_list, right) - bisect.bisect_left(idx_list, left)

            if count >= threshold:
                return candidate

        return -1
```

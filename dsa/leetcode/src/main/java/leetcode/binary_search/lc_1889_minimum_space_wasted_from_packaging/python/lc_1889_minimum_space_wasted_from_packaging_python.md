[← Back to Binary Search](../../README.md)

# 🧩 #1889 — Minimum Space Wasted From Packaging (Python)

## 📖 Problem Statement

You have `n` packages that you are trying to place in boxes, **one package in each box**. There are `m` suppliers that each produce boxes of **different sizes** (with infinite supply). A package can be placed in a box if the size of the package is **less than or equal to** the size of the box.

The package sizes are given as an integer array `packages`, where `packages[i]` is the **size** of the `i^th` package. The suppliers are given as a 2D integer array `boxes`, where `boxes[j]` is an array of **box sizes** that the `j^th` supplier produces.

You want to choose a **single supplier** and use boxes from them such that the **total wasted space** is **minimized**. For each package in a box, we define the space **wasted** to be `size of the box - size of the package`. The **total wasted space** is the sum of the space wasted in **all** the boxes.

  * For example, if you have to fit packages with sizes `[2,3,5]` and the supplier offers boxes of sizes `[4,8]`, you can fit the packages of size-`2` and size-`3` into two boxes of size-`4` and the package with size-`5` into a box of size-`8`. This would result in a waste of `(4-2) + (4-3) + (8-5) = 6`.



Return _the**minimum total wasted space** by choosing the box supplier **optimally** , or _`-1` _if it is**impossible** to fit all the packages inside boxes. _Since the answer may be **large** , return it **modulo**`10^9 + 7`.

**Example 1:**
    
    
    **Input:** packages = [2,3,5], boxes = [[4,8],[2,8]]
    **Output:** 6
    **Explanation** : It is optimal to choose the first supplier, using two size-4 boxes and one size-8 box.
    The total waste is (4-2) + (4-3) + (8-5) = 6.
    

**Example 2:**
    
    
    **Input:** packages = [2,3,5], boxes = [[1,4],[2,3],[3,4]]
    **Output:** -1
    **Explanation:** There is no box that the package of size 5 can fit in.
    

**Example 3:**
    
    
    **Input:** packages = [3,5,8,10,11,12], boxes = [[12],[11,9],[10,5,14]]
    **Output:** 9
    **Explanation:** It is optimal to choose the third supplier, using two size-5 boxes, two size-10 boxes, and two size-14 boxes.
    The total waste is (5-3) + (5-5) + (10-8) + (10-10) + (14-11) + (14-12) = 9.
    

**Constraints:**

  * `n == packages.length`
  * `m == boxes.length`
  * `1 <= n <= 10^5`
  * `1 <= m <= 10^5`
  * `1 <= packages[i] <= 10^5`
  * `1 <= boxes[j].length <= 10^5`
  * `1 <= boxes[j][k] <= 10^5`
  * `sum(boxes[j].length) <= 10^5`
  * The elements in `boxes[j]` are **distinct**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1889_MinimumSpaceWastedFromPackaging_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1889_minimum_space_wasted_from_packaging/Solution1889_MinimumSpaceWastedFromPackaging_Approach1_test.py) · [`Solution1889_MinimumSpaceWastedFromPackaging_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1889_minimum_space_wasted_from_packaging/Solution1889_MinimumSpaceWastedFromPackaging_Approach2_test.py) · [`Solution1889_MinimumSpaceWastedFromPackaging_Approach3_test.py`](../../../../../../test/python/binary_search/lc_1889_minimum_space_wasted_from_packaging/Solution1889_MinimumSpaceWastedFromPackaging_Approach3_test.py)

### 🐍 Python 1: Signal Quantization via Heaviside Integration — [`Solution1889_MinimumSpaceWastedFromPackaging_Approach1.py`](./Solution1889_MinimumSpaceWastedFromPackaging_Approach1.py)

#### 📝 Explanation

**The Mathematical Invariant: Piecewise Constant Envelopes**

In this problem, we are treating the packages as a discrete signal $X(t)$ and the boxes as a **Quantization Codebook**. Each supplier provides a step function $S(t)$ that must majorize the signal ($S(t) \ge X(t)$). The goal is to minimize the $L_1$ **Quantization Error**:

$$\text{Error} = \sum_{i=1}^{n} (S(x_i) - x_i)$$

**Optimization: The "Gross Area" Duality**

Instead of calculating the waste (error) for every segment, we use the **Distributive Law of Summation**. The total waste for a supplier is:

$$\text{Waste} = \underbrace{\sum_{j=1}^{m} (\text{box}_j \cdot \text{count}_j)}_{\text{Gross Enveloping Area}} - \underbrace{\sum_{i=1}^{n} \text{package}_i}_{\text{Total Signal Energy}}$$

Since the **Total Signal Energy** is constant across all suppliers, we only need to minimize the **Gross Enveloping Area**. This removes $O(M \cdot L)$ subtractions from the critical path.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Complexity & Performance Audit**

- **Time Complexity**: $O(N \log N + M \cdot L \log N)$. Sorting the packages is a one-time cost, and binary search allows us to skip through the signal in $L$ steps.
- **Space Complexity**: $O(N)$ for the initial sort, with $O(1)$ additional space during the supplier evaluation.
- The **Early Exit** (`low_idx == n`) is crucial. For suppliers with many large, redundant boxes, this turns an $O(L)$ scan into an $O(\text{effective\_L})$ scan, significantly boosting the runtime percentile.

_Explanation source: [original post](https://leetcode.com/problems/minimum-space-wasted-from-packaging/solutions/7711227/)_

```python
from bisect import bisect_right

class Solution1889_MinimumSpaceWastedFromPackaging_Approach1:
    def minWastedSpace(self, packages: List[int], boxes: List[List[int]]) -> int:
        packages.sort()
        n = len(packages)

        # 1. Global Signal Integral (Ground Truth Energy)
        # sum(packages) is a constant we subtract at the very end.
        total_package_sum = sum(packages)

        # 2. Pre-calculating Prefix Sums for O(1) range queries
        # (Though in our 'Gross Area' version, we only need the total_sum)

        min_gross_area = float('inf')

        for supplier_boxes in boxes:
            supplier_boxes.sort() # Sorting L elements

            if supplier_boxes[-1] < packages[-1]:
                continue

            gross_area = 0
            low_idx = 0

            # 3. Heaviside Integration (The 'Vectorized' Loop)
            for b in supplier_boxes:
                # Binary search for the 'Activation Point'
                high_idx = bisect_right(packages, b, lo=low_idx)

                count = high_idx - low_idx
                if count > 0:
                    gross_area += b * count
                    low_idx = high_idx

                if low_idx == n:
                    break

            min_gross_area = min(min_gross_area, gross_area)

        if min_gross_area == float('inf'):
            return -1

        # 4. Final L1 Loss calculation: (Min Gross Area - Total Signal Energy)
        return (min_gross_area - total_package_sum) % (10**9 + 7)
```

### 🐍 Python 2: Python (Simple Binary Search) — [`Solution1889_MinimumSpaceWastedFromPackaging_Approach2.py`](./Solution1889_MinimumSpaceWastedFromPackaging_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-space-wasted-from-packaging/solutions/7531791/)_

```python
class Solution1889_MinimumSpaceWastedFromPackaging_Approach2:
    def minWastedSpace(self, packages, boxes):
        n, mod = len(packages), 10**9+7 

        tot_p = sum(packages)

        packages.sort()

        boxes = [sorted(b) for b in boxes]

        def function(b):
            total = 0 

            if packages[-1] > b[-1]:
                return -1

            j = 0

            for i in range(len(b)):
                idx = bisect.bisect_right(packages,b[i])

                total += (idx-j)*b[i]

                j = idx 

            return total


        min_val = float("inf")

        for b in boxes:
            val = function(b)
            if val != -1:
                min_val = min(min_val,val-tot_p)

        return min_val%mod if min_val != float("inf") else -1
```

### 🐍 Python 3: Binary Search | Easy Solution | Python 3 — [`Solution1889_MinimumSpaceWastedFromPackaging_Approach3.py`](./Solution1889_MinimumSpaceWastedFromPackaging_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

Sort packages, binary search each box in packages to find the range of packages the box can hold, record the idx into dictionary

Loop through boxes, sort box array. If the largest box can't hold largest package, skip. For each box from smallest to biggest, calculate the range of packages it can hold, and sum up the total box space. Keep updating the minimum total box space

Minimum total box space - total package space is the answer

**Complexity**

- Time complexity:
- m is package length, n is box length
O(sort(package) + sort(box) + binarySearch box in package)
O(mlogm + nlogn + nlogm)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/minimum-space-wasted-from-packaging/solutions/7335879/)_

```python
class Solution1889_MinimumSpaceWastedFromPackaging_Approach3:
    def minWastedSpace(self, packages: List[int], boxes: List[List[int]]) -> int:
        packages.sort()
        dic = defaultdict(int)
        sumdic = defaultdict(int)
        ablecover = False 
        for box in boxes:
            for b in box:
                if b in dic:
                    continue 
                idx = bisect_right(packages, b)
                if idx == len(packages):
                    ablecover = True 
                dic[b] = idx 
        if not ablecover:
            return -1

        minval = float('inf')
        for box in boxes:
            box.sort()
            prev, val = 0, 0
            # only consider box arr able to cover all packages
            if box[-1] < packages[-1]:
                continue 

            for b in box:
                cur = dic[b]
                val += (cur-prev)*b
                prev = cur

            minval = min(minval, val)
        return (minval-sum(packages))%(10**9+7) if minval != float('inf') else -1
```

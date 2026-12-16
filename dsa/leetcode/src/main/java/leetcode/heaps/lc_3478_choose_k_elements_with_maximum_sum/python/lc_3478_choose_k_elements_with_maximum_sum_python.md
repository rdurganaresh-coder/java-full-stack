[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #3478 — Choose K Elements With Maximum Sum (Python)

## 📖 Problem Statement

You are given two integer arrays, `nums1` and `nums2`, both of length `n`, along with a positive integer `k`.

For each index `i` from `0` to `n - 1`, perform the following:

  * Find **all** indices `j` where `nums1[j]` is less than `nums1[i]`.
  * Choose **at most** `k` values of `nums2[j]` at these indices to **maximize** the total sum.



Return an array `answer` of size `n`, where `answer[i]` represents the result for the corresponding index `i`.

**Example 1:**

**Input:** nums1 = [4,2,1,5,3], nums2 = [10,20,30,40,50], k = 2

**Output:** [80,30,0,80,50]

**Explanation:**

  * For `i = 0`: Select the 2 largest values from `nums2` at indices `[1, 2, 4]` where `nums1[j] < nums1[0]`, resulting in `50 + 30 = 80`.
  * For `i = 1`: Select the 2 largest values from `nums2` at index `[2]` where `nums1[j] < nums1[1]`, resulting in 30.
  * For `i = 2`: No indices satisfy `nums1[j] < nums1[2]`, resulting in 0.
  * For `i = 3`: Select the 2 largest values from `nums2` at indices `[0, 1, 2, 4]` where `nums1[j] < nums1[3]`, resulting in `50 + 30 = 80`.
  * For `i = 4`: Select the 2 largest values from `nums2` at indices `[1, 2]` where `nums1[j] < nums1[4]`, resulting in `30 + 20 = 50`.



**Example 2:**

**Input:** nums1 = [2,2,2,2], nums2 = [3,1,2,3], k = 1

**Output:** [0,0,0,0]

**Explanation:**

Since all elements in `nums1` are equal, no indices satisfy the condition `nums1[j] < nums1[i]` for any `i`, resulting in 0 for all positions.

**Constraints:**

  * `n == nums1.length == nums2.length`
  * `1 <= n <= 10^5`
  * `1 <= nums1[i], nums2[i] <= 10^6`
  * `1 <= k <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3478_ChooseKElementsWithMaximumSum_Approach1_test.py`](../../../../../../test/python/heaps/lc_3478_choose_k_elements_with_maximum_sum/Solution3478_ChooseKElementsWithMaximumSum_Approach1_test.py) · [`Solution3478_ChooseKElementsWithMaximumSum_Approach2_test.py`](../../../../../../test/python/heaps/lc_3478_choose_k_elements_with_maximum_sum/Solution3478_ChooseKElementsWithMaximumSum_Approach2_test.py) · [`Solution3478_ChooseKElementsWithMaximumSum_Approach3_test.py`](../../../../../../test/python/heaps/lc_3478_choose_k_elements_with_maximum_sum/Solution3478_ChooseKElementsWithMaximumSum_Approach3_test.py)

### 🐍 Python 1: In-Depth Explanation 💯 Intuitive ✅ — [`Solution3478_ChooseKElementsWithMaximumSum_Approach1.py`](./Solution3478_ChooseKElementsWithMaximumSum_Approach1.py)

#### 📝 Explanation

**Understanding the Code in Depth**

This function **`findMaxSum(nums1, nums2, k)`** computes a result array `res` where each index **`i`** gets assigned a sum based on a heap-based processing of `nums1` and `nums2`. Let's break it down step by step.

---

**🔹 Step 1: Understanding Inputs & Outputs**

**Inputs**

- `nums1` → List of integers representing primary values.
- `nums2` → List of integers representing associated values.
- `k` → A constraint on how many elements can be considered in the summation process.

**Outputs**

- `res` → A list where each index **`i`** contains the sum of selected elements from `nums2`, following heap-based selection criteria.

---

**🔹 Step 2: Key Data Structures**

1. **`minHeap`**
   - A **min-heap** created from `nums1`, storing values as `(num, index)`.
   - Ensures elements are processed **in ascending order** of `nums1`.

2. **`heap2`**
   - A **min-heap** that stores elements from `nums2`, representing the largest `k` elements at any time.
   - Helps maintain a sum of at most `k` highest elements from `nums2`.

3. **Variables**
   - `last` → Keeps track of the last processed value in `nums1` to handle duplicates efficiently.
   - `curtotal` → Keeps track of the sum of selected elements from `nums2`.
   - `lasttotal` → Stores the sum from the previous iteration for optimization.

---

**🔹 Step 3: Breakdown of Execution**

**1️⃣ Initialize Structures**

- A **min-heap** is created from `nums1`, allowing processing of elements in ascending order.
- `heap2` helps manage at most `k` largest values from `nums2`.

---

**2️⃣ Process `nums1` Elements in Ascending Order**

- The smallest element from `nums1` is popped for processing.

---

**3️⃣ If `val` is the Same as the Last Processed Value**

- **If `val` has already been processed before**, use `lasttotal` (previously computed sum) to optimize computation.
- Push `nums2[idx]` into `heap2` and update `curtotal`.

---

**4️⃣ If `val` is a New Unique Element**

- **Remove extra elements** if `heap2` exceeds size `k`, ensuring only `k` largest values remain.
- The **smallest elements are removed first** (due to `heap2` being a min-heap).

---

**5️⃣ Assign Result and Update Totals**

- **Assign `curtotal` to `res[idx]`** (sum of selected values from `nums2`).
- **Update `lasttotal`** for optimization in case the next `val` is a duplicate.
- **Add `nums2[idx]`** to `heap2` and update `curtotal`.

---

**🔹 Step 4: Example Execution**

**Example Input**

**Heap Processing**

| `nums1` (Sorted) | `nums2` | Min-Heap Processing |
|-----------------|--------|------------------|
| **1** (idx=1)  | 6      | `curtotal = 6` |
| **2** (idx=2)  | 7      | `curtotal = 6 + 7 = 13` |
| **3** (idx=0)  | 5      | `curtotal = 6 + 7 + 5 = 18` → `heap2` trims to `k=2`, removing `5` |
| **4** (idx=3)  | 8      | `curtotal = 7 + 8 = 15` |

**Final Result**

---

**🔹 Time Complexity Analysis**

1. **Heap Creation (`minHeap`)** → **O(N log N)**
2. **Processing Each Element (`while minHeap`)** → **O(N log N)**
   - Each `heappop()` and `heappush()` operation is **O(log N)**.
3. **Maintaining `heap2`** → **O(N log K)** (since `heap2` is always of size ≤ `k`).

**Overall Complexity:** **O(N log N) + O(N log K) ≈ O(N log N)**

---

**🔹 Summary**

- **Uses two heaps:**
  1. `minHeap` → To process `nums1` in ascending order.
  2. `heap2` → To maintain the `k` largest `nums2` values efficiently.
- **Optimizes computation** using `lasttotal` when consecutive elements are the same.
- **Ensures only `k` largest `nums2` values contribute to results** via heap trimming.
- **Efficient with `O(N log N)` complexity.**

---

_Explanation source: [original post](https://leetcode.com/problems/choose-k-elements-with-maximum-sum/solutions/6515572/)_

```python
class Solution3478_ChooseKElementsWithMaximumSum_Approach1:
    def findMaxSum(self, nums1: List[int], nums2: List[int], k: int) -> List[int]:
        res = [0] * len(nums1)
        lasttotal = 0
        last = -1

        minHeap = [[num, i] for i, num in enumerate(nums1)]
        heapq.heapify(minHeap)

        heap2 = []
        curtotal = 0
        while minHeap:
            val, idx = heapq.heappop(minHeap)

            if val == last:
                res[idx] = lasttotal
                heapq.heappush(heap2, nums2[idx])
                curtotal += nums2[idx]
                last = val
            else:
                last = val
                while heap2 and len(heap2) > k:
                    v = heapq.heappop(heap2)
                    curtotal -= v

                res[idx] = curtotal
                lasttotal = curtotal
                curtotal += nums2[idx]
                heapq.heappush(heap2, nums2[idx])

        return res
```

### 🐍 Python 2: Python3 ||  heap, sorted range  || T/S: 99% / 87% — [`Solution3478_ChooseKElementsWithMaximumSum_Approach2.py`](./Solution3478_ChooseKElementsWithMaximumSum_Approach2.py)

#### 📝 Explanation

[https://leetcode.com/problems/choose-k-elements-with-maximum-sum/submissions/1569467931/](https://leetcode.com/problems/choose-k-elements-with-maximum-sum/submissions/1569467931/)

I could be wrong, but I think that time complexity is *O*(*N* log *N*) and space complexity is *O*(*N*), in which *N* ~ `len(nums1)`.

_Explanation source: [original post](https://leetcode.com/problems/choose-k-elements-with-maximum-sum/solutions/6521548/)_

```python
class Solution3478_ChooseKElementsWithMaximumSum_Approach2:
    def findMaxSum(self, nums1: List[int], 
                         nums2: List[int], k: int) -> List[int]:

        n, sm, prev  = len(nums1), 0, 0
        heap, ans = [], [0] * n

        idx = sorted(range(n), key = lambda x: nums1[x])

        for i in idx:
            num1, num2 = nums1[i], nums2[i]

            if prev < num1: prv_sum = sm
            ans[i] = prv_sum

            prev = num1
            sm+= num2

            if len(heap) == k:
                sm-= heappushpop(heap, num2)
            else:
                heappush(heap, num2)    

        return ans
```

### 🐍 Python 3: Python Solution Using Sorting and Min-Heap w/ Comments 🚀 — [`Solution3478_ChooseKElementsWithMaximumSum_Approach3.py`](./Solution3478_ChooseKElementsWithMaximumSum_Approach3.py)

```python
class Solution3478_ChooseKElementsWithMaximumSum_Approach3:
    def findMaxSum(self, nums1: List[int], nums2: List[int], k: int) -> List[int]:
        n = len(nums1)
        pairs = sorted(zip(nums1, nums2))  # Sort pairs based on nums1

        num_to_max = {}  # Stores max sum before each nums1 value
        heap = []  # Min-heap to maintain k largest n2 values
        total = 0  # Running sum of the k largest values

        for n1, n2 in pairs:
            if n1 not in num_to_max:  
                num_to_max[n1] = total  # Store the max sum before this n1

            total += n2
            heapq.heappush(heap, n2) 

            if len(heap) > k:  
                total -= heapq.heappop(heap)

        return [num_to_max[num] for num in nums1]  # Retrieve results in original order
```

[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1005 — Maximize Sum Of Array After K Negations (Python)

## 📖 Problem Statement

Given an integer array `nums` and an integer `k`, modify the array in the following way:

  * choose an index `i` and replace `nums[i]` with `-nums[i]`.



You should apply this process exactly `k` times. You may choose the same index `i` multiple times.

Return _the largest possible sum of the array after modifying it in this way_.

**Example 1:**
    
    
    **Input:** nums = [4,2,3], k = 1
    **Output:** 5
    **Explanation:** Choose index 1 and nums becomes [4,-2,3].
    

**Example 2:**
    
    
    **Input:** nums = [3,-1,0,2], k = 3
    **Output:** 6
    **Explanation:** Choose indices (1, 2, 2) and nums becomes [3,1,0,2].
    

**Example 3:**
    
    
    **Input:** nums = [2,-3,-1,5,-4], k = 2
    **Output:** 13
    **Explanation:** Choose indices (1, 4) and nums becomes [2,3,-1,5,4].
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-100 <= nums[i] <= 100`
  * `1 <= k <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1005_MaximizeSumOfArrayAfterKNegations_Approach1_test.py`](../../../../../../test/python/arrays/lc_1005_maximize_sum_of_array_after_k_negations/Solution1005_MaximizeSumOfArrayAfterKNegations_Approach1_test.py) · [`Solution1005_MaximizeSumOfArrayAfterKNegations_Approach2_test.py`](../../../../../../test/python/arrays/lc_1005_maximize_sum_of_array_after_k_negations/Solution1005_MaximizeSumOfArrayAfterKNegations_Approach2_test.py)

### 🐍 Python 1: 🍵 Chill Explanation || Simple & Easy || Java | C++ | Python — [`Solution1005_MaximizeSumOfArrayAfterKNegations_Approach1.py`](./Solution1005_MaximizeSumOfArrayAfterKNegations_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Soch lo tumhare paas ek array hai numbers ka, aur ek magic trick (k operations).
Ek operation matlab: kisi ek number ka sign ulta kar sakte ho (+ ko – ya – ko +).

Ab goal hai:
👉 Array ka sum ko maximum banana after k negations.

Ab kaise karein? Chalo kr k dekhte h 😎

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Sort karna hai numbers ko — but normal nahi, balki absolute value ke descending order mein.
Matlab sabse bada number magnitude wise pehle aayega.

   Kyun?
→ Taaki last mein sabse chhota absolute number bache (agar k odd reh gaya to wahi flip karenge).

2. Ab ek loop chalao:

    Agar number negative hai aur k > 0 hai → use positive bana do, aur k--.

   Warna number jaisa hai vaisa hi le lo.

3. Loop ke baad, agar k odd bacha → matlab ek aur flip karna hoga, toh sabse chhota absolute number ko ulta kar do.

4. Sum return kar do → max sum mil jaayega. ✅

👉 Bas itna hi tha. Chill style mein simple logic:

    1. Pehle bade absolute values ko bachao.

    2. Negative ko positive banao.

    3. Agar odd k bacha, last mein sabse chhote ko flip kardo.

**Complexity**

- Time complexity: O(n log n) (sort ki wajah se)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1) (in-place operations)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximize-sum-of-array-after-k-negations/solutions/7126393/)_

```python
class Solution1005_MaximizeSumOfArrayAfterKNegations_Approach1:
    def largestSumAfterKNegations(self, nums: List[int], k: int) -> int:
        nums.sort(key=abs, reverse=True)

        sum_val = 0
        for i in range(len(nums)):
            if nums[i] < 0 and k > 0:
                nums[i] = -nums[i]
                k -= 1
            sum_val += nums[i]

        if k % 2 == 1:
            sum_val -= 2 * abs(nums[-1])

        return sum_val
```

### 🐍 Python 2: Very simple and easy to understand. — [`Solution1005_MaximizeSumOfArrayAfterKNegations_Approach2.py`](./Solution1005_MaximizeSumOfArrayAfterKNegations_Approach2.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->

1. **Sort the Array:** By sorting the array, we can easily access the smallest element each time we need to perform a negation.

2. **Negate the Smallest Element Repeatedly:** For each of the k operations, we negate the smallest element in the current array. This is because negating the smallest element (which could be negative) will either turn a negative into a positive (increasing the sum) or turn a small positive into a negative (minimizing the reduction in sum).

**Implementation**

1. **Heapify the Array:** Convert the array into a min-heap. This allows efficient access to the smallest element in O(1) time and efficient extraction and insertion operations in O(log n) time.

2. **Perform K Negations:** For each of the k operations, extract the smallest element from the heap, negate it, and push it back into the heap. This ensures that each operation targets the element that will either maximize the sum (if the element was negative) or minimize the loss (if the element was positive).

3. **Sum the Resulting Array:** After performing all k negations, the sum of the elements in the heap will be the largest possible sum achievable under the given constraints.

_Explanation source: [original post](https://leetcode.com/problems/maximize-sum-of-array-after-k-negations/solutions/6883164/)_

```python
class Solution1005_MaximizeSumOfArrayAfterKNegations_Approach2:
    def largestSumAfterKNegations(self, nums: List[int], k: int) -> int:
        heapq.heapify(nums)
        for _ in range(k):
            smallest = heapq.heappop(nums)
            heapq.heappush(nums, -smallest)
        return sum(nums)
```

[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2233 — Maximum Product After K Increments (Python)

## 📖 Problem Statement

You are given an array of non-negative integers `nums` and an integer `k`. In one operation, you may choose **any** element from `nums` and **increment** it by `1`.

Return _the**maximum** **product** of _`nums` _after**at most** _`k` _operations._ Since the answer may be very large, return it **modulo** `10^9 + 7`. Note that you should maximize the product before taking the modulo. 

**Example 1:**
    
    
    **Input:** nums = [0,4], k = 5
    **Output:** 20
    **Explanation:** Increment the first number 5 times.
    Now nums = [5, 4], with a product of 5 * 4 = 20.
    It can be shown that 20 is maximum product possible, so we return 20.
    Note that there may be other ways to increment nums to have the maximum product.
    

**Example 2:**
    
    
    **Input:** nums = [6,3,3,2], k = 2
    **Output:** 216
    **Explanation:** Increment the second number 1 time and increment the fourth number 1 time.
    Now nums = [6, 4, 3, 3], with a product of 6 * 4 * 3 * 3 = 216.
    It can be shown that 216 is maximum product possible, so we return 216.
    Note that there may be other ways to increment nums to have the maximum product.
    

**Constraints:**

  * `1 <= nums.length, k <= 10^5`
  * `0 <= nums[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2233_MaximumProductAfterKIncrements_Approach1_test.py`](../../../../../../test/python/heaps/lc_2233_maximum_product_after_k_increments/Solution2233_MaximumProductAfterKIncrements_Approach1_test.py) · [`Solution2233_MaximumProductAfterKIncrements_Approach2_test.py`](../../../../../../test/python/heaps/lc_2233_maximum_product_after_k_increments/Solution2233_MaximumProductAfterKIncrements_Approach2_test.py) · [`Solution2233_MaximumProductAfterKIncrements_Approach3_test.py`](../../../../../../test/python/heaps/lc_2233_maximum_product_after_k_increments/Solution2233_MaximumProductAfterKIncrements_Approach3_test.py)

### 🐍 Python 1: Linear simple solution. No sorting. No heaps. — [`Solution2233_MaximumProductAfterKIncrements_Approach1.py`](./Solution2233_MaximumProductAfterKIncrements_Approach1.py)

#### 📝 Explanation

**Intuition**

We need to increment minimum element greedily. After each increment minimum element either remains the same (if there were multiple equal minimum elements); or new minimum is the old plus one. No need to use sorting or heaps because in both options we need to check only two: min or min+1

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-after-k-increments/solutions/6711965/)_

```python
from collections import Counter

class Solution2233_MaximumProductAfterKIncrements_Approach1:
    def maximumProduct(self, nums: List[int], k: int) -> int:

        c = Counter(nums)
        x = min(nums)    # First min

        for i in range(k):
            c[x] -= 1       # Remove min
            c[x + 1] += 1   # Insert min+1
            if c[x] == 0:   # Check if new min is x+1
                del c[x]
                x += 1

        MOD = int(1e9+7)    # Compute answer as a product
        ans = 1
        for x, cnt in c.items():
            for i in range(cnt):
                ans *= x
                ans %= MOD

        return ans
```

### 🐍 Python 2: Easy Solution for 2233. Maximum Product After K Increments Using a MinHeap — [`Solution2233_MaximumProductAfterKIncrements_Approach2.py`](./Solution2233_MaximumProductAfterKIncrements_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem requires maximizing the product of the array after exactly k increment operations. Since increasing the smallest number in the array has the biggest potential impact on the product, I suspected that a min-heap (priority queue) would be helpful to repeatedly find and increment the smallest element.

**Approach**

1. Use a min-heap to efficiently retrieve the smallest element in the array.

2. For k iterations:

    - Pop the smallest element.

    - Increment it by 1.

    - Push it back into the heap.

3. After all k operations, calculate the product of all numbers in the heap.

4. Return the product modulo 10^9 + 7 to avoid overflow.

This greedy approach ensures that we always boost the smallest available number, which is optimal for maximizing the final product.

**Complexity**

- Time complexity: **O(klogn)**
Each of the k increments requires a pop and a push operation -> O(k * log n). Calculating the final product is O(n).

- Space complexity: **O(n)**
Because we store all the numbers in the min-heap.

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-after-k-increments/solutions/6819619/)_

```python
class Solution2233_MaximumProductAfterKIncrements_Approach2:
    def maximumProduct(self, nums: List[int], k: int) -> int:
        heapq.heapify(nums)
        while k:
            k -= 1
            heapq.heappush(nums, heapq.heappop(nums) + 1)

        res = 1
        for num in nums:
            res *= num
            res %= 10**9 + 7
        return res
```

### 🐍 Python 3: Clean Python3 Code | Explained ✅ | Hoping to improve runtime — [`Solution2233_MaximumProductAfterKIncrements_Approach3.py`](./Solution2233_MaximumProductAfterKIncrements_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Well, if you want the highest product, why can't you increase the min- wait, no that wouldn't work. Wait a second. How about the max- nah, that also wouldn't work. Actually min increasing would$$ $$ *probably*$$ $$work.
**Approach**

<!-- Describe your approach to solving the problem. -->
Keep track of the min item using `heapq.heapify(nums)`. Now `nums[0]` will be the minimum item. Keep increasing the minimum item until it becomes not the minimum item. Then repeat until you increased `k` times.
**Complexity**

- Time complexity: $$O(N~*~log(N))$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$ <- hehe boi
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-after-k-increments/solutions/6452565/)_

```python
from heapq import heapify, heapreplace
from math import prod
class Solution2233_MaximumProductAfterKIncrements_Approach3:
    def maximumProduct(self, nums: list[int], k: int) -> int:
        heapify(nums)
        while k:
            heapreplace(nums, nums[0] + 1)
            k -= 1
        return prod(nums) % (10 ** 9 + 7)
```

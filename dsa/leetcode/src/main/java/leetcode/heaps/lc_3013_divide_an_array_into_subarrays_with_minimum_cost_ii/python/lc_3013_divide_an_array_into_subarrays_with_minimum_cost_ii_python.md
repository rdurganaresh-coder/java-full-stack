[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #3013 — Divide an Array Into Subarrays With Minimum Cost II (Python)

## 📖 Problem Statement

You are given a **0-indexed** array of integers `nums` of length `n`, and two **positive** integers `k` and `dist`.

The **cost** of an array is the value of its **first** element. For example, the cost of `[1,2,3]` is `1` while the cost of `[3,4,1]` is `3`.

You need to divide `nums` into `k` **disjoint contiguous** subarrays, such that the difference between the starting index of the **second** subarray and the starting index of the `kth` subarray should be **less than or equal to** `dist`. In other words, if you divide `nums` into the subarrays `nums[0..(i_1 - 1)], nums[i_1..(i_2 - 1)], ..., nums[i_k-1..(n - 1)]`, then `i_k-1 - i_1 <= dist`.

Return _the**minimum** possible sum of the cost of these_ _subarrays_.

**Example 1:**
    
    
    **Input:** nums = [1,3,2,6,4,2], k = 3, dist = 3
    **Output:** 5
    **Explanation:** The best possible way to divide nums into 3 subarrays is: [1,3], [2,6,4], and [2]. This choice is valid because i_k-1 - i_1 is 5 - 2 = 3 which is equal to dist. The total cost is nums[0] + nums[2] + nums[5] which is 1 + 2 + 2 = 5.
    It can be shown that there is no possible way to divide nums into 3 subarrays at a cost lower than 5.
    

**Example 2:**
    
    
    **Input:** nums = [10,1,2,2,2,1], k = 4, dist = 3
    **Output:** 15
    **Explanation:** The best possible way to divide nums into 4 subarrays is: [10], [1], [2], and [2,2,1]. This choice is valid because i_k-1 - i_1 is 3 - 1 = 2 which is less than dist. The total cost is nums[0] + nums[1] + nums[2] + nums[3] which is 10 + 1 + 2 + 2 = 15.
    The division [10], [1], [2,2,2], and [1] is not valid, because the difference between i_k-1 and i_1 is 5 - 1 = 4, which is greater than dist.
    It can be shown that there is no possible way to divide nums into 4 subarrays at a cost lower than 15.
    

**Example 3:**
    
    
    **Input:** nums = [10,8,18,9], k = 3, dist = 1
    **Output:** 36
    **Explanation:** The best possible way to divide nums into 3 subarrays is: [10], [8], and [18,9]. This choice is valid because i_k-1 - i_1 is 2 - 1 = 1 which is equal to dist.The total cost is nums[0] + nums[1] + nums[2] which is 10 + 8 + 18 = 36.
    The division [10], [8,18], and [9] is not valid, because the difference between i_k-1 and i_1 is 3 - 1 = 2, which is greater than dist.
    It can be shown that there is no possible way to divide nums into 3 subarrays at a cost lower than 36.
    

**Constraints:**

  * `3 <= n <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `3 <= k <= n`
  * `k - 2 <= dist <= n - 2`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach1_test.py`](../../../../../../test/python/heaps/lc_3013_divide_an_array_into_subarrays_with_minimum_cost_ii/Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach1_test.py) · [`Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach2_test.py`](../../../../../../test/python/heaps/lc_3013_divide_an_array_into_subarrays_with_minimum_cost_ii/Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach2_test.py) · [`Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach3_test.py`](../../../../../../test/python/heaps/lc_3013_divide_an_array_into_subarrays_with_minimum_cost_ii/Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach1.py`](./Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach1.py)

```python
class Container:
    def __init__(self, k: int):
        self.k = k
        self.st1 = SortedList()
        self.st2 = SortedList()
        self.sm = 0

    def adjust(self):
        while len(self.st1) < self.k and len(self.st2) > 0:
            x = self.st2[0]
            self.st1.add(x)
            self.st2.remove(x)
            self.sm += x

        while len(self.st1) > self.k:
            x = self.st1[-1]
            self.st2.add(x)
            self.st1.remove(x)
            self.sm -= x

    # insert element x
    def add(self, x: int):
        if len(self.st2) > 0 and x >= self.st2[0]:
            self.st2.add(x)
        else:
            self.st1.add(x)
            self.sm += x
        self.adjust()

    # delete element x
    def erase(self, x: int):
        if x in self.st1:
            self.st1.remove(x)
            self.sm -= x
        elif x in self.st2:
            self.st2.remove(x)
        self.adjust()

    # sum of the first k smallest elements
    def sum(self) -> int:
        return self.sm


class Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach1:
    def minimumCost(self, nums: List[int], k: int, dist: int) -> int:
        n = len(nums)
        cnt = Container(k - 2)
        for i in range(1, k - 1):
            cnt.add(nums[i])

        ans = cnt.sum() + nums[k - 1]
        for i in range(k, n):
            j = i - dist - 1
            if j > 0:
                cnt.erase(nums[j])
            cnt.add(nums[i - 1])
            ans = min(ans, cnt.sum() + nums[i])

        return ans + nums[0]
```

### 🐍 Python 2: Step by Step 🦉 — [`Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach2.py`](./Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach2.py)

#### 📝 Explanation

**TIP**

Solve easier and standard problems first:
https://leetcode.com/problems/sliding-window-median/description/
**Key idea**

The key idea is to fix a position $i > 0$ and assume that in the optimal solution the first subarray starts at position $0$, the second subarray starts at position $\ge i$, while the last, $k$-th, subarray starts before position $i+dist$.

In other words, we have a range of positions $[i, i + dist]$ from which we can choose the starts of the 2nd, 3rd, ... k-th subarray.
Obviously the most optimal choice is to choose the smallest $k-1$ elements in the range(subarray of $nums$) $[i, i + dist]$

Notice that if we do this for each $i$, the range is simply a window that is moving, and we are interested in the $k-1$th lowest elements in that window.

The rest of the solution is how to do this efficiently.

**Lowest K elements in a sliding window**

We need to be able to have a window of some fixed size, let's say $w$ elements, and keep track of the sum of the smallest $k$ elements in the window(we would assume $k\leq w$).

To be able to do this efficiently, we would maintain two sets - more correctly, multisets.

In the first set - let's call it $low$ - we would maintain the lowest $k$ elements in the window.
In the second set - let's call it $high$ - we would keep the other $w-k$ elements.

Usually, when doing a sliding window, we need some data structure that would efficiently do two types of operations:

* $add()$ - when expanding the window to the right, we need to be able to insert an element $x$ in the window.
* $remove()$ - at the same time, we need to shrink the window from the left, i.e., remove an element $x$ from the window.

The key element in implementing this structure is how we balance the $low$ and $high$ sets; i.e., we want the $low$ set to have exactly $k$ elements when the window has size $\ge k$.

For this reason we are introducing the function $rebalance()$:

Note that we keep $sumLow$, which is the sum of the elements in the $low$ set. Every time we add an element to the set $low$, we increase the sum; every time we remove an element, we decrease the sum.

The $add$ function is quite simple now to implement:

If the value $x$ that we are trying to insert is smaller than or equal to the maximum element in the $low$ set, $x$ should definitely be inserted into the $low$ set; otherwise, we insert it into the $high$ set. This way, we guarantee that all of the elements in the $low$ set are smaller than the elements in the $high$ set.
After the insertion, we call the function $rebalance$ to maintain the structure.

The $remove$ function is quite similar:

We need to check whether the element $x$ we are trying to remove is in the $low$ or $high$ set, and then remove it from the set it is in. After that we call $rebalance$.

_Explanation source: [original post](https://leetcode.com/problems/divide-an-array-into-subarrays-with-minimum-cost-ii/solutions/7544281/)_

```python
class Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach2:
    class SmartWindow:
        def __init__(self, k: int):
            self.K = k
            self.low = []   # sorted list
            self.high = []  # sorted list
            self.sumLow = 0

        def windowSize(self) -> int:
            return len(self.low) + len(self.high)

        def _erase_one(self, arr: List[int], x: int) -> bool:
            i = bisect_left(arr, x)
            if i < len(arr) and arr[i] == x:
                arr.pop(i)
                return True
            return False

        def rebalance(self) -> None:
            need = min(self.K, self.windowSize())

            while len(self.low) > need:
                x = self.low.pop()  # largest in low
                self.sumLow -= x
                insort(self.high, x)

            while len(self.low) < need and self.high:
                x = self.high.pop(0)  # smallest in high
                insort(self.low, x)
                self.sumLow += x

        def add(self, x: int) -> None:
            if not self.low or x <= self.low[-1]:
                insort(self.low, x)
                self.sumLow += x
            else:
                insort(self.high, x)
            self.rebalance()

        def remove(self, x: int) -> None:
            if self._erase_one(self.low, x):
                self.sumLow -= x
            else:
                self._erase_one(self.high, x)
            self.rebalance()

        def query(self) -> int:
            return self.sumLow

    def minimumCost(self, nums: List[int], k: int, dist: int) -> int:
        n = len(nums)
        k -= 1
        window = self.SmartWindow(k)

        for i in range(1, 1 + dist + 1):
            window.add(nums[i])

        ans = window.query()

        for i in range(2, n - dist):
            window.remove(nums[i - 1])
            window.add(nums[i + dist])
            ans = min(ans, window.query())

        return ans + nums[0]
```

### 🐍 Python 3: Binary Indexed Tree (BIT) with Binary Lifting approach to ensure a 100% performance score. — [`Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach3.py`](./Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem asks to divide the array into $k$ subarrays. The first element nums[0] is always the cost of the first subarray. We need to pick $k-1$ other starting indices $i_1, i_2, \dots, i_{k-1}$ such that $i_{k-1} - i_1 \leq dist$. This means we need to find the $k-1$ smallest elements within a sliding window of size $dist+1$ that starts after the first element.

Join [Telegram](https://t.me/leetcodelab) for daily coding insights and stay updated!

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Coordinate Compression: Since values in nums can be up to $10^9$, we map them to their relative ranks ($1$ to $M$) to use them as indices in a Fenwick Tree.

2. Dual Fenwick Trees (BIT): We maintain two BITs: bitCount to track the frequency of numbers in the current window, and bitSum to track their actual values.

3. Binary Lifting: Instead of a $O(\log^2 N)$ search, we use Binary Lifting on the BIT to find the sum of the $k-1$ smallest elements in $O(\log N)$.

4. Sliding Window: As we iterate through the array, we add the current element to the BIT and remove the element that is more than dist indices away.

**Complexity**

- Time complexity: $O(n \log n)$ due to initial sorting and BIT operations for each element.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(n)$ to store the BIT arrays and unique values.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/divide-an-array-into-subarrays-with-minimum-cost-ii/solutions/7544813/)_

```python
class Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach3:
    def minimumCost(self, nums: List[int], k: int, dist: int) -> int:

        def move_from_left_to_right():
            nonlocal current_sum
            element = left_set.pop()
            current_sum -= element 
            right_set.add(element)

        def move_from_right_to_left():
            nonlocal current_sum
            element = right_set.pop(0)
            left_set.add(element)
            current_sum += element 

        k -= 1

        current_sum = sum(nums[:dist + 2])
        left_set = SortedList(nums[1:dist + 2])
        right_set = SortedList()

        while len(left_set) > k:
            move_from_left_to_right()

        min_cost = current_sum 

        for i in range(dist + 2, len(nums)):
            outgoing_element = nums[i - dist - 1]
            if outgoing_element in left_set:
                left_set.remove(outgoing_element)
                current_sum -= outgoing_element
            else:
                right_set.remove(outgoing_element)

            incoming_element = nums[i]
            if left_set and incoming_element < left_set[-1]:
                left_set.add(incoming_element)
                current_sum += incoming_element
            else:
                right_set.add(incoming_element)

            while len(left_set) < k:
                move_from_right_to_left()
            while len(left_set) > k:
                move_from_left_to_right()

            min_cost = min(min_cost, current_sum)

        return min_cost
```

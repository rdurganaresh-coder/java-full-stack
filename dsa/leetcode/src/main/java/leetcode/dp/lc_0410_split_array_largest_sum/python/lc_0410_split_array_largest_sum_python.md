[← Back to Dynamic Programming](../../README.md)

# 🧩 #410 — Split Array Largest Sum (Python)

## 📖 Problem Statement

Given an integer array `nums` and an integer `k`, split `nums` into `k` non-empty subarrays such that the largest sum of any subarray is **minimized**.

Return _the minimized largest sum of the split_.

A **subarray** is a contiguous part of the array.

**Example 1:**
    
    
    **Input:** nums = [7,2,5,10,8], k = 2
    **Output:** 18
    **Explanation:** There are four ways to split nums into two subarrays.
    The best way is to split it into [7,2,5] and [10,8], where the largest sum among the two subarrays is only 18.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4,5], k = 2
    **Output:** 9
    **Explanation:** There are four ways to split nums into two subarrays.
    The best way is to split it into [1,2,3] and [4,5], where the largest sum among the two subarrays is only 9.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `0 <= nums[i] <= 10^6`
  * `1 <= k <= min(50, nums.length)`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0410_SplitArrayLargestSum_Approach1_test.py`](../../../../../../test/python/dp/lc_0410_split_array_largest_sum/Solution0410_SplitArrayLargestSum_Approach1_test.py) · [`Solution0410_SplitArrayLargestSum_Approach2_test.py`](../../../../../../test/python/dp/lc_0410_split_array_largest_sum/Solution0410_SplitArrayLargestSum_Approach2_test.py) · [`Solution0410_SplitArrayLargestSum_Approach3_test.py`](../../../../../../test/python/dp/lc_0410_split_array_largest_sum/Solution0410_SplitArrayLargestSum_Approach3_test.py)

### 🐍 Python 1: Easiest Explained Solution 🚀✨✅ — [`Solution0410_SplitArrayLargestSum_Approach1.py`](./Solution0410_SplitArrayLargestSum_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
When you first see this problem, your brain might try to find the exact splits. You might think, "Should I try splitting here? Or here? What if I use dynamic programming?" This can feel overwhelming because the number of ways to split an array is huge.

The mental trick is to stop trying to find the answer directly.

Instead, change the question. Ask a much simpler, "Yes/No" question:

``"If I set a maximum allowed sum (let's call it X), can I split the array into k bags (or fewer)?"``

This question is much easier to answer. You can just be "greedy":

1) Start with your first bag.

2) Keep stuffing numbers into it.

3) As soon as the next number won't fit without going over the X limit, close that bag and start a new one.

4) At the end, count how many bags you used. If bags_used <= k, the answer is "Yes!"

This "Yes/No" function is exactly what our canFit helper method does.

Now, think about the possible answers for X:

- If you can't do it with a limit of X = 17, you definitely can't do it with X = 16, X = 15, etc.

- If you can do it with a limit of X = 18, you definitely can do it with X = 19, X = 20, etc. (a bigger bag only makes it easier).

This creates a "sorted" range of answers: [No, No, No, No, **Yes**, Yes, Yes, Yes]

We are looking for the very first "Yes". This is a perfect job for Binary Search.
**Approach**

<!-- Describe your approach to solving the problem. -->
1) Define the Search Space: We need to find the smallest possible "largest sum."

    - What's the lowest possible answer? The largest single number in the array. We at least need a bag big enough to hold that one item. (This is our min or low boundary).

    - What's the highest possible answer? The sum of the entire array. This is the case where k=1 and we put everything in one giant bag. (This is our max or high boundary).

2) Binary Search: We will search for our answer in the range [low, high].

    - We pick a mid value from this range. This mid is our "guess" for the maximum allowed sum.

    - We ask our helper function: canFit(nums, mid, k). This translates to: "Hey, can we split the array if no bag is allowed to be larger than mid?"

3) Adjust the Search:

    - If canFit returns true: This mid is a possible answer. But maybe there's an even smaller one that also works. So, we save this answer (soln = mid) and try to find a better one by searching in the left half (max = mid - 1).

    - If canFit returns false: Our mid guess was too small. The bags weren't big enough, and we used too many. We must allow for larger bags. We search in the right half (min = mid + 1).

4) The canFit Helper Function:

    - This is our greedy "bag-filler" function.

    - Start with count = 1 (the first bag) and sum = 0.

    - Loop through each num:

        - If sum + num is larger than our limit (perK, which is the mid from our binary search), we must "close" this bag.

        - Increment the bag count and start the new bag with sum = num.

        - Otherwise, the number fits! Just add it to the current bag's sum.

    - Finally, return count <= k. This tells our binary search if the "guess" worked.

The loop continues until min crosses max, and soln will hold the smallest value for mid that ever returned true.

**Complexity**

- Time complexity: ``O(n log(S))``
    - n is the length of the nums array.
    - $S$ is the sum of all elements in nums.
    - The Binary Search runs in $O(\log(S))$ steps (because our search space is from low to high, where high is $S$).
    - Inside each step of the binary search, we call canFit, which loops through the entire array. This takes $O(n)$ time.
    - Total: $O(n) \cdot O(\log(S))$ = $O(n \cdot \log(S))$.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: ``O(1)``
    - We only use a few extra variables (min, max, soln, mid, count, sum) to store simple numbers.
    - We don't use any extra arrays, data structures, or recursion that depends on the input size.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Similar Problems**

- Painter's Partition Problem
- Allocate Books

_Explanation source: [original post](https://leetcode.com/problems/split-array-largest-sum/solutions/7323755/)_

```python
class Solution0410_SplitArrayLargestSum_Approach1:

    def helper(self, nums:List[int], perK : int, k : int) -> bool:
        count = 1
        sum = 0
        for num in nums:
            if(sum+num>perK):
                count+=1
                sum = num
            else:
                sum += num

        return count <= k

    def splitArray(self, nums: List[int], k: int) -> int:
        high = sum(nums)
        low = max(nums)
        soln = 0
        while(low<=high):
            mid = low + (high-low)//2
            if(self.helper(nums, mid, k)):
                soln = mid
                high = mid-1
            else:
                low = mid + 1

        return soln
```

### 🐍 Python 2: 💯Understanding The Optimal Way🚀& Problem pattern🔥✔| JAVA 🍵| PYTHON🐍 | C++ ©️| JAVASCRIPT✔ — [`Solution0410_SplitArrayLargestSum_Approach2.py`](./Solution0410_SplitArrayLargestSum_Approach2.py)

#### 📝 Explanation

**Intuition**

> To split an array into `k` subarrays such that the largest sum of any subarray is minimized, we use binary search. The key insight is that if a sum `S` is feasible (i.e., the array can be split into `k` subarrays with sums ≤ `S`), then any larger sum is also feasible. This monotonic property allows efficient narrowing down of the minimum feasible `S` using binary search.

---

**Approach**

1. **Binary Search Setup**:
>    - **Low**: Maximum element in the array (smallest possible sum for any subarray).

>    - **High**: Total sum of the array (largest possible sum if the array is not split).

2. **Feasibility Check**:
> - For a candidate sum `mid`, count how many subarrays are needed such that each subarray's sum ≤ `mid`. If this count ≤ `k`, `mid` is feasible.

3. **Adjust Search Range**:
>    - If feasible, try smaller sums.

>    - If not feasible, try larger sums.

---

**Explanation & Why Binary Search**

> - **Monotonicity**: If a sum `S` is feasible, all sums ≥ `S` are feasible. Binary search efficiently finds the minimum feasible `S`.

> - **Efficiency**: Reduces time complexity from O(n^2) to O(n log m), where `m` is the range of possible sums.

---

**Problem Pattern**

> This is a **minimization problem with a monotonic condition**, similar to allocating resources (e.g., minimizing the maximum weight a ship carries).

---

**Complexity**

> - **Time**: $$O(n log m)$$
 where `n` is the array length and `m` is the range of sums.
> - **Space**: $$O(1)$$
 uses constant extra space.

---

**Setting Low and High**

> - **Low**: `max(nums)` (each subarray must be ≥ the largest element).

> - **High**: `sum(nums)` (if not split, the sum is the entire array).

---

**Checking Feasibility**

**For a candidate sum `S`:**
> 1. Traverse the array, accumulating sums.

> 2. Whenever the accumulated sum exceeds `S`, split the subarray and reset the sum.

> 3. Count splits. If splits ≤ `k`, `S` is feasible.

---

**Step-by-Step Example**

**Input**: `nums = [7,2,5,10,8], k = 2`
> 1. **Initial Range**: `low = 10` (max element), `high = 32` (sum).

> 2. **Mid = 21**: Check if feasible. Split into `[7,2,5]` (sum 14), `[10,8]` (sum 18). Splits = 2 ≤ 2 → feasible.

> 3. **Update High**: `high = 20`.

> 4. **Mid = 15**: Splits = 3 > 2 → not feasible.

> 5. **Mid = 18**: Splits = 2 ≤ 2 → feasible.

> 6. **Result**: `18` is the minimal feasible sum.

---

**Key Insights**

> - **Binary Search Efficiency**: Reduces checks from linear to logarithmic.

> - **Feasibility Check**: The minimal splits required must ≤ `k` to allow further splitting into exactly `k` subarrays.

---

**Real-World Example**

> A courier needs to split a delivery route into `k` days, minimizing the longest day's distance. Using this approach ensures the optimal split where the longest day is as short as possible.

---
`Feel free to comment if you guys are having any doubts or problems`

---

**UpVote Please**

---

_Explanation source: [original post](https://leetcode.com/problems/split-array-largest-sum/solutions/6695631/)_

```python
class Solution0410_SplitArrayLargestSum_Approach2:
    def splitArray(self, nums: List[int], k: int) -> int:
        low, high = max(nums), sum(nums)
        ans = high
        while low <= high:
            mid = (low + high) // 2
            if self.is_feasible(nums, mid, k):
                ans = mid
                high = mid - 1
            else:
                low = mid + 1
        return ans

    def is_feasible(self, nums, max_sum, k):
        count = 1
        current_sum = 0
        for num in nums:
            current_sum += num
            if current_sum > max_sum:
                count += 1
                current_sum = num
                if count > k:
                    return False
        return True
```

### 🐍 Python 3: Find minimum largest- Ft. Donald Trump — [`Solution0410_SplitArrayLargestSum_Approach3.py`](./Solution0410_SplitArrayLargestSum_Approach3.py)

#### 📝 Explanation

**Solution – Donald Trump Edition**

- We need to find the minimized largest sum capacity. Nobody wants unnecessary largest sums. Nobody!
- We use **Binary Search!** Very efficient, very smart. The best search, believe me.
- If `largestSum`  works, we go lower (**Venezuela**). If it doesn't, we go higher (**Greenland**).
- We find the minimum possible `largestSum`  and return **LEFTist**. A tremendous victory!

— Donald Trump

**TC:** O(n × log(sum(nums)))
**SC:** O(1)

_Explanation source: [original post](https://leetcode.com/problems/split-array-largest-sum/solutions/8616744/)_

```python
class Solution0410_SplitArrayLargestSum_Approach3:
    def splitArray(self, nums: list[int], k: int) -> int:
        def helper(largestSum):
            total = 0
            count = 1
            for n in nums:
                total+=n
                if total>largestSum:
                    total=n
                    count+=1
                    if count>k:
                        return False
            return True
        left,right = max(nums),sum(nums)
        while left<right:
            mid = left  + ( right-left)//2
            if helper(mid):
                right=mid
            else:
                left = mid+1
        return left
```

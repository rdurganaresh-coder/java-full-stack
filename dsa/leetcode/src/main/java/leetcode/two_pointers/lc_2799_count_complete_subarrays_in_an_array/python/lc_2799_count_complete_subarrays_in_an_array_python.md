[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2799 — Count Complete Subarrays in an Array (Python)

## 📖 Problem Statement

You are given an array `nums` consisting of **positive** integers.

We call a subarray of an array **complete** if the following condition is satisfied:

  * The number of **distinct** elements in the subarray is equal to the number of distinct elements in the whole array.



Return _the number of**complete** subarrays_.

A **subarray** is a contiguous non-empty part of an array.

**Example 1:**
    
    
    **Input:** nums = [1,3,1,2,2]
    **Output:** 4
    **Explanation:** The complete subarrays are the following: [1,3,1,2], [1,3,1,2,2], [3,1,2] and [3,1,2,2].
    

**Example 2:**
    
    
    **Input:** nums = [5,5,5,5]
    **Output:** 10
    **Explanation:** The array consists only of the integer 5, so any subarray is complete. The number of subarrays that we can choose is 10.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 2000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2799_CountCompleteSubarraysInAnArray_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2799_count_complete_subarrays_in_an_array/Solution2799_CountCompleteSubarraysInAnArray_Approach1_test.py) · [`Solution2799_CountCompleteSubarraysInAnArray_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2799_count_complete_subarrays_in_an_array/Solution2799_CountCompleteSubarraysInAnArray_Approach2_test.py) · [`Solution2799_CountCompleteSubarraysInAnArray_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_2799_count_complete_subarrays_in_an_array/Solution2799_CountCompleteSubarraysInAnArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2799_CountCompleteSubarraysInAnArray_Approach1.py`](./Solution2799_CountCompleteSubarraysInAnArray_Approach1.py)

```python
class Solution2799_CountCompleteSubarraysInAnArray_Approach1:
    def countCompleteSubarrays(self, nums: List[int]) -> int:
        res = 0
        cnt = {}
        n = len(nums)
        right = 0
        distinct = len(set(nums))
        for left in range(n):
            if left > 0:
                remove = nums[left - 1]
                cnt[remove] -= 1
                if cnt[remove] == 0:
                    cnt.pop(remove)
            while right < n and len(cnt) < distinct:
                add = nums[right]
                cnt[add] = cnt.get(add, 0) + 1
                right += 1
            if len(cnt) == distinct:
                res += n - right + 1
        return res
```

### 🐍 Python 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2799_CountCompleteSubarraysInAnArray_Approach2.py`](./Solution2799_CountCompleteSubarraysInAnArray_Approach2.py)

#### 📝 Explanation

**Please Note: The above code submission is for `dart` langugage**

----
----

---

**🧠 Intuition**

We are asked to count how many subarrays contain *all* the distinct elements present in the original array. This is similar to the **sliding window** or **substring with all unique characters** type of problem.

We notice that:
- Once a subarray starting at index `i` includes **all distinct elements**, any extension of this subarray to the right will also be valid.
- So, for every valid window ending at `j`, we can contribute `n - j` valid subarrays starting at `i`.

---

**⚙️ Approach**

1. **Count the total number of distinct elements** in `nums` using a `Set`.
2. For each starting index `i`:
   - Initialize a `Set` called `seen` to track the distinct elements in the current subarray.
   - Expand the subarray to the right until the `seen` set size equals `totalDistinct`.
   - When that happens:
     - All subarrays starting at `i` and ending at `j, j+1, ..., n-1` are valid.
     - So, increment the result by `n - j`.
     - Break early since extending further will only increase valid subarrays.

---

**📊 Complexity**

- **Time Complexity:** $$O(n^2)$$
  Outer loop runs `n` times, and in the worst case, the inner loop runs up to `n` times.
  However, early break after matching all distinct elements optimizes the runtime in practice.

- **Space Complexity:** $$O(n)$$
  We use a set `seen` to store distinct elements in a window.

---
 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/count-complete-subarrays-in-an-array/solutions/6682509/)_

```python
class Solution2799_CountCompleteSubarraysInAnArray_Approach2:
    def countCompleteSubarrays(self, nums: List[int]) -> int:
        totalDistinct = len(set(nums))
        n = len(nums)
        count = 0

        for i in range(n):
            seen = set()
            for j in range(i, n):
                seen.add(nums[j])
                if len(seen) == totalDistinct:
                    count += n - j
                    break
        return count
```

### 🐍 Python 3: Bitset+ sliding window||beats 100% — [`Solution2799_CountCompleteSubarraysInAnArray_Approach3.py`](./Solution2799_CountCompleteSubarraysInAnArray_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
bitset count k distinct number as 1st loop
sliding window+ freq count+ counter for number of distinct numbers in window.
Provide a 2-pass solution. C++ & Python are done.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Use `bitset<2001> hasX` to count how many distinct x in `nums`, say `k`.
2. Declare `int freq[2001]={0}, cnt=0, winCnt=0`
3. Use standard sliding window satisfying `condition_k` as follows

where
- do_something_adding(nums[r]): `const int x=nums[r];
            if (freq[x]++==0) winCnt++;`
- condition_k(l):`l<=r && winCnt==k`
- update(cnt): `cnt+=n-r`
- do_something_removing(nums[l]): `if (--freq[nums[l]]==0) winCnt--;`
4. `cnt` is the answer
5.  A slight variant for C++ is added which simplifies the code a little.
6. Python code is made; to find k is to use hashset `set` instead of a loop with bitmask
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(2001)$
**Code||C++ bitset+ sliding window 0ms**

**Sliding window is an important issue**

[similar question LC 992. Please turn on English subtitles if necessary]
The following questions can be solved sliding window:
[3097. Shortest Subarray With OR at Least K II](https://leetcode.com/problems/shortest-subarray-with-or-at-least-k-ii/solutions/6028302/bitsetfreqsliding-window4ms-beats-100/)
[713. Subarray Product Less Than K](https://leetcode.com/problems/subarray-product-less-than-k/solutions/4930759/2c-sliding-windows30ms-beats-9992/)
[2302. Count Subarrays With Score Less Than K](https://leetcode.com/problems/count-subarrays-with-score-less-than-k/solutions/4932340/sliding-windows-like-leetcode-713-44ms-beats-100/)
[2958. Length of Longest Subarray With at Most K Frequency](https://leetcode.com/problems/length-of-longest-subarray-with-at-most-k-frequency/solutions/4935191/sliding-window-hash-map128ms-beats-9978/)
[2962. Count Subarrays Where Max Element Appears at Least K Times
](https://leetcode.com/problems/count-subarrays-where-max-element-appears-at-least-k-times/solutions/4939830/sliding-window-vs-combinatorical-formula-59ms-beats-100/)[992. Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/solutions/4944461/sliding-window-count-subarrays-with-at-most-k-distinct-elements-15ms-beats-99-87/)
[2461. Maximum Sum of Distinct Subarrays With Length K](https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/solutions/6060185/bitset-sliding-window-1ms-beats-99-37/)
[2537. Count the Number of Good Subarrays](https://leetcode.com/problems/count-the-number-of-good-subarrays/solutions/6654889/sliding-windowhashmap59ms-beats-9929-by-p3xr6/)
[76. Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/solutions/4673600/sliding-windows-hash-tables-freq-array-0ms-beats-100/)<- hard
[LC 76. Please turn on English subtitles if necessary]

_Explanation source: [original post](https://leetcode.com/problems/count-complete-subarrays-in-an-array/solutions/6681770/)_

```python
class Solution2799_CountCompleteSubarraysInAnArray_Approach3:
    def countCompleteSubarrays(self, nums: List[int]) -> int:
        n=len(nums)
        k=len(set(nums))
        freq=[0]*2001
        cnt, winCnt, l=0, 0, 0
        for r, x in enumerate(nums):
            if freq[x]==0: winCnt+=1
            freq[x]+=1
            while l<=r and winCnt==k:
                cnt+=n-r
                freq[nums[l]]-=1
                if freq[nums[l]]==0: winCnt-=1
                l+=1
        return cnt
```

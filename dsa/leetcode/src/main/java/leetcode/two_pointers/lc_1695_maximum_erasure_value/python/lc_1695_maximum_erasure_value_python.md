[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1695 — Maximum Erasure Value (Python)

## 📖 Problem Statement

You are given an array of positive integers `nums` and want to erase a subarray containing **unique elements**. The **score** you get by erasing the subarray is equal to the **sum** of its elements.

Return _the**maximum score** you can get by erasing **exactly one** subarray._

An array `b` is called to be a subarray of `a` if it forms a contiguous subsequence of `a`, that is, if it is equal to `a[l],a[l+1],...,a[r]` for some `(l,r)`.

**Example 1:**
    
    
    **Input:** nums = [4,2,4,5,6]
    **Output:** 17
    **Explanation:** The optimal subarray here is [2,4,5,6].
    

**Example 2:**
    
    
    **Input:** nums = [5,2,1,2,5,2,1,2,5]
    **Output:** 8
    **Explanation:** The optimal subarray here is [5,2,1] or [1,2,5].
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1695_MaximumErasureValue_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1695_maximum_erasure_value/Solution1695_MaximumErasureValue_Approach1_test.py) · [`Solution1695_MaximumErasureValue_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1695_maximum_erasure_value/Solution1695_MaximumErasureValue_Approach2_test.py) · [`Solution1695_MaximumErasureValue_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_1695_maximum_erasure_value/Solution1695_MaximumErasureValue_Approach3_test.py)

### 🐍 Python 1: Maximum Erasure Value || Beats 100%  — [`Solution1695_MaximumErasureValue_Approach1.py`](./Solution1695_MaximumErasureValue_Approach1.py)

#### 📝 Explanation

$\textbf{Using HashSet}$

$\text{Time Complexity:}~O(n)$
$\text{Space Complexity:}~O(\text{unique})$

---

$\textbf{Using Boolean Array}$

$\text{Time Complexity:}~O(n)$
$\text{Space Complexity:}~O(1001)$

_Explanation source: [original post](https://leetcode.com/problems/maximum-erasure-value/solutions/6988015/)_

```python
class Solution1695_MaximumErasureValue_Approach1:
    def maximumUniqueSubarray(self, nums: List[int]) -> int:
        res = 0
        cur_sum = 0
        start = 0
        seen = set()

        for end in range(len(nums)):
            while nums[end] in seen:
                seen.remove(nums[start])
                cur_sum -= nums[start]
                start += 1

            cur_sum += nums[end]
            seen.add(nums[end])

            res = max(res, cur_sum)

        return res
```

### 🐍 Python 2: 2 versions of Sliding window+ bitset|beats 100% — [`Solution1695_MaximumErasureValue_Approach2.py`](./Solution1695_MaximumErasureValue_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
A sliding window question. Use bitset to replace hashmap.

2 versions are provided. 1 is moving r & shrinking window; other is the dual version which moves l & extends window.

Python code is made in the 2nd approach.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `n=|nums|`
2. Set `bitset<10001> hasX=0`
3. let `ans=0`, `wsum=0` denote the sum of elements within window
4. Proceed the loop

5. return `ans`
6. a dual version moving l is made which is also fast, 0ms
7. Python code is made in the 2nd approach. Since there is no bitset in Python, the part for checking `hasX` is implemented by a boolean list.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(m)$ where $m=\max(nums)$
**Code||C++ 0ms**

**Sliding window can solve many LC's questions**

the hard question [76. Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/solutions/4673600/sliding-windows-hash-tables-freq-array-0ms-beats-100/) is solved by using sliding window with a suitable container.
[Please turn on the english subtitles if necessary]
**2nd Approach moving l & extending window||0ms**

**Python|162ms Beats 96.52%**

_Explanation source: [original post](https://leetcode.com/problems/maximum-erasure-value/solutions/6988096/)_

```python
class Solution1695_MaximumErasureValue_Approach2:
    def maximumUniqueSubarray(self, nums: List[int]) -> int:
        n=len(nums)
        hasX=[False]*(max(nums)+1)
        ans, wsum=0, 0
        l, r=0, 0
        for l, x in enumerate(nums):
            while r<n and not hasX[(y:=nums[r])]:
                hasX[y]=True
                wsum+=y
                r+=1
            ans=max(ans, wsum)
            hasX[x]=False
            wsum-=x
            if r>=n-1: break
        return ans
```

### 🐍 Python 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution1695_MaximumErasureValue_Approach3.py`](./Solution1695_MaximumErasureValue_Approach3.py)

#### 📝 Explanation

---
----

**✅ **Intuition**

The problem asks for the maximum sum of a subarray where all elements are distinct. This directly suggests using a **sliding window** approach:

* If we ever encounter a duplicate element, we should **shrink** the window from the left until all elements are again unique.

---

**✅ **Approach**

We use:

* A `Set` to track the **current unique elements** in the window.
* Two pointers `left` and `right` to define the window.
* A running sum `currentSum` and a global maximum `maxSum`.

**Step-by-step**:

1. Start both pointers at index 0.
2. Expand the window by moving `right` one step at a time.
3. If `nums[right]` is already in the set:

   * Remove `nums[left]` from the set and subtract it from `currentSum`.
   * Move `left` forward until `nums[right]` can be safely added.
4. Add `nums[right]` to the set and update `currentSum`.
5. Update `maxSum` if needed.
6. Repeat until the end of the array.

---

**✅ **Complexity**

* **Time complexity**:
  $O(n)$
  Each element is added and removed from the set **at most once**.

* **Space complexity**:
  $O(n)$
  In the worst case, the set can store all unique elements from the array.

---

**✅ **Code**

----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/maximum-erasure-value/solutions/6989004/)_

```python
class Solution1695_MaximumErasureValue_Approach3:
    def maximumUniqueSubarray(self, nums):
        seen = set()
        left = 0
        current_sum = 0
        max_sum = 0

        for right in range(len(nums)):
            while nums[right] in seen:
                seen.remove(nums[left])
                current_sum -= nums[left]
                left += 1
            seen.add(nums[right])
            current_sum += nums[right]
            max_sum = max(max_sum, current_sum)

        return max_sum
```

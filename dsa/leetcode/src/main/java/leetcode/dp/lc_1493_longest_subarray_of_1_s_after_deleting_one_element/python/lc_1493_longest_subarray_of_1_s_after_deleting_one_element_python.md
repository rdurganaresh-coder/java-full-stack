[← Back to Dynamic Programming](../../README.md)

# 🧩 #1493 — Longest Subarray of 1's After Deleting One Element (Python)

## 📖 Problem Statement

You are given a binary array `nums`, you should delete **one** element from it.

Return the size of the **longest non-empty subarray** containing only 1's in the resulting array. Return 0 if there is no such **subarray**.

**Example 1:**
    
    
    **Input:** nums = [1,1,0,1]
    **Output:** 3
    **Explanation:** After deleting the number in position 2, [1,1,1] contains 3 numbers with value of 1's.
    

**Example 2:**
    
    
    **Input:** nums = [0,1,1,1,0,1,1,0,1]
    **Output:** 5
    **Explanation:** After deleting the number in position 4, [0,1,1,1,1,1,0,1] longest subarray with value of 1's is [1,1,1,1,1].
    

**Example 3:**
    
    
    **Input:** nums = [1,1,1]
    **Output:** 2
    **Explanation:** You must delete one element.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `nums[i]` is either 0 or 1.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach1_test.py`](../../../../../../test/python/dp/lc_1493_longest_subarray_of_1_s_after_deleting_one_element/Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach1_test.py) · [`Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach2_test.py`](../../../../../../test/python/dp/lc_1493_longest_subarray_of_1_s_after_deleting_one_element/Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach2_test.py) · [`Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach3_test.py`](../../../../../../test/python/dp/lc_1493_longest_subarray_of_1_s_after_deleting_one_element/Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach3_test.py)

### 🐍 Python 1: Longest Subarray | Sliding Window | Most Efficient | Java | C++ | C | C# | Python3 | Go | JS | TS — [`Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach1.py`](./Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- We are asked to find the longest subarray of 1s after deleting exactly one element.
This means we can tolerate at most one zero inside our window.
**Approach**

<!-- Describe your approach to solving the problem. -->
- Use two pointers (left, right) to maintain a sliding window.
- Expand right pointer through the array.
- Count zeros in the window.
- If zeros exceed 1, move left pointer until the window has at most one zero.
- Update the result as right - left (since we must delete one element).
- E.g.: nums = [0,1,1,1,0,1,1,0,1]

**Complexity**

- Time complexity: O (N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O (1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/solutions/7114750/)_

```python
class Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach1:
    def longestSubarray(self, nums: List[int]) -> int:
        left, zeros, res = 0, 0, 0

        for right in range(len(nums)):
            if nums[right] == 0:
                zeros += 1

            while zeros > 1:
                if nums[left] == 0:
                    zeros -= 1
                left += 1

            res = max(res, right - left)

        return res
```

### 🐍 Python 2: Sliding window single loop without if||beats 100% — [`Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach2.py`](./Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done long ago.
Revise it to a code with mininum branches, without if, tenary.
Sliding window in one single loop.
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please turn on the English subtitles if necessary]
1. let `n=|nums|`
2. Initialize `zeros=0, ans=0`
3. Proceed the sliding window with 2 pointers `r, l` as follows

4. return `ans`
5. Add the nested loop version of sliding window for comparison.
6. Python code is added but with if-branch
**Note on std::max**

`std::max` might have branch, depending on the complier. But there is a way to define custom max without branch.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code| single loop ||C++ no if 0ms**

**Code |nested loop version|C++0ms**

_Explanation source: [original post](https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/solutions/7114727/)_

```python
class Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach2:
    def longestSubarray(self, nums: List[int]) -> int:
        n, l, zeros, ans=len(nums), 0, 0, 0
        for r, x in enumerate(nums):
            zeros+=(x==0)
            if zeros>1:
                zeros-=(nums[l]==0)
                l+=1
            ans=max(ans, r-l)
        return ans
```

### 🐍 Python 3: 【Video】Sliding Window Solution — [`Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach3.py`](./Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach3.py)

#### 📝 Explanation

**Intuition**

Using Sliding Window.

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

This problem can be efficiently solved using the sliding window technique.

`max_length` is return value
`last_zero` is the last position we saw `0`. I'll explain why we initilize `-1` later.

**The key idea is to maintain a window that allows at most one zero while traversing the array.**

First of all we find `0` at index `0`. When we find `0`, we will update left pointer with

In this problem, we need to delete exactly one 0 to create the longest subarray consisting of only 1s.

**This means that the sliding window can contain at most one 0.** If the right pointer (R) encounters a 0, and there's already a 0 in the window, there would be two zeros, which violates the rule.

Therefore, when a new 0 is found, we need to treat the previous 0 as deleted and start the window from the position right after it. The position of that previous 0 is stored in `last_zero`.

**Now last_zero is out of between left and right**, so update last_zero like this.

Next

I'll speed up.

**Why we start last_zero with -1?**

Think about this case.

We update left pointer when we find zero with right pointer. When we find 0 at index 2. Let's see what happen if we start last_zero from index 0.

In that case, left should be.

We want whole range because we have only one 0 in the array. The answer should be length 4. But we can't get legnth 4 because left pointer is already at index 1. index 0 is out of the range.

Let's see if we start last_zero with -1.

Update left pointer.

We successfully include index 0 as a part of range between left and right. That's why we will be able to get legnth 4 in the end.

---

⭐️ Point

When number of 0 in the input array is 1, we can return whole range. We start last_zero with -1 to get whole range in the situation,

---

Looks Good!
Let's see solution codes!

---

⭐️ Sliding Window Video.

---

**Complexity**

Based on Python. Other might be different.

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/solutions/6855408/)_

```python
class Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach3:
    def longestSubarray(self, nums: List[int]) -> int:

        left = 0
        max_length = 0
        last_zero = -1

        for right in range(len(nums)):
            if nums[right] == 0:
                left = last_zero + 1
                last_zero = right

            max_length = max(max_length, right - left)

        return max_length
```

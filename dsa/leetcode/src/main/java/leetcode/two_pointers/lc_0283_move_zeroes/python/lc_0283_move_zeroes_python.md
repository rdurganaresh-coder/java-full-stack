[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #283 — Move Zeroes (Python)

## 📖 Problem Statement

Given an integer array `nums`, move all `0`'s to the end of it while maintaining the relative order of the non-zero elements.

**Note** that you must do this in-place without making a copy of the array.

**Example 1:**
    
    
    **Input:** nums = [0,1,0,3,12]
    **Output:** [1,3,12,0,0]
    

**Example 2:**
    
    
    **Input:** nums = [0]
    **Output:** [0]
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-2^31 <= nums[i] <= 2^31 - 1`



**Follow up:** Could you minimize the total number of operations done?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0283_MoveZeroes_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0283_move_zeroes/Solution0283_MoveZeroes_Approach1_test.py) · [`Solution0283_MoveZeroes_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0283_move_zeroes/Solution0283_MoveZeroes_Approach2_test.py) · [`Solution0283_MoveZeroes_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0283_move_zeroes/Solution0283_MoveZeroes_Approach3_test.py)

### 🐍 Python 1: 【Video】Two Pointer Solution — [`Solution0283_MoveZeroes_Approach1.py`](./Solution0283_MoveZeroes_Approach1.py)

#### 📝 Explanation

**Intuition**

Using two pointer to swap two numbers.

---

**Solution Video Link**

**[⭐️ 283. Move Zeros video is available from here](https://youtu.be/BPb0q5J4u-k)**

**Instead of reading this post, you’ll find it much easier to understand the algorithm by watching my video!**

Thank you for your support!

---

**Approach**

We want to move all zeroes to right places. In that case, basically, we have two choice.

---

⭐️ Points

To solve this question

- move all zeros to right places
or
- move all non zero numbers to left places

---
To do that, we use **two pointers**.

First of all, we have `left pointer` and `right pointer` at index `0`. We use the second idea(= move all non zero numbers to left places) above.

Why?

That's because now we have the two pointers at `index 0`, so seem like we can handle algorithm easily if we move non zero numbers to `left` position.

Let's see how it works.

at `index 0`, we have `0` value. In that case, we don't do anything. Move `right pointer` to the next

Now we find `1` which is a non zero number, so it's time to swap left number and right number. In the end,

When we swap two numbers, we move left pointer to the next. And then, move right pointer to the next in the next iteration.

We don't do anything because current number is `0`. Move next.

We find non zero number, swap the left number and right number.

Then move left pointer to the next. In the next iteration move right to the next.

we find non zero number. Swap the left number and right number.

Move left pointer to the next.

Then finish iteration. We successfully move all zeroes to the right places.
And the description says "you must do this in-place without making a copy of the array". We meet the condition the description says.

Easy!😄
Let's see solution codes and step by step algorithm!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. `left = 0`: Initialize a variable `left` to keep track of the position where the next non-zero element will be moved.

2. `for right in range(len(nums)):`: Iterate over the indices of the `nums` list using a `for` loop. `right` represents the index of the current element being processed.

3. `if nums[right] != 0:`: Check if the current element at index `right` is not equal to zero. This condition checks for non-zero elements.

4. `nums[right], nums[left] = nums[left], nums[right]`: If the current element is non-zero, swap it with the element at index `left`. This effectively moves non-zero elements towards the beginning of the list.

5. `left += 1`: Increment the `left` pointer to mark the next position where a non-zero element should be moved.

6. `return nums`: Return the modified `nums` list. Note that this step is not necessary for in-place modifications but might be useful depending on the context of the function's usage.

---

Thank you for reading my post.

---

**My previous video - #14 Longest Common Prefix**

post
https://leetcode.com/problems/longest-common-prefix/solutions/4889247/video-create-prefix-between-2-words/

**[⭐️ 14. Longest Common Prefix video is available from here](https://youtu.be/Dayz6U9c3Ho)**

---

_Explanation source: [original post](https://leetcode.com/problems/move-zeroes/solutions/6743967/)_

```python
class Solution0283_MoveZeroes_Approach1:
    def moveZeroes(self, nums: List[int]) -> None:
        left = 0

        for right in range(len(nums)):
            if nums[right] != 0:
                nums[right], nums[left] = nums[left], nums[right]
                left += 1

        return nums
```

### 🐍 Python 2: 🚀✨ Best Solution Ever! 💡 Easy Implementation💻, Multi-Language 🌍 Your Coding MVP 🏆 — [`Solution0283_MoveZeroes_Approach2.py`](./Solution0283_MoveZeroes_Approach2.py)

#### 📝 Explanation

**💡 Intuition**

The problem requires moving all zeros in the array to the end while maintaining the relative order of the non-zero elements. The simplest way to achieve this is to use a two-pointer technique. One pointer (`nonzero`) tracks the position for the next non-zero number, while the other pointer (`i`) traverses the array.

---

**🔍 Approach**

1. Use two pointers:
   - `nonzero`: Keeps track of the index to place the next non-zero element.
   - `i`: Iterates through the array.
2. Traverse the array:
   - If the current element is non-zero, swap it with the element at the `nonzero` pointer and increment the `nonzero` pointer.
   - Move the `i` pointer forward.
3. At the end of the traversal, all zeros will be shifted to the right, and the relative order of non-zero elements will be preserved.

---

**📊 Complexity**

- **Time complexity**: $$O(n)$$
   We traverse the array once, and swaps take constant time.
- **Space complexity**: $$O(1)$$
   The solution is in-place, requiring no extra space.

---

**🐍 Python**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**☕ Java**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**🔵 C++**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**🔷 C**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**🟨 JavaScript**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**🐹 Go**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**♯ C**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**🌟 Kotlin**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**🌐 TypeScript**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**🍎 Swift**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

_Explanation source: [original post](https://leetcode.com/problems/move-zeroes/solutions/6320438/)_

```python
class Solution0283_MoveZeroes_Approach2:
    def moveZeroes(self, nums: List[int]) -> None:
        nonzero, i = 0, 0  # Initialize pointers
        n = len(nums)
        while i < n:
            if nums[i] != 0:
                # Swap non-zero element with the element at the `nonzero` pointer
                nums[i], nums[nonzero] = nums[nonzero], nums[i]
                nonzero += 1  # Move `nonzero` pointer
            i += 1  # Move `i` pointer
```

### 🐍 Python 3: NeetCode Python — [`Solution0283_MoveZeroes_Approach3.py`](./Solution0283_MoveZeroes_Approach3.py)

```python
class Solution0283_MoveZeroes_Approach3:
    def moveZeroes(self, nums: List[int]) -> None:
        """
        Do not return anything, modify nums in-place instead.
        """
        slow = 0
        for fast in range(len(nums)):
            
            if nums[fast] != 0 and nums[slow] == 0:
                nums[slow], nums[fast] = nums[fast], nums[slow]

            if nums[slow] != 0:
                slow += 1
```

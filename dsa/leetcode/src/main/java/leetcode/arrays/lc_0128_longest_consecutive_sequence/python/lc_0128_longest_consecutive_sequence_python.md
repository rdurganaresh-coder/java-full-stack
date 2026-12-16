[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #128 — Longest Consecutive Sequence (Python)

## 📖 Problem Statement

Given an unsorted array of integers `nums`, return _the length of the longest consecutive elements sequence._

You must write an algorithm that runs in `O(n)` time.

**Example 1:**
    
    
    **Input:** nums = [100,4,200,1,3,2]
    **Output:** 4
    **Explanation:** The longest consecutive elements sequence is [1, 2, 3, 4]. Therefore its length is 4.
    

**Example 2:**
    
    
    **Input:** nums = [0,3,7,2,5,8,4,6,0,1]
    **Output:** 9
    

**Example 3:**
    
    
    **Input:** nums = [1,0,1,2]
    **Output:** 3
    

**Constraints:**

  * `0 <= nums.length <= 10^5`
  * `-10^9 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0128_LongestConsecutiveSequence_Approach1_test.py`](../../../../../../test/python/arrays/lc_0128_longest_consecutive_sequence/Solution0128_LongestConsecutiveSequence_Approach1_test.py) · [`Solution0128_LongestConsecutiveSequence_Approach2_test.py`](../../../../../../test/python/arrays/lc_0128_longest_consecutive_sequence/Solution0128_LongestConsecutiveSequence_Approach2_test.py) · [`Solution0128_LongestConsecutiveSequence_Approach3_test.py`](../../../../../../test/python/arrays/lc_0128_longest_consecutive_sequence/Solution0128_LongestConsecutiveSequence_Approach3_test.py)

### 🐍 Python 1: 【Video】Check n - 1 — [`Solution0128_LongestConsecutiveSequence_Approach1.py`](./Solution0128_LongestConsecutiveSequence_Approach1.py)

#### 📝 Explanation

**Intuition**

Check if current number is a start number of consecutive sequence

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

To understand this question easily, let's sort all numbers.

We should return `4` because there are 4 consecutive sequence from `1` to `4`.

---

Question

How can you know you can start from `1`?

---

Thinking time...

...😅

...😩

...！😃

---

⭐️ Points

My strategy is to check `n - 1`.

For example, if `n` is `4`, `n - 1` is `3`. **We have `3` in the input array. That's why `4` is not start number of consecutive sequence.**

The same reason will apply to `2` and `3`.

For `1`, `n - 1` is `0`. **We don't have `0` in the input array. That's why we know that `1` is start number of consecutive sequence.**

---

Let's see one by one.

We found `100` and `n - 1` is `99`, so `100` is a start number.

After that, we add `1` to `100` which is `101`. We don' have `101` in the input array.

Next, we found `4`. `n - 1` is `3`, we have `3` in the input array, so skip `4`.

Next, we found `200` `n - 1` is `199` which is a start number. But we don't have `201` when we add `1` to `200`.

Next, we found `1` which is a start number.

Add `1` to `1` which is `2`. We have `2`, so longest is now `2`.
Add `1` to `2` which is `3`. We have `3`, so longest is now `3`.
Add `1` to `3` which is `4`. We have `4`, so longest is now `4`.
Add `1` to `4` which is `5`. We don't have `5`, so longest is now `4`.

Let me skip explanation of `2` and `3`. We will skip them because we have `1` and `2` in the input array.

Easy!😆
Let's see solution codes and step by step algorithm!

---

---

**Complexity**

This is based on Python. Other language might be different.

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Convert List to Set**:

   - Convert the list `nums` to a set `num_set` to allow O(1) time complexity for checking the presence of elements. This step ensures that we can quickly determine if a number is part of the sequence.

2. **Initialize the Longest Sequence Length**:

   - Initialize a variable `longest` to keep track of the length of the longest consecutive sequence found so far. Set it to 0 initially.

3. **Iterate Through Each Number in the List**:

   - Iterate through each number `n` in the list `nums`.

4. **Check if Current Number is the Start of a Sequence**:

   - For each number `n`, check if `n - 1` is not in `num_set`. This check determines if `n` is the start of a new sequence. If `n - 1` is not present, it means `n` is the smallest number in the current sequence.

5. **Initialize Length of Current Sequence**:

   - If `n` is the start of a new sequence, initialize a variable `length` to 1. This variable will keep track of the length of the current sequence starting with `n`.

6. **Extend the Current Sequence**:

   - Use a `while` loop to extend the current sequence. While `n + length` is present in `num_set`, increment `length`. This loop continues until the next consecutive number is not found in the set, indicating the end of the current sequence.

7. **Update the Longest Sequence Length**:

   - After determining the length of the current sequence, update `longest` by taking the maximum of `longest` and `length`. This ensures that `longest` always holds the length of the longest consecutive sequence found so far.

8. **Return the Result**:

   - After iterating through all numbers in the list, return `longest`, which now holds the length of the longest consecutive sequence.

---

**⭐️ Subscribe URL**

**⭐️ Related Video**

**3 Longest Substring Without Repeating Characters**

_Explanation source: [original post](https://leetcode.com/problems/longest-consecutive-sequence/solutions/6398280/)_

```python
class Solution0128_LongestConsecutiveSequence_Approach1:
    def longestConsecutive(self, nums: List[int]) -> int:
        num_set = set(nums)
        longest = 0

        for n in num_set:
            if n - 1 not in num_set:
                length = 1

                while n + length in num_set:
                    length += 1

                longest = max(longest, length)

        return longest
```

### 🐍 Python 2: 3 solutions - Clean & Concise — [`Solution0128_LongestConsecutiveSequence_Approach2.py`](./Solution0128_LongestConsecutiveSequence_Approach2.py)

#### 📝 Explanation

**✔️ Solution 1: Sorting then check consecutive elements**

Complexity:
- Time: `O(NlogN)`, where `N` is length of `nums` array
- Space: `O(sorting(N))`, HeapSort can take O(1) in space complexity.

---
**✔️ Solution 2: Top down DP**

Complexity:
- Time: `O(N)`, where `N` is length of `nums` array
- Space: `O(N)`

---
**✔️ Solution 3: Find the left most of the consecutive subsequence then expand the right side**

Complexity:
- Time: `O(N)`, where `N` is length of `nums` array
- Space: `O(N)`

_Explanation source: [original post](https://leetcode.com/problems/longest-consecutive-sequence/solutions/1254566/)_

```python
class Solution0128_LongestConsecutiveSequence_Approach2:
    def longestConsecutive(self, nums: List[int]) -> int:
        if not nums:
            return 0

        nums.sort()
        ans = 1
        consecutive_size = 1
        for i in range(1, len(nums)):
            if nums[i-1] == nums[i]: continue
            if nums[i-1] + 1 == nums[i]:
                consecutive_size += 1
            else:
                ans = max(ans, consecutive_size)
                consecutive_size = 1

        ans = max(ans, consecutive_size)
        return ans
```

### 🐍 Python 3: NeetCode Python — [`Solution0128_LongestConsecutiveSequence_Approach3.py`](./Solution0128_LongestConsecutiveSequence_Approach3.py)

```python
class Solution0128_LongestConsecutiveSequence_Approach3:
    def longestConsecutive(self, nums: List[int]) -> int:
        numSet = set(nums)
        longest = 0

        for n in numSet:
            # check if its the start of a sequence
            if (n - 1) not in numSet:
                length = 1
                while (n + length) in numSet:
                    length += 1
                longest = max(length, longest)
        return longest
```

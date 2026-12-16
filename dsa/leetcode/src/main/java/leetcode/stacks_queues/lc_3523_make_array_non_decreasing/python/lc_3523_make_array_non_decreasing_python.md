[← Back to Stacks & Queues](../../README.md)

# 🧩 #3523 — Make Array Non-decreasing (Python)

## 📖 Problem Statement

You are given an integer array `nums`. In one operation, you can select a subarray and replace it with a single element equal to its **maximum** value.

Return the **maximum possible size** of the array after performing zero or more operations such that the resulting array is **non-decreasing**.

**Example 1:**

**Input:** nums = [4,2,5,3,5]

**Output:** 3

**Explanation:**

One way to achieve the maximum size is:

  1. Replace subarray `nums[1..2] = [2, 5]` with `5` → `[4, 5, 3, 5]`.
  2. Replace subarray `nums[2..3] = [3, 5]` with `5` → `[4, 5, 5]`.



The final array `[4, 5, 5]` is non-decreasing with size 3.

**Example 2:**

**Input:** nums = [1,2,3]

**Output:** 3

**Explanation:**

No operation is needed as the array `[1,2,3]` is already non-decreasing.

**Constraints:**

  * `1 <= nums.length <= 2 * 10^5`
  * `1 <= nums[i] <= 2 * 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3523_MakeArrayNonDecreasing_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_3523_make_array_non_decreasing/Solution3523_MakeArrayNonDecreasing_Approach1_test.py) · [`Solution3523_MakeArrayNonDecreasing_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_3523_make_array_non_decreasing/Solution3523_MakeArrayNonDecreasing_Approach2_test.py) · [`Solution3523_MakeArrayNonDecreasing_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_3523_make_array_non_decreasing/Solution3523_MakeArrayNonDecreasing_Approach3_test.py)

### 🐍 Python 1: ⌛📌1-LINER🍨|| ✅💻SUPER SIMPLE SOLUTION🗝️|| BEATS 💯【C++/Java/Py3/Js】⭕💌 — [`Solution3523_MakeArrayNonDecreasing_Approach1.py`](./Solution3523_MakeArrayNonDecreasing_Approach1.py)

#### 📝 Explanation

**📘 Problem Summary**

You are given an array `nums[]`.
You can perform the following operation **zero or more times**:

> Choose a **subarray** and replace it with its **maximum element**.

Your task is to return the **maximum possible size** of a **non-decreasing subsequence** from `nums` after applying any number of such operations.

---

**🧠 Intuition**

If we think deeply, any operation that replaces a subarray with its max **shrinks** the array but **never violates the non-decreasing order**—in fact, it can help **preserve or improve it**.

Thus, the optimal move is to **pick as many elements in non-decreasing order** as possible in one pass — simulating the result after all optimal operations are performed.
---
**🧩 Approach**

1. Initialize:
   - `prev = -∞` (to track the last element in our non-decreasing sequence).
   - `count = 0` (length of the resulting sequence).

2. Loop over each element `num` in `nums`:
   - If `num >= prev`, include it in our answer.
   - Update `prev = num` and increment `count`.

3. Done!

---

**⏱️ Complexity**

- **Time Complexity:** `O(n)` — one pass through the array.
- **Space Complexity:** `O(1)` — just a few variables.

---

**💻 Code Implementations**

---

**✅ Example**

---

_Explanation source: [original post](https://leetcode.com/problems/make-array-non-decreasing/solutions/6669362/)_

```python
class Solution3523_MakeArrayNonDecreasing_Approach1:
    def maximumPossibleSize(self, nums):
        prev, size = -1, 0; [((prev := num), (size := size + 1)) for num in nums if num >= prev]; return size
```

### 🐍 Python 2: Stack based approach✅🔥✅ | full explanation beginner friendly solution — [`Solution3523_MakeArrayNonDecreasing_Approach2.py`](./Solution3523_MakeArrayNonDecreasing_Approach2.py)

#### 📝 Explanation

**Intuition**

We want to create the largest possible sequence from the input array by removing or merging elements when the order is not increasing.

**Approach**

**Approach**

1. Use a **stack** to store numbers in **non-decreasing order**.
2. Loop through each number in the input list:
   - If the current number is **smaller** than the top of the stack, **skip it**.
   - Otherwise, **add it to the stack**.
3. After processing all numbers, the **size of the stack** is the result.

**Complexity**

- Time complexity:$$O(n)$$
- Space Complexity: O(n)

**Updated answer**

Credit @danieljhkim

_Explanation source: [original post](https://leetcode.com/problems/make-array-non-decreasing/solutions/6668679/)_

```python
class Solution3523_MakeArrayNonDecreasing_Approach2:
    def maximumPossibleSize(self, nums: List[int]) -> int:
        stack = []

        for num in nums:
            if stack and num < stack[-1]:
                continue  # Skip smaller numbers
            stack.append(num)

        return len(stack)
```

### 🐍 Python 3: 10 line python solution, beginner friendly optimal approach!🌟 — [`Solution3523_MakeArrayNonDecreasing_Approach3.py`](./Solution3523_MakeArrayNonDecreasing_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The goal is to make the array non-decreasing with the maximum possible size.
Since we are allowed to merge subarrays into their maximum element, anytime an element decreases compared to the previous one, we need to think of merging.
Thus, we should reduce the size by one whenever we see a decreasing pair.

**Approach**

<!-- Describe your approach to solving the problem. -->
- Initialize the answer as the original size of the array.
- Use two pointers:
    - oldI to track the last "good" (non-decreasing) element.
    - i to traverse through the array.
- If nums[i] >= nums[oldI], it means the array is still non-decreasing — move forward.
- Otherwise (a decrease), it implies we need to merge elements, so decrease the count of elements (ans -= 1).
- Continue this till the end of the array.
- Finally, return the updated size.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
"O(n), reason: (We traverse the array once.)"
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
"O(1), reason: (We use only a few extra variables.)"

_Explanation source: [original post](https://leetcode.com/problems/make-array-non-decreasing/solutions/6692748/)_

```python
class Solution3523_MakeArrayNonDecreasing_Approach3:
    def maximumPossibleSize(self, nums: List[int]) -> int:

        ans=len(nums)
        i=1
        oldI = 0
        while(i<len(nums)):
            if(nums[i]>=nums[oldI]):
                i+=1;
                oldI=i-1;
                pass
            else:
                ans-=1
                i+=1
        return ans
```

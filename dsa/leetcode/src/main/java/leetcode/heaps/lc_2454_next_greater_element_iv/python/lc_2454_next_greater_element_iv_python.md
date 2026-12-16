[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2454 — Next Greater Element IV (Python)

## 📖 Problem Statement

You are given a **0-indexed** array of non-negative integers `nums`. For each integer in `nums`, you must find its respective **second greater** integer.

The **second greater** integer of `nums[i]` is `nums[j]` such that:

  * `j > i`
  * `nums[j] > nums[i]`
  * There exists **exactly one** index `k` such that `nums[k] > nums[i]` and `i < k < j`.



If there is no such `nums[j]`, the second greater integer is considered to be `-1`.

  * For example, in the array `[1, 2, 4, 3]`, the second greater integer of `1` is `4`, `2` is `3`, and that of `3` and `4` is `-1`.



Return _an integer array_`answer` _, where_`answer[i]`_is the second greater integer of_`nums[i]`_._

**Example 1:**
    
    
    **Input:** nums = [2,4,0,9,6]
    **Output:** [9,6,6,-1,-1]
    **Explanation:**
    0th index: 4 is the first integer greater than 2, and 9 is the second integer greater than 2, to the right of 2.
    1st index: 9 is the first, and 6 is the second integer greater than 4, to the right of 4.
    2nd index: 9 is the first, and 6 is the second integer greater than 0, to the right of 0.
    3rd index: There is no integer greater than 9 to its right, so the second greater integer is considered to be -1.
    4th index: There is no integer greater than 6 to its right, so the second greater integer is considered to be -1.
    Thus, we return [9,6,6,-1,-1].
    

**Example 2:**
    
    
    **Input:** nums = [3,3]
    **Output:** [-1,-1]
    **Explanation:**
    We return [-1,-1] since neither integer has any integer greater than it.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2454_NextGreaterElementIv_Approach1_test.py`](../../../../../../test/python/heaps/lc_2454_next_greater_element_iv/Solution2454_NextGreaterElementIv_Approach1_test.py) · [`Solution2454_NextGreaterElementIv_Approach2_test.py`](../../../../../../test/python/heaps/lc_2454_next_greater_element_iv/Solution2454_NextGreaterElementIv_Approach2_test.py) · [`Solution2454_NextGreaterElementIv_Approach3_test.py`](../../../../../../test/python/heaps/lc_2454_next_greater_element_iv/Solution2454_NextGreaterElementIv_Approach3_test.py)

### 🐍 Python 1: Runtime beats 96.41% [EXPLAINED] — [`Solution2454_NextGreaterElementIv_Approach1.py`](./Solution2454_NextGreaterElementIv_Approach1.py)

#### 📝 Explanation

**Intuition**

Find two numbers greater than each element in the array: the "first greater" and the "second greater," both appearing after the current index. Using stacks helps us track these efficiently as we move through the array from left to right.

**Approach**

Use three stacks to track indices of elements for the "first greater" and "second greater" comparisons as we iterate once through the array, updating results when conditions are met.

**Complexity**

- Time complexity:
O(n): Each element is pushed and popped from the stacks at most once.

- Space complexity:
O(n): Stacks and result array store indices for up to all elements.

_Explanation source: [original post](https://leetcode.com/problems/next-greater-element-iv/solutions/6187705/)_

```python
class Solution2454_NextGreaterElementIv_Approach1:
    def secondGreaterElement(self, nums):
        n = len(nums)
        result = [-1] * n
        first_stack, second_stack, temp_stack = [], [], []

        for i in range(n):
            while second_stack and nums[second_stack[-1]] < nums[i]:
                result[second_stack.pop()] = nums[i]

            while first_stack and nums[first_stack[-1]] < nums[i]:
                temp_stack.append(first_stack.pop())

            while temp_stack:
                second_stack.append(temp_stack.pop())

            first_stack.append(i)

        return result
```

### 🐍 Python 2: Efficient Second Greater Element Search Using Monotonic and Regular Queues — [`Solution2454_NextGreaterElementIv_Approach2.py`](./Solution2454_NextGreaterElementIv_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(n) — Each index is added and removed at most once from both queues.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n) — For storing the queues and result array.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/next-greater-element-iv/solutions/6909311/)_

```python
class Solution2454_NextGreaterElementIv_Approach2:
    def secondGreaterElement(self, nums: List[int]) -> List[int]:
        m = len(nums)
        res = [-1] * m
        q = deque()
        q2 = []

        # 2 4 0 9 6
        # first greater integer
        # 4 9 9 -1 -1
        # second greater integer

        for i, num in enumerate(nums):
            while q2 and nums[q2[-1]] < num:
                idx = q2.pop()
                res[idx] = num

            temp = []
            while q and nums[q[-1]] < num:
                idx = q.pop()
                temp.append(idx)

            for _ in reversed(temp):
                q2.append(_)

            q.append(i)

        return res
```

### 🐍 Python 3: [ Easy Solution Python ] || Using two stacks — [`Solution2454_NextGreaterElementIv_Approach3.py`](./Solution2454_NextGreaterElementIv_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/next-greater-element-iv/solutions/6838744/)_

```python
class Solution2454_NextGreaterElementIv_Approach3:
    def secondGreaterElement(self, nums: List[int]) -> List[int]:
        n = len(nums)
        res = [-1] * n
        s1,s2,temp = [],[],[]

        for i,num in enumerate(nums):
            while s2 and nums[s2[-1]] < num:
                res[s2.pop()] = num

            while s1 and nums[s1[-1]] < num:
                temp.append(s1.pop())

            while temp:
                s2.append(temp.pop())
            s1.append(i)
        return res
```

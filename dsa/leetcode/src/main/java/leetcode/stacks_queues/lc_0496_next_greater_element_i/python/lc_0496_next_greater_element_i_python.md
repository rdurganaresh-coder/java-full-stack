[← Back to Stacks & Queues](../../README.md)

# 🧩 #496 — Next Greater Element I (Python)

## 📖 Problem Statement

The **next greater element** of some element `x` in an array is the **first greater** element that is **to the right** of `x` in the same array.

You are given two **distinct 0-indexed** integer arrays `nums1` and `nums2`, where `nums1` is a subset of `nums2`.

For each `0 <= i < nums1.length`, find the index `j` such that `nums1[i] == nums2[j]` and determine the **next greater element** of `nums2[j]` in `nums2`. If there is no next greater element, then the answer for this query is `-1`.

Return _an array_`ans` _of length_`nums1.length` _such that_`ans[i]`_is the**next greater element** as described above._

**Example 1:**
    
    
    **Input:** nums1 = [4,1,2], nums2 = [1,3,4,2]
    **Output:** [-1,3,-1]
    **Explanation:** The next greater element for each value of nums1 is as follows:
    - 4 is underlined in nums2 = [1,3,_4_ ,2]. There is no next greater element, so the answer is -1.
    - 1 is underlined in nums2 = [_1_ ,3,4,2]. The next greater element is 3.
    - 2 is underlined in nums2 = [1,3,4,_2_]. There is no next greater element, so the answer is -1.
    

**Example 2:**
    
    
    **Input:** nums1 = [2,4], nums2 = [1,2,3,4]
    **Output:** [3,-1]
    **Explanation:** The next greater element for each value of nums1 is as follows:
    - 2 is underlined in nums2 = [1,_2_ ,3,4]. The next greater element is 3.
    - 4 is underlined in nums2 = [1,2,3,_4_]. There is no next greater element, so the answer is -1.
    

**Constraints:**

  * `1 <= nums1.length <= nums2.length <= 1000`
  * `0 <= nums1[i], nums2[i] <= 10^4`
  * All integers in `nums1` and `nums2` are **unique**.
  * All the integers of `nums1` also appear in `nums2`.



**Follow up:** Could you find an `O(nums1.length + nums2.length)` solution?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0496_NextGreaterElementI_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_0496_next_greater_element_i/Solution0496_NextGreaterElementI_Approach1_test.py) · [`Solution0496_NextGreaterElementI_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_0496_next_greater_element_i/Solution0496_NextGreaterElementI_Approach2_test.py)

### 🐍 Python 1: 【Video】Brute Force & Monotonic Stack — [`Solution0496_NextGreaterElementI_Approach1.py`](./Solution0496_NextGreaterElementI_Approach1.py)

#### 📝 Explanation

**Solution Video Link**

**[⭐️ 496. Next Greater Element I video is available from here](https://youtu.be/W44bZsslWcg)**

**You can understand my solution with visualization and I have more +450 videos for technical interviews including System Design.**

Thank you for your support!

---

**Approach**

First of all, let me summrize what we have to do.

1. Process each element of nums1
2. For each element, identify its position in nums2
3. From that position onward, find the first greater element

**Solution 1**

This is Brute force solution.

**Complexity**

- Time complexity: $$O(m * n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$ except `res`.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

**Solution 2**

The problem with the brute force solution is that for every number in nums1, it starts checking from index 0 of nums2 to find the target number, which makes the algorithm inefficient.

Since we know that nums1 is a subset of nums2, I wondered if we could instead loop through nums2 once and look for the next greater element as we go.

Let’s think about this with a small input example.

It’s obvious that 3 maps to -1 since there are no numbers to its right. It’s also obvious that 1 maps to 3. In this case, the next greater element is easy to find because 3 is right next to it at index 2.

But what about 2 at index 0? Its next greater element is 3, but since there’s a 1 in between, the distance is greater. In this case, we need to hold onto 2 and only process it when we eventually reach 3.

In other words, for numbers where the next greater element isn’t immediately found, we have to keep them for later and compare again when new numbers are encountered as the loop progresses.

In this situation, can you think of an appropriate data structure? In my strategy, I use a stack.

**How it works**

Since nums1 is a subet of nums2, we only use nums2.

When stack is empty, we just push current number into stack.

Next

We have 2 in stack. In that case, compare current number with top of stack and if current number is greater than to of stack, current number is next greater element for top of stack.

In this case, top of stack is greater than current number, so just push current number into stack.

Next

We found 3, compare 3 with 1. 3 is greater than 1, that means 3 is next greater element for 1. In that case, pop top of stack and keep 1 and 3 combination with hashmap.

We continue to compare 3 with 2. 3 is greater than 2, so 3 is next greater element for 2.

Now stack is empty. Push 3 into stack.

Then finish iteration. We have to return a result like this.

So iterate through nums1 and find numbers in hashmap which has next greater elements. For 3, we don't have key. In that case, return -1.

The stack has numbers with descending order for this question. Sometimes we need stack with ascending order. We call this kind of stack monotonic stack.

similar problem: daily temperature
https://leetcode.com/problems/daily-temperatures/solutions/6027677/video-stack-solution-python-javascript-java-c/

---

**Complexity**

- Time complexity: $$O(m + n)$$
m is length of nums2
n is length of nums1

- Space complexity: $$O(m)$$ execpt returned array.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

_Explanation source: [original post](https://leetcode.com/problems/next-greater-element-i/solutions/7527470/)_

```python
class Solution0496_NextGreaterElementI_Approach1:
    def nextGreaterElement(self, nums1: List[int], nums2: List[int]) -> List[int]:
        res = []

        for target in nums1:
            ng = -1
            target_found = False

            for num in nums2:
                if num == target:
                    target_found = True
                elif target_found:
                    if num > target:
                        ng = num
                        break

            res.append(ng)

        return res
```

### 🐍 Python 2: NeetCode Python — [`Solution0496_NextGreaterElementI_Approach2.py`](./Solution0496_NextGreaterElementI_Approach2.py)

```python
class Solution0496_NextGreaterElementI_Approach2:
    def nextGreaterElement(self, nums1: List[int], nums2: List[int]) -> List[int]:

        # O (n + m)
        nums1Idx = { n:i for i, n in enumerate(nums1) }
        res = [-1] * len(nums1)

        stack = []
        for i in range(len(nums2)):
            cur = nums2[i]

            # while stack exists and current is greater than the top of the stack
            while stack and cur > stack[-1]:
                val = stack.pop() # take top val
                idx = nums1Idx[val]
                res[idx] = cur

            if cur in nums1Idx:
                stack.append(cur)
        
        return res
    
    
        # O (n * m)
        nums1Idx = { n:i for i, n in enumerate(nums1) }
        res = [-1] * len(nums1)
        
        for i in range(len(nums2)):
            if nums2[i] not in nums1Idx:
                continue
            for j in range(i + 1, len(nums2)):
                if nums2[j] > nums2[i]:
                    idx = nums1Idx[nums2[i]]
                    res[idx] = nums2[j]
                    break
        
        return res
```

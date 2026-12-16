[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #485 — Max Consecutive Ones (Python)

## 📖 Problem Statement

Given a binary array `nums`, return _the maximum number of consecutive_`1` _'s in the array_.

**Example 1:**
    
    
    **Input:** nums = [1,1,0,1,1,1]
    **Output:** 3
    **Explanation:** The first two digits or the last three digits are consecutive 1s. The maximum number of consecutive 1s is 3.
    

**Example 2:**
    
    
    **Input:** nums = [1,0,1,1,0,1]
    **Output:** 2
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `nums[i]` is either `0` or `1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0485_MaxConsecutiveOnes_Approach1_test.py`](../../../../../../test/python/arrays/lc_0485_max_consecutive_ones/Solution0485_MaxConsecutiveOnes_Approach1_test.py) · [`Solution0485_MaxConsecutiveOnes_Approach2_test.py`](../../../../../../test/python/arrays/lc_0485_max_consecutive_ones/Solution0485_MaxConsecutiveOnes_Approach2_test.py)

### 🐍 Python 1: 【Video】Simple counting and Sliding Window - 2 solutions — [`Solution0485_MaxConsecutiveOnes_Approach1.py`](./Solution0485_MaxConsecutiveOnes_Approach1.py)

#### 📝 Explanation

**Intuition**

Just counting 1

---

**Solution Video**

If you don't understand my language, please click the gear icon in the bottom-right corner, select Audio Track, and choose English. (I usually create videos in English)

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

I'll show you two ways to solve this question.

**Solution 1**

Simply, if we count `1` from index `0` until we find `0`, we will find max consecutive ones.

We have two variables.

`res` is return value
`count` is current consecutive ones

**At index 0, we found `1`. Add `1` to `count`, then update `res` if `count` is larger than `res`.**

Next

At index `3`, we found `0`. In that case, we should stop counting ones. From next `1`, it will be a new start to count, so we reset `count` to `0`.

Next, I'll speed up.

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Solution 2**

Actually, it's almost the same idea of solution 1. We will apply sliding window concept to this question.

When right pointer found `1`, just update `res` with

At index `0`.

Now, right pointer found `0`. In that case, we can't count consecutive ones. That's why we move left pointer to the position of `right + 1`.

Next

---

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/max-consecutive-ones/solutions/6841744/)_

```python
class Solution0485_MaxConsecutiveOnes_Approach1:
    def findMaxConsecutiveOnes(self, nums: List[int]) -> int:
        res = 0
        count = 0

        for n in nums:
            if n == 0:
                count = 0
            else:
                count += 1

            if res < count:
                res = count

        return res
```

### 🐍 Python 2: ✅ One Line Solution — [`Solution0485_MaxConsecutiveOnes_Approach2.py`](./Solution0485_MaxConsecutiveOnes_Approach2.py)

#### 📝 Explanation

**Code #1**

Time complexity: $$O(n)$$. Space complexity: $$O(1)$$.

**Code #2**

Time complexity: $$O(n)$$. Space complexity: $$O(1)$$.

**Code #3**

Time complexity: $$O(n)$$. Space complexity: $$O(n)$$.

_Explanation source: [original post](https://leetcode.com/problems/max-consecutive-ones/solutions/8504062/)_

```python
class Solution0485_MaxConsecutiveOnes_Approach2:
    def findMaxConsecutiveOnes(self, a: List[int]) -> int:
        return max(accumulate(a,lambda q,v:q*v+v))
```

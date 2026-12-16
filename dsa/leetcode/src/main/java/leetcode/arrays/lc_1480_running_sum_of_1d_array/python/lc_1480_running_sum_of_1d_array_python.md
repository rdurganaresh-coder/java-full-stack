[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1480 — Running Sum of 1d Array (Python)

## 📖 Problem Statement

Given an array `nums`. We define a running sum of an array as `runningSum[i] = sum(nums[0]…nums[i])`.

Return the running sum of `nums`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** [1,3,6,10]
    **Explanation:** Running sum is obtained as follows: [1, 1+2, 1+2+3, 1+2+3+4].

**Example 2:**
    
    
    **Input:** nums = [1,1,1,1,1]
    **Output:** [1,2,3,4,5]
    **Explanation:** Running sum is obtained as follows: [1, 1+1, 1+1+1, 1+1+1+1, 1+1+1+1+1].

**Example 3:**
    
    
    **Input:** nums = [3,1,2,10,1]
    **Output:** [3,4,6,16,17]
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `-10^6 <= nums[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1480_RunningSumOf1dArray_Approach1_test.py`](../../../../../../test/python/arrays/lc_1480_running_sum_of_1d_array/Solution1480_RunningSumOf1dArray_Approach1_test.py) · [`Solution1480_RunningSumOf1dArray_Approach2_test.py`](../../../../../../test/python/arrays/lc_1480_running_sum_of_1d_array/Solution1480_RunningSumOf1dArray_Approach2_test.py)

### 🐍 Python 1: 🚀Best Optimal Solution | Beats 100% | Java | C++ | Python | JavaScript — [`Solution1480_RunningSumOf1dArray_Approach1.py`](./Solution1480_RunningSumOf1dArray_Approach1.py)

#### 📝 Explanation

**🧠 Intuition**

The **running sum** of an array means that every element becomes the **sum of itself and all previous elements**.

Mathematically:

Example:

Running sum:

Result:

---

**⚙️ Approach**

Instead of creating a new array, we can compute the running sum **directly in the same array (in-place)**.

Key idea:

Every element adds the **previous cumulative sum**.

So we start from index `1` and keep updating.

---

**Step-by-step Example**

Start from `i = 1`.

Iteration 1:

Array becomes:

---

Iteration 2:

Array becomes:

---

Iteration 3:

Final result:

---

**⏱️ Complexity Analysis**

**Time Complexity**

We traverse the array once.

---

**Space Complexity**

The computation is done **in-place** without extra memory.

---

**💻 Code**

---

**✅ Key Idea**

Each element stores the **sum of itself and the previous cumulative sum**.

So we simply add the previous element to the current element while iterating once.

---

_Explanation source: [original post](https://leetcode.com/problems/running-sum-of-1d-array/solutions/7649951/)_

```python
class Solution1480_RunningSumOf1dArray_Approach1:
    def runningSum(self, nums):

        for i in range(1, len(nums)):
            nums[i] += nums[i - 1]

        return nums
```

### 🐍 Python 2: 😼 O(n) 3 Approaches from Worst to Best fully explained — [`Solution1480_RunningSumOf1dArray_Approach2.py`](./Solution1480_RunningSumOf1dArray_Approach2.py)

#### 📝 Explanation

**1 Brute Force**

For every index `i`, calculate the sum from `nums[0]` to `nums[i]` from scratch.

For `[1,2,3,4]`:

- **Time Complexity:** $O(n^2)$
- **Space Complexity:** $O(n)$

**Idea 1**

For index `i`, the previous running sum already contains:

$$
nums[0] + nums[1] + \dots + nums[i-1]
$$

So we only need to add `nums[i]`:

$$
runningSum[i] = runningSum[i-1] + nums[i]
$$

**2 Prefix Sum Array**

Store each running sum in a separate result array.

- **Time Complexity:** $O(n)$
- **Space Complexity:** $O(n)$

**Idea 2**

After using `nums[i]`, we never need its original value again.

So the input array itself can store the running sums:

**3 In-Place Prefix Sum**

Starting from index `1`, add the previous running sum directly into the current element.

- **Time Complexity:** $O(n)$
- **Space Complexity:** $O(1)$

**Please Upvote**

_It helps a lot_

_Explanation source: [original post](https://leetcode.com/problems/running-sum-of-1d-array/solutions/8540256/)_

```python
class Solution1480_RunningSumOf1dArray_Approach2:
    def runningSum(self, nums):
        # Intuition: recalculate each prefix
        n = len(nums)
        r = [0] * n

        for i in range(n):
            for j in range(i + 1):
                r[i] += nums[j]
        return r
```

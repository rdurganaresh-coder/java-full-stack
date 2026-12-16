[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1389 — Create Target Array in the Given Order (Python)

## 📖 Problem Statement

Given two arrays of integers `nums` and `index`. Your task is to create _target_ array under the following rules:

  * Initially _target_ array is empty.
  * From left to right read nums[i] and index[i], insert at index `index[i]` the value `nums[i]` in  _target_ array.
  * Repeat the previous step until there are no elements to read in `nums` and `index.`



Return the _target_ array.

It is guaranteed that the insertion operations will be valid.

**Example 1:**
    
    
    **Input:** nums = [0,1,2,3,4], index = [0,1,2,2,1]
    **Output:** [0,4,1,3,2]
    **Explanation:**
    nums       index     target
    0            0        [0]
    1            1        [0,1]
    2            2        [0,1,2]
    3            2        [0,1,3,2]
    4            1        [0,4,1,3,2]
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4,0], index = [0,1,2,3,0]
    **Output:** [0,1,2,3,4]
    **Explanation:**
    nums       index     target
    1            0        [1]
    2            1        [1,2]
    3            2        [1,2,3]
    4            3        [1,2,3,4]
    0            0        [0,1,2,3,4]
    

**Example 3:**
    
    
    **Input:** nums = [1], index = [0]
    **Output:** [1]
    

**Constraints:**

  * `1 <= nums.length, index.length <= 100`
  * `nums.length == index.length`
  * `0 <= nums[i] <= 100`
  * `0 <= index[i] <= i`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1389_CreateTargetArrayInTheGivenOrder_test.py`](../../../../../../test/python/arrays/lc_1389_create_target_array_in_the_given_order/Solution1389_CreateTargetArrayInTheGivenOrder_test.py)

### 🐍 Python 1: ✅ Clean & Simple | 🚀 Beats 100% | 🧼 4-Line Python | 👶 Beginner-Friendly | 💡 Easy Explanation — [`Solution1389_CreateTargetArrayInTheGivenOrder.py`](./Solution1389_CreateTargetArrayInTheGivenOrder.py)

#### 📝 Explanation

**Intuition**

This problem asks us to build a target array by inserting elements at specific positions. We start with an empty array and for each element in nums, we insert it at the position specified by the corresponding index value. The `insert()` method shifts existing elements to the right when inserting at a given position.

**Approach**

We'll use a sequential insertion strategy:
1. **Initialize empty array**: Start with an empty target list
2. **Sequential processing**: For each element in nums (with its corresponding index)
3. **Dynamic insertion**: Use `insert(index[i], nums[i])` to place the element at the specified position
4. **Automatic shifting**: The insert method handles shifting existing elements to accommodate new insertions
5. **Progressive building**: The array grows with each insertion operation

This approach builds the target array step by step, maintaining the insertion order specified by the index array.

**Complexity**

- Time complexity: $$O(n^2)$$
  Where n is the length of nums. Each insert operation takes O(n) time in worst case due to shifting elements.

- Space complexity: $$O(n)$$
  We create a target array that will ultimately contain n elements.

_Explanation source: [original post](https://leetcode.com/problems/create-target-array-in-the-given-order/solutions/7201332/)_

```python
class Solution1389_CreateTargetArrayInTheGivenOrder(object):
    def createTargetArray(self, nums, index):
        target = []
        for i in range(len(nums)):
            target.insert(index[i], nums[i])
        return target
```

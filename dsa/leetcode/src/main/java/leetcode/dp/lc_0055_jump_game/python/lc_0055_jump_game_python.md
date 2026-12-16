[← Back to Dynamic Programming](../../README.md)

# 🧩 #55 — Jump Game (Python)

## 📖 Problem Statement

You are given an integer array `nums`. You are initially positioned at the array's **first index** , and each element in the array represents your maximum jump length at that position.

Return `true` _if you can reach the last index, or_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** nums = [2,3,1,1,4]
    **Output:** true
    **Explanation:** Jump 1 step from index 0 to 1, then 3 steps to the last index.
    

**Example 2:**
    
    
    **Input:** nums = [3,2,1,0,4]
    **Output:** false
    **Explanation:** You will always arrive at index 3 no matter what. Its maximum jump length is 0, which makes it impossible to reach the last index.
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `0 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0055_JumpGame_Approach1_test.py`](../../../../../../test/python/dp/lc_0055_jump_game/Solution0055_JumpGame_Approach1_test.py) · [`Solution0055_JumpGame_Approach2_test.py`](../../../../../../test/python/dp/lc_0055_jump_game/Solution0055_JumpGame_Approach2_test.py) · [`Solution0055_JumpGame_Approach3_test.py`](../../../../../../test/python/dp/lc_0055_jump_game/Solution0055_JumpGame_Approach3_test.py)

### 🐍 Python 1: 【Video】Move Goal Position — [`Solution0055_JumpGame_Approach1.py`](./Solution0055_JumpGame_Approach1.py)

#### 📝 Explanation

**Intuition**

Move goal position to the left if we meet a simple condition.

---

**Solution Video**

**[⭐️ Jump Game video is available from here](https://youtu.be/m6AymRRYgko)**

**You can understand my solution with visialization and I have more +450 videos for technical interviews. Check it out!!**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

We have several ways to reach `goal`(= the last index) or `other index` from a current position, so my strategy is to move `goal` to left position if we meet a simple condition.

The condition is

---

⭐️ Points

---

If we meet the condition we update `goal` with current index.

Let's see how it works.

We start at the second position from the last.

Let's use the formula above.

We can reach the current goal(= index `4`) from current position(= index `3`), **that means if we reach index `3`, we are sure that we can definitely reach the `goal`(= the last index).**

That's why we can move `goal` to index `3`.

Next,

If `true`, we are sure we can reach index `3` from index `2`. We know that if we reach index `3`, we can reach the last index, so update `goal` with index `2`. In the next time, if we can reach index `2`, that means we can reach the last index(= `4`)

Next,

I'll speed up.

In the end,

Now, `goal` is index `0`. That means we can reach the `goal` because we start from index `0`, so before we return `true` or `false`, we check this condition.

In this case

Easy!😄
Let's see solution codes and step by step algorithm!

---

⭐️ I recently created a video on how I've been using LeetCode to learn.

---

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Initialization**:

    - `goal = len(nums) - 1`: Initialize the variable `goal` to the last index of the array `nums`. This represents the goal position we want to reach.

2. **Main Loop**:

    - `for i in range(len(nums) - 2, -1, -1)`: Iterate backward through the array `nums`, starting from the second to last element down to the first element.

3. **Checking Jumpability**:

    - `if i + nums[i] >= goal`: Check if the current index `i` plus the maximum jump length at that position (`nums[i]`) is greater than or equal to the `goal`. If it is, it means we can jump from index `i` to the `goal` or beyond.

4. **Updating Goal**:

    - `goal = i`: If the condition in step 3 is met, update the `goal` to the current index `i`. This means we have found a new closer position from which we can reach the previous `goal` position.

5. **Return Result**:

    - `return True if goal == 0 else False`: If we successfully reach the first index (i.e., `goal == 0`), return `True`, indicating that it's possible to reach the last index from the first index. Otherwise, return `False`.

---

Thank you for reading my post.

**My previous post and video - Move Zeroes**

post
https://leetcode.com/problems/container-with-most-water/solutions/4913496/video-two-pointer-solution/

video

_Explanation source: [original post](https://leetcode.com/problems/jump-game/solutions/5130181/)_

```python
class Solution0055_JumpGame_Approach1:
    def canJump(self, nums: List[int]) -> bool:
        goal = len(nums) - 1

        for i in range(len(nums) - 2, -1, -1):
            if i + nums[i] >= goal:
                goal = i

        return True if goal == 0 else False
```

### 🐍 Python 2: BEATS💯✅[C++/Python/Java/JavaScript] | 🪟 CLEAN SOLUTION 🗝️💌 — [`Solution0055_JumpGame_Approach2.py`](./Solution0055_JumpGame_Approach2.py)

#### 📝 Explanation

**Intuition**

The task is to determine if we can jump to the last index starting from the first index. We can solve this optimally by working backward.
The idea is to use a "goal" that starts at the last index and moves backward whenever a preceding index can reach or surpass it. If we can move the goal to the first index, the last index is reachable.

**Approach**

1. Initialize `goal` as the last index of the array.
2. Traverse the array in reverse from the second-to-last index to the first index:
   - If the current index plus its value (\(i + nums[i]\)) is greater than or equal to `goal`, update `goal` to the current index.
3. At the end, check if `goal` is equal to 0. If true, return `true`. Otherwise, return `false`.

**Complexity**

- **Time Complexity**: \(O(n)\), where \(n\) is the length of the array, as we iterate through the array once.
- **Space Complexity**: \(O(1)\), as we only use a constant amount of extra space.

_Explanation source: [original post](https://leetcode.com/problems/jump-game/solutions/6274272/)_

```python
class Solution0055_JumpGame_Approach2:
    def canJump(self, nums: List[int]) -> bool:
        goal = len(nums) - 1
        for i in range(len(nums) - 2, -1, -1):
            if nums[i] + i >= goal:
                goal = i
        return goal == 0
```

### 🐍 Python 3: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0055_JumpGame_Approach3.py`](./Solution0055_JumpGame_Approach3.py)

#### 📝 Explanation

**Intuition**

1. As we traverse the array:
   - Update the maximum reachable index based on the current index and its jump value.
   - If the maximum reachable index reaches or exceeds the last index, we return `true`.
   - If at any index, the maximum reachable index is less than the current index, it's impossible to proceed further, and we return `false`.

2. **Key Observations**:
   - The array can be seen as segments that overlap based on the jumps.
   - The greedy approach ensures that we only consider valid segments for traversal.

---

**Algorithm**

1. Initialize a variable `maxReach = 0` to store the farthest index reachable.
2. Iterate over the array using a loop.
   - If the current index exceeds `maxReach`, return `false` (cannot proceed further).
   - Update `maxReach` as `max(maxReach, i + nums[i])`.
   - If `maxReach` reaches or exceeds the last index, return `true`.
3. If the loop completes and the last index is not reached, return `false`.

---

**Complexity Analysis**

- **Time Complexity**:  O(n)
  - Each element is processed once in a single loop.
- **Space Complexity**:  O(1)
  - No additional space is used.

---

**Implementation** Bru**

**C++**

---

**Java**

---

**Python 3**

---

**Example Walkthrough**

**Example 1**

- **Input**: `nums = [2,3,1,1,4]`
- **Steps**:
  1. Start at index `0`, `maxReach = 2`.
  2. At index `1`, `maxReach = max(2, 1 + 3) = 4`.
  3. At index `2`, `maxReach = max(4, 2 + 1) = 4`.
  4. `maxReach` reaches or exceeds the last index. Return `true`.

**Example 2**

- **Input**: `nums = [3,2,1,0,4]`
- **Steps**:
  1. Start at index `0`, `maxReach = 3`.
  2. At index `1`, `maxReach = max(3, 1 + 2) = 3`.
  3. At index `2`, `maxReach = max(3, 2 + 1) = 3`.
  4. At index `3`, `maxReach = max(3, 3 + 0) = 3`.
  5. Index `4` cannot be reached since `maxReach < 4`. Return `false`.

_Explanation source: [original post](https://leetcode.com/problems/jump-game/solutions/6077016/)_

```python
class Solution0055_JumpGame_Approach3:
    def canJump(self, nums: List[int]) -> bool:
        maxReach = 0
        for i in range(len(nums)):
            if i > maxReach:
                return False  # Cannot proceed further
            maxReach = max(maxReach, i + nums[i])
            if maxReach >= len(nums) - 1:
                return True  # Reached or surpassed last index
        return False
```

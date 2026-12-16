[← Back to Dynamic Programming](../../README.md)

# 🧩 #45 — Jump Game II (Python)

## 📖 Problem Statement

You are given a **0-indexed** array of integers `nums` of length `n`. You are initially positioned at index 0.

Each element `nums[i]` represents the maximum length of a forward jump from index `i`. In other words, if you are at index `i`, you can jump to any index `(i + j)` where:

  * `0 <= j <= nums[i]` and
  * `i + j < n`



Return _the minimum number of jumps to reach index_`n - 1`. The test cases are generated such that you can reach index `n - 1`.

**Example 1:**
    
    
    **Input:** nums = [2,3,1,1,4]
    **Output:** 2
    **Explanation:** The minimum number of jumps to reach the last index is 2. Jump 1 step from index 0 to 1, then 3 steps to the last index.
    

**Example 2:**
    
    
    **Input:** nums = [2,3,0,1,4]
    **Output:** 2
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `0 <= nums[i] <= 1000`
  * It's guaranteed that you can reach `nums[n - 1]`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0045_JumpGameIi_Approach1_test.py`](../../../../../../test/python/dp/lc_0045_jump_game_ii/Solution0045_JumpGameIi_Approach1_test.py) · [`Solution0045_JumpGameIi_Approach2_test.py`](../../../../../../test/python/dp/lc_0045_jump_game_ii/Solution0045_JumpGameIi_Approach2_test.py) · [`Solution0045_JumpGameIi_Approach3_test.py`](../../../../../../test/python/dp/lc_0045_jump_game_ii/Solution0045_JumpGameIi_Approach3_test.py)

### 🐍 Python 1: 【Video】Keep near and far position and get the farthest position — [`Solution0045_JumpGameIi_Approach1.py`](./Solution0045_JumpGameIi_Approach1.py)

#### 📝 Explanation

**Intuition**

Keep near and far position and get the farthest position

---

**Solution Video**

**[⭐️ Jump Game Ⅱ video is available from here](https://youtu.be/KHtghQD0vII)**

---

**Approach**

We start from index `0`. In that case above, we have two choices. I mean jump to index `1` or index `2`.

---

Problem

We don't know whether we should jump to index `1` or index `2` to get minimum number of jumps in the end.

---

Let's think about index `1` and index `2` cases.

From index `1`, We have three choices. Jump to index `2`, `3` or `4`.
From index `2`, We have one choice. Jump to index `3`.

---

⭐️　Points

Important thing is that farthest position(= index `2`) from previous jump position(= index `0`) is not always following the next farthest position.

From index `0`, the farthest position should be index `2`, because maximum jump from index `0` is `2`. But if we jump from index `2`, we can jump to the next position(= index `3`).

On the other hand, if we jump to index `1` from index `0`, we can jump to index `4` from index `1`. which is farther than index `3` from index `2`.

So my strategy is **to have near and far position and we check all jumps between the positions and get the farthest position every time.**

---

Let's see one by one.

First of all, the range betwee `near` and `far` is `0`, so we check only index `0`. The farthest position should be

We check all positions in the range.

Next, before we move to the next range, we should update `near`, `far` and `jumps`.

This question guarantee that we can definitely reach the last index, so at least, we must move forward from the current range, so

The next `near` position should be

Because far position is the most right position of current range.

The next `far` position should be

Of course, add +1 to jump times

In the end,

Next we check between index `1` and index `2`.

From index `1`, the farthest position should

From index `2`, the farthest position should

We take index `4`. Then update `near`, `far` and `jumps`.

In the end,

We will repeat the same algorithm. And now far position is reach the last index, so we stop iteration.

Easy!😄
Let's see solution codes and step by step algorithm!

---

⭐️ Related Question

I solved Jump Game Ⅰ the other day. Check it out!

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Initialization**:

   - `near`: This variable represents the start of the current range of indices we are considering for jumps.
   - `far`: This variable represents the end of the current range of indices we are considering for jumps.
   - `jumps`: This variable keeps track of the number of jumps made.

2. **While Loop**:

   - The loop continues until the `far` index reaches or exceeds the last index of the array (`len(nums) - 1`).

3. **Initialization of Farthest**:

   - `farthest`: This variable will store the farthest index we can reach from the current range of indices (`near` to `far`).

4. **For Loop**:

   - This loop iterates through the current range of indices from `near` to `far`.
   - For each index `i`, it calculates `i + nums[i]` which is the farthest index we can reach by jumping from index `i`.
   - It updates `farthest` to be the maximum of its current value and `i + nums[i]`.

5. **Update Near and Far**:

   - `near`: Update the start of the next range to be one index after the current `far`.
   - `far`: Update the end of the next range to be `farthest` calculated in the for loop.
   - `jumps`: Increment the number of jumps made by 1.

6. **Return Statement**:

   - After exiting the while loop, the function returns the total number of jumps made to reach the last index.

---

Thank you for reading my post.

**⭐️ Subscribe URL**

---

**[⭐️ 3. Longest Substring Without Repeating Characters video is avaiable from here](https://youtu.be/n4zCTMh03_M)**

**[](https://youtu.be/n4zCTMh03_M)**

_Explanation source: [original post](https://leetcode.com/problems/jump-game-ii/solutions/5292559/)_

```python
class Solution0045_JumpGameIi_Approach1:
    def jump(self, nums: List[int]) -> int:
        near = far = jumps = 0

        while far < len(nums) - 1:
            farthest = 0
            for i in range(near, far + 1):
                farthest = max(farthest, i + nums[i])

            near = far + 1
            far = farthest
            jumps += 1

        return jumps
```

### 🐍 Python 2: Excellent Intution and explantion with clean code — [`Solution0045_JumpGameIi_Approach2.py`](./Solution0045_JumpGameIi_Approach2.py)

#### 📝 Explanation

**Intuition**

When I first solved this, I kept trying to decide jump destination at every index, and it got messy. The key realization was: we do not need to jump immediately when `maxReach` improves. We should keep scanning all positions inside the current reachable range, collect the best possible `maxReach`, and only jump when we hit the end of that range.

So think of it like layers:
- Current layer: indices we can reach with current number of jumps.
- While scanning this layer, track farthest next-layer reach (`maxReach`).
- When we finish the layer (`i == currEnd`), we must spend one jump and move to next layer (`currEnd = maxReach`).

This guarantees minimum jumps because each jump is delayed until we fully exploit the current range.

**Approach**

1. Handle small case: if array length is `0` or `1`, answer is `0`.
2. Maintain three variables:
- `currEnd`: end boundary of current jump range.
- `maxReach`: farthest index reachable from indices in current range.
- `jumps`: number of committed jumps.
3. Iterate from index `0` to `n-2`:
- Update `maxReach = max(maxReach, i + nums[i])`.
- If `i == currEnd`, current range is finished:
- Increment `jumps`.
- Move range end to `maxReach`.
- If `currEnd >= n-1`, break early (optimization).
4. Return `jumps`.

Why early break is valid:
- Once `currEnd` already reaches the last index, no further scan can reduce the already counted jumps.

**Complexity**

- **Time complexity**: O(n) — single pass.
- **Space complexity**: O(1) — constant extra variables.

- Common bug to avoid: iterating until `n-1` and jumping from last index unnecessarily.

_Explanation source: [original post](https://leetcode.com/problems/jump-game-ii/solutions/7773330/)_

```python
class Solution0045_JumpGameIi_Approach2:
    def jump(self, nums: List[int]) -> int:
        n = len(nums)
        if n <= 1:
            return 0

        jumps = 0
        curr_end = 0   # end of current jump range
        max_reach = 0  # farthest index we can reach while scanning this range

        # We only need to process until n-2, because once we can reach last index,
        # we stop. No need to jump from the last index itself.
        for i in range(n - 1):
            max_reach = max(max_reach, i + nums[i])

            # Time to take one jump: we finished scanning current range.
            if i == curr_end:
                jumps += 1
                curr_end = max_reach

                # Optimization: if this jump can reach/past last index, done.
                if curr_end >= n - 1:
                    break

        return jumps
```

### 🐍 Python 3: Most Optimal Solution ✅Beats 100% | C++| Java | Python | JavaScript — [`Solution0045_JumpGameIi_Approach3.py`](./Solution0045_JumpGameIi_Approach3.py)

#### 📝 Explanation

**⬆️Upvote if it helps ⬆️**

---

**Connect with me on Linkedin [Bijoy Sing]**

---

**Intuition 💡**

The problem can be thought of as traversing a graph where each index represents a node, and the value at each index represents the maximum distance you can jump forward. The goal is to minimize the number of jumps required to reach the last index. To achieve this, we use a greedy approach, as it allows us to determine the minimum number of jumps efficiently.

**Approach 🚀**

1. **Initialization**:
   - Start with `jumps = 0`, which tracks the number of jumps made.
   - Use `currentEnd` to keep track of the farthest point we can reach with the current number of jumps.
   - Use `farthest` to track the farthest point we can reach in the next jump.

2. **Iterate Through the Array**:
   - For each index `i` in the array (up to the second-to-last index), calculate the farthest point that can be reached from the current position.
   - If we reach the end of the current range (`i == currentEnd`), increment the `jumps` counter and update `currentEnd` to `farthest`.
   - This ensures that the current range is extended to include the farthest point that can be reached.

3. **Termination**:
   - Once the loop completes, the `jumps` variable will hold the minimum number of jumps required to reach the last index.

This greedy approach avoids unnecessary computations and ensures we always take the optimal jump at each step.

**Complexity Analysis 📊**

- **Time Complexity**:
  $$O(n)$$
  - We traverse the array once, making this approach linear in complexity.

- **Space Complexity**:
  $$O(1)$$
  - The solution only uses a few variables (`jumps`, `currentEnd`, and `farthest`), so it is constant in space usage.

**🔍 If you have any questions or need further clarification, feel free to ask! 😊**

_Explanation source: [original post](https://leetcode.com/problems/jump-game-ii/solutions/6329832/)_

```python
class Solution0045_JumpGameIi_Approach3:
    def jump(self, nums):
        jumps, currentEnd, farthest = 0, 0, 0
        for i in range(len(nums) - 1):
            farthest = max(farthest, i + nums[i])
            if i == currentEnd:
                jumps += 1
                currentEnd = farthest
        return jumps
```

<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #45 — Jump Game II

### *Dynamic Programming · Array, Dynamic Programming, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#45** | 🟡 Medium | Array, Dynamic Programming, Greedy | [`Solution0045_JumpGameIi_Approach1.java`](./Solution0045_JumpGameIi_Approach1.java) · [`Solution0045_JumpGameIi_Approach2.java`](./Solution0045_JumpGameIi_Approach2.java) · [`Solution0045_JumpGameIi_Approach3.java`](./Solution0045_JumpGameIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/jump-game-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Keep near and far position and get the farthest position — [`Solution0045_JumpGameIi_Approach1.java`](./Solution0045_JumpGameIi_Approach1.java)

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

```java
import java.util.*;

public class Solution0045_JumpGameIi_Approach1 {
    public int jump(int[] nums) {
        int near = 0, far = 0, jumps = 0;

        while (far < nums.length - 1) {
            int farthest = 0;
            for (int i = near; i <= far; i++) {
                farthest = Math.max(farthest, i + nums[i]);
            }
            near = far + 1;
            far = farthest;
            jumps++;
        }

        return jumps;        
    }
}
```

### 💡 Approach 2: Excellent Intution and explantion with clean code — [`Solution0045_JumpGameIi_Approach2.java`](./Solution0045_JumpGameIi_Approach2.java)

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

```java
import java.util.*;

public class Solution0045_JumpGameIi_Approach2 {
    public int jump(int[] nums) {
        int n = nums.length;
        if (n <= 1) return 0;

        int jumps = 0;
        int currEnd = 0;
        int maxReach = 0;

        // Process indices until second last.
        for (int i = 0; i < n - 1; i++) {
            maxReach = Math.max(maxReach, i + nums[i]);

            // End of current range => commit one jump.
            if (i == currEnd) {
                jumps++;
                currEnd = maxReach;

                // If this range already covers last index, stop.
                if (currEnd >= n - 1) break;
            }
        }

        return jumps;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0045_JumpGameIi_Approach3.java`](./Solution0045_JumpGameIi_Approach3.java)

```java
import java.util.*;

public class Solution0045_JumpGameIi_Approach3 {

    public int jump(int[] nums) {
        int res = 0, r = 0, l = 0, fur = 0;

        while (r < nums.length - 1) {
            fur = 0;
            for (int i = l; i <= r; i++) fur = Math.max(fur, i + nums[i]);
            l = r + 1;
            r = fur;
            res++;
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0045_JumpGameIi_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0045_jump_game_ii/java/Solution0045_JumpGameIi_Approach1Test.java)
- [`Solution0045_JumpGameIi_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0045_jump_game_ii/java/Solution0045_JumpGameIi_Approach2Test.java)
- [`Solution0045_JumpGameIi_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0045_jump_game_ii/java/Solution0045_JumpGameIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

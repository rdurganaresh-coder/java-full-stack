<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #995 — Minimum Number of K Consecutive Bit Flips

### *Stacks & Queues · Array, Bit Manipulation, Queue, Sliding Window, Prefix Sum, Brute-Force Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#995** | 🔴 Hard | Array, Bit Manipulation, Queue, Sliding Window, Prefix Sum, Brute-Force Search | [`Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach1.java`](./Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach1.java) · [`Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach2.java`](./Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach2.java) · [`Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach3.java`](./Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-k-consecutive-bit-flips/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a binary array `nums` and an integer `k`.

A **k-bit flip** is choosing a **subarray** of length `k` from `nums` and simultaneously changing every `0` in the subarray to `1`, and every `1` in the subarray to `0`.

Return _the minimum number of**k-bit flips** required so that there is no _`0` _in the array_. If it is not possible, return `-1`.

A **subarray** is a **contiguous** part of an array.

**Example 1:**
    
    
    **Input:** nums = [0,1,0], k = 1
    **Output:** 2
    **Explanation:** Flip nums[0], then flip nums[2].
    

**Example 2:**
    
    
    **Input:** nums = [1,1,0], k = 2
    **Output:** -1
    **Explanation:** No matter how we flip subarrays of size 2, we cannot make the array become [1,1,1].
    

**Example 3:**
    
    
    **Input:** nums = [0,0,0,1,0,1,1,0], k = 3
    **Output:** 3
    **Explanation:** 
    Flip nums[0],nums[1],nums[2]: nums becomes [1,1,1,1,0,1,1,0]
    Flip nums[4],nums[5],nums[6]: nums becomes [1,1,1,1,1,0,0,0]
    Flip nums[5],nums[6],nums[7]: nums becomes [1,1,1,1,1,1,1,1]
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= k <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach1.java`](./Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

**If you want a video for this question please write in the comments**

Follow me on Instagram : https://www.instagram.com/divyansh.nishad/

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The goal is to make sure there are no 0s left in the array after performing the minimum number of k-bit flips. A k-bit flip will flip every bit (0 to 1, or 1 to 0) in a subarray of length k. To achieve the minimum number of flips, we need to be strategic about where and when to flip the bits.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Tracking Flips**: Use a helper array `isFlipped` to keep track of flips. This array will mark whether a flip operation is active at a particular index.
2. **Flipped State**: Maintain a `flipped` state to indicate the number of active flips.
3. **Iterate through the array**:
    - For each position `i`, check if it needs to be flipped. This is determined by the parity of `flipped` and the current bit (`nums[i]`).
    - If the bit needs to be flipped:
      - Ensure that flipping a subarray starting at `i` and extending to `i + k - 1` is within bounds.
      - Mark this position in `isFlipped` as starting a flip.
      - Update the `flipped` state.
      - Increment the result counter which counts the number of flips.
    - If the position `i - k` was previously flipped, decrement the `flipped` state.

**Complexity**

- **Time Complexity**: O(n), where n is the length of the input array `nums`. Each element is processed a constant number of times.
- **Space Complexity**: O(n), for the additional `isFlipped` array used to keep track of the flips.

**Step by Step Explanation**

**Input: nums = [0,0,0,1,0,1,1,0], k = 3
Output: 3**

**Initial State**

| Index | nums             | isFlipped       | flipped | res |
|-------|------------------|-----------------|---------|-----|
| -     | [0,0,0,1,0,1,1,0] | [0,0,0,0,0,0,0,0] | 0       | 0   |

**Step-by-Step Execution**

| Step | Index | nums             | isFlipped       | flipped | res | Explanation                                             |
|------|-------|------------------|-----------------|---------|-----|---------------------------------------------------------|
| 1    | 0     | [0,0,0,1,0,1,1,0] | [1,0,0,0,0,0,0,0] | 1       | 1   | Flip at index 0                                         |
| 2    | 1     | [0,0,0,1,0,1,1,0] | [1,0,0,0,0,0,0,0] | 1       | 1   | No flip needed                                          |
| 3    | 2     | [0,0,0,1,0,1,1,0] | [1,0,0,0,0,0,0,0] | 1       | 1   | No flip needed                                          |
| 4    | 3     | [0,0,0,1,0,1,1,0] | [1,0,0,0,0,0,0,0] | 1       | 1   | No flip needed                                          |
| 5    | 4     | [0,0,0,1,0,1,1,0] | [1,0,0,0,1,0,0,0] | 0       | 2   | Flip at index 4                                         |
| 6    | 5     | [0,0,0,1,0,1,1,0] | [1,0,0,0,1,1,0,0] | 1       | 3   | Flip at index 5                                         |
| 7    | 6     | [0,0,0,1,0,1,1,0] | [1,0,0,0,1,1,0,0] | 1       | 3   | No flip needed                                          |
| 8    | 7     | [0,0,0,1,0,1,1,0] | [1,0,0,0,1,1,0,0] | 1       | 3   | No flip needed                                          |

1. **Index 0**:
    - `flipped == nums[0]` \u2192 0 == 0 (True)
    - Flip starting at index 0.
    - `isFlipped[0] = 1`
    - `flipped ^= 1` \u2192 flipped = 1
    - `res++` \u2192 res = 1

2. **Index 1**:
    - `flipped == nums[1]` \u2192 1 == 0 (False)
    - No flip needed.

3. **Index 2**:
    - `flipped == nums[2]` \u2192 1 == 0 (False)
    - No flip needed.

4. **Index 3**:
    - `flipped == nums[3]` \u2192 1 == 1 (True)
    - No flip needed.

5. **Index 4**:
    - `flipped == nums[4]` \u2192 1 == 0 (False)
    - Flip starting at index 4.
    - `isFlipped[4] = 1`
    - `flipped ^= 1` \u2192 flipped = 0
    - `res++` \u2192 res = 2

6. **Index 5**:
    - `flipped == nums[5]` \u2192 0 == 1 (True)
    - Flip starting at index 5.
    - `isFlipped[5] = 1`
    - `flipped ^= 1` \u2192 flipped = 1
    - `res++` \u2192 res = 3

7. **Index 6**:
    - `flipped == nums[6]` \u2192 1 == 1 (True)
    - No flip needed.

8. **Index 7**:
    - `flipped == nums[7]` \u2192 1 == 0 (False)
    - No flip needed.

After processing all indices, the minimum number of k-bit flips required to make all elements in the array 1 is `res = 3`.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-k-consecutive-bit-flips/solutions/5359610/)_

```java
import java.util.*;

public class Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach1 {

    public int minKBitFlips(int[] nums, int k) {
        // Keeps track of flipped states
        boolean[] flipped = new boolean[nums.length];
        // Tracks valid flips within the past window
        int validFlipsFromPastWindow = 0;
        // Counts total flips needed
        int flipCount = 0;

        for (int i = 0; i < nums.length; i++) {
            if (i >= k) {
                // Decrease count of valid flips from the past window if needed
                if (flipped[i - k]) {
                    validFlipsFromPastWindow--;
                }
            }

            // Check if current bit needs to be flipped
            if (validFlipsFromPastWindow % 2 == nums[i]) {
                // If flipping the window extends beyond the array length, return -1
                if (i + k > nums.length) {
                    return -1;
                }
                // Increment the count of valid flips and mark current as flipped
                validFlipsFromPastWindow++;
                flipped[i] = true;
                flipCount++;
            }
        }

        return flipCount;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach2.java`](./Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach2.java)

```java
import java.util.*;

public class Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach2 {

    public int minKBitFlips(int[] nums, int k) {
        int n = nums.length; // Length of the input array
        Deque<Integer> flipQueue = new LinkedList<>(); // Queue to keep track of flips
        int flipped = 0; // Current flip state
        int result = 0; // Total number of flips

        for (int i = 0; i < n; i++) {
            // Remove the effect of the oldest flip if it's out of the current window
            if (i >= k) {
                flipped ^= flipQueue.poll();
            }

            // If the current bit is 0 (i.e., it needs to be flipped)
            if (flipped == nums[i]) {
                // If we cannot flip a subarray starting at index i
                if (i + k > n) {
                    return -1;
                }
                // Add a flip at this position
                flipQueue.offer(1);
                flipped ^= 1; // Toggle the flipped state
                result += 1; // Increment the flip count
            } else {
                flipQueue.offer(0);
            }
        }

        return result;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach3.java`](./Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach3.java)

```java
import java.util.*;

public class Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach3 {

    public int minKBitFlips(int[] nums, int k) {
        int currentFlips = 0; // Tracks the current number of flips
        int totalFlips = 0; // Tracks the total number of flips

        for (int i = 0; i < nums.length; ++i) {
            // If the window slides out of the range and the leftmost element is
            // marked as flipped (2), decrement currentFlips
            if (i >= k && nums[i - k] == 2) {
                currentFlips--;
            }

            // Check if the current bit needs to be flipped
            if ((currentFlips % 2) == nums[i]) {
                // If flipping would exceed array bounds, return -1
                if (i + k > nums.length) {
                    return -1;
                }
                // Mark the current bit as flipped
                nums[i] = 2;
                currentFlips++;
                totalFlips++;
            }
        }

        return totalFlips;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0995_minimum_number_of_k_consecutive_bit_flips/java/Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach1Test.java)
- [`Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0995_minimum_number_of_k_consecutive_bit_flips/java/Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach2Test.java)
- [`Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0995_minimum_number_of_k_consecutive_bit_flips/java/Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

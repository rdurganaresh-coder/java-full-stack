<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #403 — Frog Jump

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#403** | 🔴 Hard | Array, Dynamic Programming | [`Solution0403_FrogJump.java`](./Solution0403_FrogJump.java) | [Open Problem](https://leetcode.com/problems/frog-jump/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A frog is crossing a river. The river is divided into some number of units, and at each unit, there may or may not exist a stone. The frog can jump on a stone, but it must not jump into the water.

Given a list of `stones` positions (in units) in sorted **ascending order** , determine if the frog can cross the river by landing on the last stone. Initially, the frog is on the first stone and assumes the first jump must be `1` unit.

If the frog's last jump was `k` units, its next jump must be either `k - 1`, `k`, or `k + 1` units. The frog can only jump in the forward direction.

**Example 1:**
    
    
    **Input:** stones = [0,1,3,5,6,8,12,17]
    **Output:** true
    **Explanation:** The frog can jump to the last stone by jumping 1 unit to the 2nd stone, then 2 units to the 3rd stone, then 2 units to the 4th stone, then 3 units to the 6th stone, 4 units to the 7th stone, and 5 units to the 8th stone.
    

**Example 2:**
    
    
    **Input:** stones = [0,1,2,3,4,8,9,11]
    **Output:** false
    **Explanation:** There is no way to jump to the last stone as the gap between the 5th and 6th stone is too large.
    

**Constraints:**

  * `2 <= stones.length <= 2000`
  * `0 <= stones[i] <= 2^31 - 1`
  * `stones[0] == 0`
  * `stones` is sorted in a strictly increasing order.

---

## ☕ Java Solutions

### 💡 Approach 1: Video Solution — [`Solution0403_FrogJump.java`](./Solution0403_FrogJump.java)

#### 📝 Explanation

**Intuition**

Use dynamic programming to keep the last jump and I thought why the frog can't jump into the water.

**Solution Video**

**In the video, the steps of approach below are visualized using diagrams and drawings. I'm sure you understand the solution easily!**

---

**Approach**

This is based on Python. Other might be different a bit.

1. **Initialization and Base Case Setup:**
   Initialize a dictionary `dp` where keys represent the positions of stones, and values are sets to store possible jump distances for each stone. Initialize the stone at position 0 with a set containing only the jump distance 0.

   **Explanation:** At the start, we create a dictionary to keep track of the possible jump distances for each stone. Since the frog starts at position 0, we initialize the set for the stone at position 0 with a jump distance of 0, indicating that it's the starting point.

2. **Iterating Through Stones:**
   Iterate through each stone in the list `stones`.

   a. **Loop Through Jump Distances of Current Stone:**
      For the current stone's position, loop through the possible jump distances stored in `dp[stone]`.

   b. **Considering Different Jump Distances:**
      For each jump distance, consider three potential jump distances: `jump - 1`, `jump`, and `jump + 1`.

   c. **Checking and Updating Valid Jumps:**
      Check if the calculated `jump_distance` is greater than 0 and if the resulting position (`stone + jump_distance`) is present in the `dp` dictionary. If both conditions are met, add the current `jump_distance` to the set of possible jump distances for the next stone's position (`stone + jump_distance`).

   **Explanation:** This nested loop structure is crucial for exploring the different jump distances the frog can take and updating the `dp` dictionary with valid jump possibilities.

3. **Checking if Frog Can Reach the Last Stone:**
   After processing all stones and their respective jump distances:

   a. **Checking Last Stone's Jump Distances:**
      Check if the last stone's position (`stones[-1]`) has any possible jump distances greater than 0 in the `dp` dictionary.

   b. **Returning the Result:**
      If there are any valid jump distances for the last stone, return `True` to indicate that the frog can successfully cross the river. Otherwise, return `False` to indicate that the frog cannot cross the river.

   **Explanation:** This step is the final determination of whether the frog can cross the river based on the calculated jump possibilities for each stone.

**Complexity**

- Time complexity: O(n^2)

- Space complexity: O(n^2)

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/frog-jump/solutions/6280324/)_

```java
import java.util.*;

public class Solution0403_FrogJump {
    public boolean canCross(int[] stones) {
        Map<Integer, Set<Integer>> dp = new HashMap<>();
        for (int stone : stones) {
            dp.put(stone, new HashSet<>());
        }
        dp.get(0).add(0);

        for (int stone : stones) {
            for (int jump : dp.get(stone)) {
                for (int jumpDistance : new int[] {jump - 1, jump, jump + 1}) {
                    if (jumpDistance > 0 && dp.containsKey(stone + jumpDistance)) {
                        dp.get(stone + jumpDistance).add(jumpDistance);
                    }
                }
            }
        }

        return !dp.get(stones[stones.length - 1]).isEmpty();        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0403_FrogJumpTest.java`](../../../../../../test/java/leetcode/dp/lc_0403_frog_jump/java/Solution0403_FrogJumpTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

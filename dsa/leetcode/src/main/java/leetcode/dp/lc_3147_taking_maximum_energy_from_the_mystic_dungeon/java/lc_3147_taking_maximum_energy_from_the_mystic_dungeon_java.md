<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3147 — Taking Maximum Energy From the Mystic Dungeon

### *Dynamic Programming · Array, Dynamic Programming, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3147** | 🟡 Medium | Array, Dynamic Programming, Prefix Sum | [`Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach1.java`](./Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach1.java) · [`Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach2.java`](./Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach2.java) · [`Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach3.java`](./Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach3.java) | [Open Problem](https://leetcode.com/problems/taking-maximum-energy-from-the-mystic-dungeon/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In a mystic dungeon, `n` magicians are standing in a line. Each magician has an attribute that gives you energy. Some magicians can give you negative energy, which means taking energy from you.

You have been cursed in such a way that after absorbing energy from magician `i`, you will be instantly transported to magician `(i + k)`. This process will be repeated until you reach the magician where `(i + k)` does not exist.

In other words, you will choose a starting point and then teleport with `k` jumps until you reach the end of the magicians' sequence, **absorbing all the energy** during the journey.

You are given an array `energy` and an integer `k`. Return the **maximum** possible energy you can gain.

**Note** that when you reach a magician, you _must_ take energy from them, whether it is negative or positive energy.

**Example 1:**

**Input:** energy = [5,2,-10,-5,1], k = 3

**Output:** 3

**Explanation:** We can gain a total energy of 3 by starting from magician 1 absorbing 2 + 1 = 3.

**Example 2:**

**Input:** energy = [-2,-3,-1], k = 2

**Output:** -1

**Explanation:** We can gain a total energy of -1 by starting from magician 2.

**Constraints:**

  * `1 <= energy.length <= 10^5`
  * `-1000 <= energy[i] <= 1000`
  * `1 <= k <= energy.length - 1`



​​​​​​

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach1.java`](./Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach1.java)

```java
import java.util.*;

public class Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach1 {

    public int maximumEnergy(int[] energy, int k) {
        int n = energy.length;
        int ans = Integer.MIN_VALUE;
        for (int i = n - k; i < n; i++) {
            int sum = 0;
            for (int j = i; j >= 0; j -= k) {
                sum += energy[j];
                ans = Math.max(ans, sum);
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Taking Maximum Energy From Mystic Dungeon | Beat 100% | Java | C++ | C | C# | Python3 | Go | JS | TS — [`Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach2.java`](./Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- The problem requires finding the maximum total energy that can be collected by jumping through the array with a fixed step size `k`.
- The key idea is to realize that for every index `i`, the total energy starting from it depends on the energy at `i` and the best total starting from `i + k`.
- Thus, this is a dynamic programming problem where results from future indices can be reused.
**Approach**

<!-- Describe your approach to solving the problem. -->
We can solve this efficiently using a **bottom-up DP approach**:
1. Create a `dp` array of the same size as `energy`, where `dp[i]` represents the maximum energy collectible starting from index `i`.
2. Iterate backward from the end of the array:
   - For each index `i`, compute `dp[i] = energy[i] + (dp[i + k] if i + k < l else 0)`.
   - Keep track of the maximum value among all `dp[i]` since you can start from any magician.
3. The final answer is the maximum value in the `dp` array.

**Complexity**

- Time complexity: $$O(N)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(N)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/taking-maximum-energy-from-the-mystic-dungeon/solutions/7262920/)_

```java
import java.util.*;

public class Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach2 {
    public int maximumEnergy(int[] energy, int k) {
        int l = energy.length;
        int[] dp = new int[l];
        int result = Integer.MIN_VALUE;
        for (int i = l - 1; i >= 0; i--) {
            dp[i] = energy[i] + (i + k < l ? dp[i + k] : 0);
            result = Math.max(result, dp[i]);
        }
        return result;
    }
}
```

### 💡 Approach 3: Two Pass — [`Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach3.java`](./Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach3.java)

#### 📝 Explanation

**Intuition**

- In **the top-down dp approach**, you'd start by considering all possible starting points and recursively explore each option, keeping track of the maximum energy accumulated. However, this method would involve a lot of redundant calculations, as you'd potentially revisit the same starting points multiple times.

- The **bottom-up approach** optimizes this process by iteratively *merging the energy of every kth magician with its predecessor*, starting from the end of the line. By accumulating the energy in this manner, you avoid recalculating the same subproblems.

**Approach**

- `K` ending indices are possible.
- Start from the `k - 1` index from end of array and merge energies from its next jump.
<!-- Describe your first thoughts on how to solve this problem. -->

<!-- # Approach -->
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/taking-maximum-energy-from-the-mystic-dungeon/solutions/5145583/)_

```java
import java.util.*;

public class Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach3 {
    public int maximumEnergy(int[] energy, int k) {
        int n = energy.length;
        // Merge energy of every kth magician with its predecessor,
        // starting from the end of the line and moving backwards.
        for (int j = n - k - 1; j >= 0; j--) {
            energy[j] += energy[j + k];
        }
        // Find the maximum energy accumulated after merging energies
        // and traversing through the line of magicians.
        int ans = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, energy[i]);
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3147_taking_maximum_energy_from_the_mystic_dungeon/java/Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach1Test.java)
- [`Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3147_taking_maximum_energy_from_the_mystic_dungeon/java/Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach2Test.java)
- [`Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3147_taking_maximum_energy_from_the_mystic_dungeon/java/Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3494 — Find the Minimum Amount of Time to Brew Potions

### *Arrays, Hashing & Greedy · Array, Simulation, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3494** | 🟡 Medium | Array, Simulation, Prefix Sum | [`Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach1.java`](./Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach1.java) · [`Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach2.java`](./Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach2.java) · [`Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach3.java`](./Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-minimum-amount-of-time-to-brew-potions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integer arrays, `skill` and `mana`, of length `n` and `m`, respectively.

In a laboratory, `n` wizards must brew `m` potions _in order_. Each potion has a mana capacity `mana[j]` and **must** pass through **all** the wizards sequentially to be brewed properly. The time taken by the `i^th` wizard on the `j^th` potion is `time_ij = skill[i] * mana[j]`.

Since the brewing process is delicate, a potion **must** be passed to the next wizard immediately after the current wizard completes their work. This means the timing must be _synchronized_ so that each wizard begins working on a potion **exactly** when it arrives. ​

Return the **minimum** amount of time required for the potions to be brewed properly.

**Example 1:**

**Input:** skill = [1,5,2,4], mana = [5,1,4,2]

**Output:** 110

**Explanation:**

Potion Number | Start time | Wizard 0 done by | Wizard 1 done by | Wizard 2 done by | Wizard 3 done by  
---|---|---|---|---|---  
0 | 0 | 5 | 30 | 40 | 60  
1 | 52 | 53 | 58 | 60 | 64  
2 | 54 | 58 | 78 | 86 | 102  
3 | 86 | 88 | 98 | 102 | 110  
  
As an example for why wizard 0 cannot start working on the 1^st potion before time `t = 52`, consider the case where the wizards started preparing the 1^st potion at time `t = 50`. At time `t = 58`, wizard 2 is done with the 1^st potion, but wizard 3 will still be working on the 0^th potion till time `t = 60`.

**Example 2:**

**Input:** skill = [1,1,1], mana = [1,1,1]

**Output:** 5

**Explanation:**

  1. Preparation of the 0^th potion begins at time `t = 0`, and is completed by time `t = 3`.
  2. Preparation of the 1^st potion begins at time `t = 1`, and is completed by time `t = 4`.
  3. Preparation of the 2^nd potion begins at time `t = 2`, and is completed by time `t = 5`.



**Example 3:**

**Input:** skill = [1,2,3,4], mana = [1,2]

**Output:** 21

**Constraints:**

  * `n == skill.length`
  * `m == mana.length`
  * `1 <= n, m <= 5000`
  * `1 <= mana[i], skill[i] <= 5000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach1.java`](./Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach1.java)

```java
import java.util.*;

public class Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach1 {

    public long minTime(int[] skill, int[] mana) {
        int n = skill.length;
        int m = mana.length;
        long[] times = new long[n];

        for (int j = 0; j < m; j++) {
            long curTime = 0;
            for (int i = 0; i < n; i++) {
                curTime =
                    Math.max(curTime, times[i]) + (long) skill[i] * mana[j];
            }
            times[n - 1] = curTime;
            for (int i = n - 2; i >= 0; i--) {
                times[i] = times[i + 1] - (long) skill[i + 1] * mana[j];
            }
        }
        return times[n - 1];
    }
}
```

### 💡 Approach 2: Minimum Amount of Time Brew Potions | Most Efficient | Java | C++ | C | C# | Python3 | Go | JS | TS — [`Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach2.java`](./Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- Each potion must pass through all wizards in order, and each wizard takes skill [ i ]  *  mana [ j ] time for potion j.
- Because potions must move synchronously through wizards.
- We simulate the process while ensuring that each wizard starts only when both they and the potion are ready.
**Approach**

<!-- Describe your approach to solving the problem. -->
- Maintain an array done [ i ] where done [ i ] represents the time when wizard i finishes the last potion processed so far.
- For each potion j (from 0 to m-1):
  - Update the time for each wizard sequentially using:
     - done [ i + 1 ] = max ( done [ i + 1 ], done [ i ] ) + skill [ i ]  *  mana [ j ]
  - This ensures wizard i+1 starts only when both the previous wizard and potion are ready.
  - Then adjust backward to synchronize potion passing between wizards.
 - After processing all potions, done[n] gives the total minimum time required.
**Complexity**

- Time complexity: O (N*M)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O (N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-minimum-amount-of-time-to-brew-potions/solutions/7260348/)_

```java
import java.util.*;

public class Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach2 {
    public long minTime(int[] skill, int[] mana) {
        int n = skill.length, m = mana.length;
        long[] done = new long[n + 1];
        
        for (int j = 0; j < m; ++j) {
            for (int i = 0; i < n; ++i) {
                done[i + 1] = Math.max(done[i + 1], done[i]) + (long) mana[j] * skill[i];
            }
            for (int i = n - 1; i > 0; --i) {
                done[i] = done[i + 1] - (long) mana[j] * skill[i];
            }
        }
        
        return done[n];
    }
}
```

### 💡 Approach 3: ❌ You don't understand? You'll understand NOW! ✅                — [`Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach3.java`](./Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.
**Approach**

**The concept**

We have **n wizards** and **m potions**. Each potion must pass through all the wizards in order.

The array `f[i]` stores **the earliest time when wizard i will be released from the previous potion**.

**Step-by-step algorithm**

**Step 1: Initialization**

This means that in the beginning, all wizards are free.

**Step 2: Processing each potion**

For each potion `j` with a mana value of `x = mana[j]`:

**Substep 2.1: Direct passage**

**`long x = mana[j];`** is just getting **the mana of the current potion**.

Let's look at it in detail.:

**What is `mana[j]`?**

- `mana` is an array of mana values of each potion
- `mana[j]` is the mana cost **of the current** potion (with the index `j`)

**What's going on here:**
- `current + skill[i-1]*x` - the time when the **previous** (i - 1) wizard finishes the current potion
**`skill[i-1] * x` is **processing time**

Let's take it apart in parts:

**`skill[i-1]` - the wizard's "work speed"**

- Wizard 0: `skill[0] = 1` (fast)
- Wizard 1: `skill[1] = 5` (slow)
- Wizard 2: `skill[2] = 2` (medium)
- Wizard 3: `skill[3] = 4` (slow)

**`x` - "potion difficulty`**

- Potion 0: `x = 5` (difficult)
- Potion 1: `x = 1` (simple)
- Potion 2: `x = 4` (difficult)
- Potion 3: `x = 2' (average)

**Multiplication = Working hours**

**A simple analogy:**
- `skill` - how many minutes does a wizard spend per unit of difficulty
- `mana` - how many units of difficulty are in the potion
- **Multiplication** = total operating time

**Examples from the task**

**Potion 0 (x = 5)**

**Potion 1 (x = 1)**

**Why is the code `skill[i-1]` and not `skill[i]`?**

Because in the direct passage:

We calculate when the **current** wizard (`i`) will be able to start, knowing the **previous** wizard's*work time (`i-1`).

**Physical meaning**

`skill[i-1] * x` is **how long the previous wizard will take the pipeline** before transferring the potion to the current one.

**Shorter:** Multiplying `skill × mana` turns the "wizard's speed" and "potion difficulty" into a specific **running time** - the fundamental unit of our algorithm.

---
- `f[i]` - the time when the **current** wizard will be released from the previous potion
- We take the **maximum** because the current wizard cannot start earlier than:
1. The previous wizard will give him the potion.
2. He will get rid of his previous job on his own.

**Example for the first potion (x=5):**

**Substep 2.2: Ending with the last Wizard**

The last wizard finishes working on the potion.

**Example:** `f[3] = 40 + 4×5 = 60`

**Substep 2.3: Back pass to update f[i]**

**What's going on here:**
We calculate when each wizard should **start** the current potion so that the next wizard can start on time.

**Formula:** `f[i] = f[i+1] - skill[i+1]*x`

**Logic:** If a wizard i+1 finishes at time `f[i+1]` and he has spent `skill[i+1]*x` time on the potion, then he started at `f[i+1] - skill[i+1]*x`. And he could only start when Wizard I handed him the potion.

**Example for the first potion:**

**Visualization for the first potion (x=5)**

**Before processing:** `f = [0, 0, 0, 0]`

**Direct pass:**

**Completion:** `f[3] = 40 + 4×5 = 60`

**Reverse pass:**

**Result:** `f = [5, 30, 40, 60]`

It means:
- Wizard 0 finished at 5
- Wizard 1 finished at 30
- Wizard 2 finished at 40
- Wizard 3 finished at 60
**`return f[n-1]` - The finale of all magic**

**What is `f[n-1]`?**

`f[n-1]` is the **time the last wizard** finished working on the **last potion**.

**Why does it work?**

The algorithm ensures that:
1. **No one is idle** - Every wizard starts as early as possible
2. **Potions are transferred without delay** - the next wizard starts immediately when he is free
3. **The employment of all wizards is taken into account** - through the array `f[i]`

The key idea: we **simultaneously** take into account the constraints "on the left" (when the previous wizard has finished) and "on the right" (when the next wizard can start).

---
💡 *Want to go deeper?*
In my LinkedIn, I cover:
• System architecture and low-level concepts
• Principles of security and cryptography
• How to apply algorithms in real-world projects
• Documenting the journey of creating a social network from scratch

♦️ I am writing DETAILED guides on various topics.

🔗 [LinkedIn](https://linkedin.com/in/dima853) | 🔗 [Telegram](https://t.me/dima853_code) |

_Explanation source: [original post](https://leetcode.com/problems/find-the-minimum-amount-of-time-to-brew-potions/solutions/7261415/)_

```java
import java.util.*;

public class Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach3 {
    public long minTime(int[] skill, int[] mana) {
        int n = skill.length;
        int m = mana.length;

        long[] f = new long[n];
        
        for (int j = 0; j < m; j++) {
            long x = mana[j];
            long current = f[0]; 
            
            for (int i = 1; i < n; i++) {
                current = Math.max(current + (long) skill[i - 1] * x, f[i]);
            }
            
            f[n - 1] = current + (long) skill[n - 1] * x;
            
            for (int i = n - 2; i >= 0; i--) {
                f[i] = f[i + 1] - (long) skill[i + 1] * x;
            }
        }
        
        return f[n - 1];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3494_find_the_minimum_amount_of_time_to_brew_potions/java/Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach1Test.java)
- [`Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3494_find_the_minimum_amount_of_time_to_brew_potions/java/Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach2Test.java)
- [`Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3494_find_the_minimum_amount_of_time_to_brew_potions/java/Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

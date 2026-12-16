<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #781 — Rabbits in Forest

### *Bit Manipulation & Math · Array, Hash Table, Math, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#781** | 🟡 Medium | Array, Hash Table, Math, Greedy | [`Solution0781_RabbitsInForest_Approach1.java`](./Solution0781_RabbitsInForest_Approach1.java) · [`Solution0781_RabbitsInForest_Approach2.java`](./Solution0781_RabbitsInForest_Approach2.java) · [`Solution0781_RabbitsInForest_Approach3.java`](./Solution0781_RabbitsInForest_Approach3.java) | [Open Problem](https://leetcode.com/problems/rabbits-in-forest/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a forest with an unknown number of rabbits. We asked n rabbits **"How many other rabbits have the same color as you?"** and collected the answers in an integer array `answers` where `answers[i]` is the answer of the `i^th` rabbit.

Given the array `answers`, return _the minimum number of rabbits that could be in the forest_.

**Example 1:**
    
    
    **Input:** answers = [1,1,2]
    **Output:** 5
    **Explanation:**
    The two rabbits that answered "1" could both be the same color, say red.
    The rabbit that answered "2" can't be red or the answers would be inconsistent.
    Say the rabbit that answered "2" was blue.
    Then there should be 2 other blue rabbits in the forest that didn't answer into the array.
    The smallest possible number of rabbits in the forest is therefore 5: 3 that answered plus 2 that didn't.
    

**Example 2:**
    
    
    **Input:** answers = [10,10,10]
    **Output:** 11
    

**Constraints:**

  * `1 <= answers.length <= 1000`
  * `0 <= answers[i] < 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Hashmap In-depth |✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java — [`Solution0781_RabbitsInForest_Approach1.java`](./Solution0781_RabbitsInForest_Approach1.java)

#### 📝 Explanation

**🤔 Understanding the Question**

- There are `n` rabbits and each one tells how many rabbits he thinks have the **same colour as him** and you need to find the **minimum number of rabbits** that the forest could have.
- **For example :**

- So as each **red rabbit** thinks there could be one more red rabbit and the orange rabbit thinks there could be two more oranges,
- So the total number of rabbits is →
**red + orange** = 1 + 1 (two red's) + 1 (who says orange are present) + 2 (oranges) = 5.

---
**🚀 Using Hashmap**

- When a rabbit says there are `x` other rabbits who look like me, it means that there are → (number of rabbits who say `x` others look like me) / `x + 1` possible groups, that is,

- When a rabbit says how many other rabbits look like him, he does not include himself in the count.
- Like in the above image a rabbit says there are two more rabbits like him, this means that there are `x + 1` = `2 + 1` = `3` rabbits in total in the forest.
- This can also be rephrased as `me + x` others = `x + 1` people.
- So therefore we firstly use a hashmap to store `[colour, number of rabbits who said this colour]`.
- For every rabbit who said there are `x` other rabbits present we first divide the `x` rabbits into `x + 1` different colour groups.
- We take the **ceil** of this as the number of groups can't be less than the number of rabbits & it would cause a **rabbit overflow**.
- We then find the **minimum number of rabbits** that would fill up these groups.
- **For example :** If we have `nums` = `[1, 1, 1]`
- So the **size of group** will be →

- So `3 + 1` / `1 + 1` = `4` / `2` = `2`.
- **Using ceil** here is **important** to avoid cases where overflow of rabbits over the group could take place.
- **🕒 Time Complexity →** $$O(n)$$
- **💾 Space Complexity →** $$O(n)$$
---
**🚶‍♂️Example Walkthrough**

- For test case `2` : `nums` = `[10, 10, 10]`

- Each rabbits says that there are `10` other rabbits of its colour.
- So the map stores `mpp[10] = 3`, that is, `3` rabbits say that there are `10` others of the same colour.
- As each rabbit says that there are `x` others + itself, so the **size of the group** is →
- `x + 1` = `10 + 1` = `11`.
- Now using the formula → (number of rabbits who say `x` others) / `x + 1` = `3` / `11` = `1`. (as we're taking the ceil)
- Now `x + 1` × `1` = `11` × `1` = `11`
---
**🛠️ Hashmap Implementation**

_Explanation source: [original post](https://leetcode.com/problems/rabbits-in-forest/solutions/6668336/)_

```java
import java.util.*;

public class Solution0781_RabbitsInForest_Approach1 {
    public int numRabbits(int[] answers) {
        Map<Integer, Integer> mpp = new HashMap<>();
        for (int i : answers) mpp.put(i, mpp.getOrDefault(i, 0) + 1);

        int total = 0;
        for (Map.Entry<Integer, Integer> p : mpp.entrySet())
            total += Math.ceil((double)p.getValue() / (p.getKey() + 1)) * (p.getKey() + 1);

        return total;
    }
}
```

### 💡 Approach 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution0781_RabbitsInForest_Approach2.java`](./Solution0781_RabbitsInForest_Approach2.java)

#### 📝 Explanation

---

----

---
---

**🧠 Intuition**

Each rabbit's answer tells us **how many other rabbits share its color**. So if a rabbit says "2", it implies **a group of 3 rabbits (2 + itself)**. Multiple rabbits might give the same answer, but that doesn't guarantee they all belong to the same group.

Thus, we must:
- Count how many rabbits gave each answer.
- Group them in batches of (answer + 1).
- If the number of rabbits isn't a multiple of (answer + 1), we assume extra full groups to satisfy all claims.

---

**⚙️ Approach**

1. **Count Frequencies:** Use a hash map to count how many times each answer appears.
2. **Group Calculations:** For each unique answer `k`, compute how many full groups of size `k + 1` are required to satisfy all `v` rabbits.
3. **Total Rabbits:** Multiply the number of such groups by `k + 1` and sum up for all answers.

This ensures we don't underestimate the number of rabbits based on overlapping answers.

---

**📊 Complexity**

- **Time Complexity:** $$O(n)$$
  We traverse the input list once and then process each unique answer. Both operations are linear with respect to the size of the input.

- **Space Complexity:** $$O(n)$$
  In the worst case, all answers are unique, so we store up to $$n$$ keys in the map.

---

----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/rabbits-in-forest/solutions/6669671/)_

```java
import java.util.*;

public class Solution0781_RabbitsInForest_Approach2 {
    public int numRabbits(int[] answers) {
        Map<Integer, Integer> freq = new HashMap<>();

        for (int a : answers) {
            freq.put(a, freq.getOrDefault(a, 0) + 1);
        }

        int count = 0;
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            int k = entry.getKey();
            int v = entry.getValue();
            int groupSize = k + 1;
            int groups = (v + k) / groupSize;
            count += groups * groupSize;
        }

        return count;
    }
}
```

### 💡 Approach 3: 100% 💡||🧠 Minimum Rabbits in the Forest – Explained with Python, Java, and JavaScript 🐇 — [`Solution0781_RabbitsInForest_Approach3.java`](./Solution0781_RabbitsInForest_Approach3.java)

#### 📝 Explanation

**🐰 Rabbits in the Forest**

**🔍 Problem Summary**

Each rabbit gives a number `k`, which means:
> "There are **k other rabbits** that have the same color as me."

So the total group size for that rabbit must be `k + 1`.

🎯 **Goal:** Find the **minimum total number of rabbits** that could be in the forest, based on the responses.

---

**🧭 Strategy**

1. **Sort** the answers to easily group the same values.
2. For each value:
   - If the value is `0`, that rabbit is unique 🧍‍♂️ ➕ add 1 to the result.
   - If this is the start of a new group:
     - Add `k + 1` to the result 🧺 (new group of that color).
     - Track how many more of that type we can accept.
   - If we’re still inside a valid group:
     - Just fill the group 🧩 by decreasing the count.

---

**⚙️ How It Works (Example)**

Input: `[1, 1, 2]`

- Two rabbits say `1` ➡️ one group of size `2`
- One rabbit says `2` ➡️ must reserve a group of `3` even if we only saw one of them

✅ Result: `2 (from 1s) + 3 (from the 2)` = **5**

---

**⏱️ Complexity**

- **Time:** `O(n log n)` due to sorting
- **Space:** `O(1)` extra space (ignoring input)

---

---

**💻 Code**

---

_Explanation source: [original post](https://leetcode.com/problems/rabbits-in-forest/solutions/6668589/)_

```java
import java.util.*;

import java.util.Arrays;

public class Solution0781_RabbitsInForest_Approach3 {
    public int numRabbits(int[] answers) {
        Arrays.sort(answers);
        int res = 0, count = 0;

        for (int i = 0; i < answers.length; i++) {
            if (answers[i] == 0) {
                res++;  
            } else if (i == 0 || answers[i] != answers[i - 1] || count == 0) {
                res += answers[i] + 1;  
                count = answers[i];
            } else {
                count--;  
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0781_RabbitsInForest_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0781_rabbits_in_forest/java/Solution0781_RabbitsInForest_Approach1Test.java)
- [`Solution0781_RabbitsInForest_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0781_rabbits_in_forest/java/Solution0781_RabbitsInForest_Approach2Test.java)
- [`Solution0781_RabbitsInForest_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0781_rabbits_in_forest/java/Solution0781_RabbitsInForest_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

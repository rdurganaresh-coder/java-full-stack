<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1921 — Eliminate Maximum Number of Monsters

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1921** | 🟡 Medium | Array, Greedy, Sorting | [`Solution1921_EliminateMaximumNumberOfMonsters_Approach1.java`](./Solution1921_EliminateMaximumNumberOfMonsters_Approach1.java) · [`Solution1921_EliminateMaximumNumberOfMonsters_Approach2.java`](./Solution1921_EliminateMaximumNumberOfMonsters_Approach2.java) · [`Solution1921_EliminateMaximumNumberOfMonsters_Approach3.java`](./Solution1921_EliminateMaximumNumberOfMonsters_Approach3.java) | [Open Problem](https://leetcode.com/problems/eliminate-maximum-number-of-monsters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are playing a video game where you are defending your city from a group of `n` monsters. You are given a **0-indexed** integer array `dist` of size `n`, where `dist[i]` is the **initial distance** in kilometers of the `i^th` monster from the city.

The monsters walk toward the city at a **constant** speed. The speed of each monster is given to you in an integer array `speed` of size `n`, where `speed[i]` is the speed of the `i^th` monster in kilometers per minute.

You have a weapon that, once fully charged, can eliminate a **single** monster. However, the weapon takes **one minute** to charge. The weapon is fully charged at the very start.

You lose when any monster reaches your city. If a monster reaches the city at the exact moment the weapon is fully charged, it counts as a **loss** , and the game ends before you can use your weapon.

Return _the**maximum** number of monsters that you can eliminate before you lose, or _`n` _if you can eliminate all the monsters before they reach the city._

**Example 1:**
    
    
    **Input:** dist = [1,3,4], speed = [1,1,1]
    **Output:** 3
    **Explanation:**
    In the beginning, the distances of the monsters are [1,3,4]. You eliminate the first monster.
    After a minute, the distances of the monsters are [X,2,3]. You eliminate the second monster.
    After a minute, the distances of the monsters are [X,X,2]. You eliminate the third monster.
    All 3 monsters can be eliminated.

**Example 2:**
    
    
    **Input:** dist = [1,1,2,3], speed = [1,1,1,1]
    **Output:** 1
    **Explanation:**
    In the beginning, the distances of the monsters are [1,1,2,3]. You eliminate the first monster.
    After a minute, the distances of the monsters are [X,0,1,2], so you lose.
    You can only eliminate 1 monster.
    

**Example 3:**
    
    
    **Input:** dist = [3,2,4], speed = [5,3,2]
    **Output:** 1
    **Explanation:**
    In the beginning, the distances of the monsters are [3,2,4]. You eliminate the first monster.
    After a minute, the distances of the monsters are [X,0,2], so you lose.
    You can only eliminate 1 monster.
    

**Constraints:**

  * `n == dist.length == speed.length`
  * `1 <= n <= 10^5`
  * `1 <= dist[i], speed[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1921_EliminateMaximumNumberOfMonsters_Approach1.java`](./Solution1921_EliminateMaximumNumberOfMonsters_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

We first compute how many minutes each monster needs to reach the city, based on the initial position and speed.

Then, we sort our monsters by their arrival time.

> I tried to use min heap (second solution below), but, even with the bulk insert, it was slower than sorting (154 vs 116 ms).

Finally, we shoot monsters (in the arrival order), until a monster arrives earlier than we can make our next shot. For example, if we have made 5 shots, and the next monster arrives in 4 minutes, we lose.

**C++**

**Java**

**Python 3**

**Min Heap**

Note that this solution is slower than when sorting, perhaps related to the test cases. Min heap should be faster if we can eliminate less than `n` monsters.

**C++**

_Explanation source: [original post](https://leetcode.com/problems/eliminate-maximum-number-of-monsters/solutions/1314550/)_

```java
import java.util.*;

public class Solution1921_EliminateMaximumNumberOfMonsters_Approach1 {
    public int eliminateMaximum(int[] dist, int[] speed) {
        double[] arrival = new double[dist.length];
        for (int i = 0; i < dist.length; i++) {
            arrival[i] = (double) dist[i] / speed[i];
        }
        
        Arrays.sort(arrival);
        int ans = 0;
        
        for (int i = 0; i < arrival.length; i++) {
            if (arrival[i] <= i) {
                break;
            }
            
            ans++;
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1921_EliminateMaximumNumberOfMonsters_Approach2.java`](./Solution1921_EliminateMaximumNumberOfMonsters_Approach2.java)

```java
import java.util.*;

public class Solution1921_EliminateMaximumNumberOfMonsters_Approach2 {
    public int eliminateMaximum(int[] dist, int[] speed) {
        PriorityQueue<Double> heap = new PriorityQueue();
        for (int i = 0; i < dist.length; i++) {
            heap.add ((double) dist[i] / speed[i]);
        }
        
        int ans = 0;
        while (!heap.isEmpty()) {
            if (heap.remove() <= ans) {
                break;
            }
            
            ans++;
        }
        
        return ans;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1921_EliminateMaximumNumberOfMonsters_Approach3.java`](./Solution1921_EliminateMaximumNumberOfMonsters_Approach3.java)

```java
import java.util.*;

public class Solution1921_EliminateMaximumNumberOfMonsters_Approach3 {
    public int eliminateMaximum(int[] dist, int[] speed) {
        int n = dist.length;
        double[] arrivalTime = new double[n];
        for(int i = 0; i < n; i++){
            arrivalTime[i] = (double) dist[i] / speed[i];
        }
        Arrays.sort(arrivalTime);
        int res = 0;

        for(int i = 0; i < n; i++){
            if(arrivalTime[i] <= i)
                break;
            res++;    
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1921_EliminateMaximumNumberOfMonsters_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1921_eliminate_maximum_number_of_monsters/java/Solution1921_EliminateMaximumNumberOfMonsters_Approach1Test.java)
- [`Solution1921_EliminateMaximumNumberOfMonsters_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1921_eliminate_maximum_number_of_monsters/java/Solution1921_EliminateMaximumNumberOfMonsters_Approach2Test.java)
- [`Solution1921_EliminateMaximumNumberOfMonsters_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1921_eliminate_maximum_number_of_monsters/java/Solution1921_EliminateMaximumNumberOfMonsters_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

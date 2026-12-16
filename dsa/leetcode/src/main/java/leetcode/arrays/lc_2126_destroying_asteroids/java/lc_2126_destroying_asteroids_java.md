<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2126 — Destroying Asteroids

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2126** | 🟡 Medium | Array, Greedy, Sorting | [`Solution2126_DestroyingAsteroids_Approach1.java`](./Solution2126_DestroyingAsteroids_Approach1.java) · [`Solution2126_DestroyingAsteroids_Approach2.java`](./Solution2126_DestroyingAsteroids_Approach2.java) · [`Solution2126_DestroyingAsteroids_Approach3.java`](./Solution2126_DestroyingAsteroids_Approach3.java) | [Open Problem](https://leetcode.com/problems/destroying-asteroids/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `mass`, which represents the original mass of a planet. You are further given an integer array `asteroids`, where `asteroids[i]` is the mass of the `i^th` asteroid.

You can arrange for the planet to collide with the asteroids in **any arbitrary order**. If the mass of the planet is **greater than or equal to** the mass of the asteroid, the asteroid is **destroyed** and the planet **gains** the mass of the asteroid. Otherwise, the planet is destroyed.

Return `true` _if**all** asteroids can be destroyed. Otherwise, return _`false` _._

**Example 1:**
    
    
    **Input:** mass = 10, asteroids = [3,9,19,5,21]
    **Output:** true
    **Explanation:** One way to order the asteroids is [9,19,5,3,21]:
    - The planet collides with the asteroid with a mass of 9. New planet mass: 10 + 9 = 19
    - The planet collides with the asteroid with a mass of 19. New planet mass: 19 + 19 = 38
    - The planet collides with the asteroid with a mass of 5. New planet mass: 38 + 5 = 43
    - The planet collides with the asteroid with a mass of 3. New planet mass: 43 + 3 = 46
    - The planet collides with the asteroid with a mass of 21. New planet mass: 46 + 21 = 67
    All asteroids are destroyed.
    

**Example 2:**
    
    
    **Input:** mass = 5, asteroids = [4,9,23,4]
    **Output:** false
    **Explanation:** 
    The planet cannot ever gain enough mass to destroy the asteroid with a mass of 23.
    After the planet destroys the other asteroids, it will have a mass of 5 + 4 + 9 + 4 = 22.
    This is less than 23, so a collision would not destroy the last asteroid.

**Constraints:**

  * `1 <= mass <= 10^5`
  * `1 <= asteroids.length <= 10^5`
  * `1 <= asteroids[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2126_DestroyingAsteroids_Approach1.java`](./Solution2126_DestroyingAsteroids_Approach1.java)

```java
import java.util.*;

public class Solution2126_DestroyingAsteroids_Approach1 {

    public boolean asteroidsDestroyed(int mass, int[] asteroids) {
        Arrays.sort(asteroids); // Sort by mass in ascending order
        long currentMass = mass; // Preventing integer overflow
        for (int asteroid : asteroids) {
            // Traverse the asteroids in order, attempt to destroy and update mass or return the result
            if (currentMass < asteroid) {
                return false;
            }
            currentMass += asteroid;
        }
        return true; // Successfully destroy all asteroids
    }
}
```

### 💡 Approach 2: 🔥 Counting Sort | O(nlogn) -> O(n + m) — [`Solution2126_DestroyingAsteroids_Approach2.java`](./Solution2126_DestroyingAsteroids_Approach2.java)

#### 📝 Explanation

**Approach 1 (Greedy)**

[Jump to Optimized Approach](#approach-2-optimized-using-counting-sort)

Think of the planet like an Agar.io character or a snowball: by absorbing smaller asteroids first, it gains mass and can later absorb larger ones. Hitting a larger asteroid too early destroys the planet, so the best strategy is to always absorb the smallest available asteroid first.
1. Sort the array of asteroids in ascending order of their mass.
2. Iterate through the sorted array, comparing the planet's current mass to the asteroid's mass.
3. If the planet's mass is greater than or equal to the asteroid, absorb it (add its mass to the planet).
4. If at any point the planet's mass is less than the asteroid, it is impossible to proceed; return false.
5. If you successfully process the entire array, return true.

**Complexity**

- Time complexity: $O(N log N)$ for sorting
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(logN)$ for the stack space used in sorting.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
---

**Approach 2 (Optimized using Counting Sort)**

Instead of sorting all the asteroids, we can count how many asteroids exist for each mass.
* Create buckets where bucket `i` stores the number of asteroids with mass `i`. Then, go through the buckets from the smallest mass to the largest.
* For each bucket:
    * If it is empty, skip it.
    * If the planet's current mass is smaller than the bucket's mass, the planet cannot absorb those asteroids and is destroyed.
    * Otherwise, the planet absorbs all asteroids in that bucket, increasing its mass accordingly.

By processing the buckets from smallest to largest, we effectively handle the asteroids in sorted order without performing an explicit sorting operation.

**Complexity**

- Time Complexity: $O(N + M)$
    * $N$ =  no. of asteroids,  $M$ =  maximum mass among all asteroids
- Space Complexity: $O(M)$
    * array of size $M + 1$

_Explanation source: [original post](https://leetcode.com/problems/destroying-asteroids/solutions/8303648/)_

```java
import java.util.*;

public class Solution2126_DestroyingAsteroids_Approach2 {
    public boolean asteroidsDestroyed(int mass, int[] asteroids) {
        Arrays.sort(asteroids);
        long currentmass = mass;
        for(int i = 0; i < asteroids.length; i++) {
            if(asteroids[i] > currentmass) return false;
            currentmass += asteroids[i];
        }
        return true;
    }
}
```

### 💡 Approach 3: 🔥AOT BEATS 100% | SEE IT IN ACTION🔥 — [`Solution2126_DestroyingAsteroids_Approach3.java`](./Solution2126_DestroyingAsteroids_Approach3.java)

#### 📝 Explanation

> Hope this visual explanation made the intuition easier to grasp ❤️
> Wishing you success in your coding journey🤞

**[SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/2126-destroying-asteroids) 👇🔗**

> [Tap the title to understand quickly](https://code-crusaders-leetcode.vercel.app/potd/2126-destroying-asteroids) 🔗

[](https://code-crusaders-leetcode.vercel.app/potd/2126-destroying-asteroids)

---

**⚔️ [Attack on Titan Analogy](https://code-crusaders-leetcode.vercel.app/potd/2126-destroying-asteroids)**

> [Skip if not interested‼️](https://code-crusaders-leetcode.vercel.app/potd/2126-destroying-asteroids)

[](https://code-crusaders-leetcode.vercel.app/potd/2126-destroying-asteroids)

**[The Titan Recruitment Plan](https://code-crusaders-leetcode.vercel.app/potd/2126-destroying-asteroids) 🏰**

<details>
<summary> 👈 Tap to open </summary>

<br>

Imagine Commander Erwin is building an army.

Every Titan captured adds strength to humanity.

But there is one rule:

Example:

Defeat:

Army becomes:

Then:

Army becomes:

Then:

Army becomes:

Notice something?

The army keeps getting stronger.

Now imagine Levi says:

Result:

Instant defeat.

That's why Erwin always chooses:

Build strength.

Then challenge the giants.

Exactly what we do in this problem.

</details>

---

**[What Are We Actually Doing?](https://code-crusaders-leetcode.vercel.app/potd/2126-destroying-asteroids)**

We have:

and

If:

we destroy it and gain:

Otherwise:

Goal:

---

**[Key Insight](https://code-crusaders-leetcode.vercel.app/potd/2126-destroying-asteroids)**

The order matters.

Suppose:

Starting with:

fails immediately.

But after sorting:

we get:

Success.

So the greedy idea is:

---

**[Pattern](https://code-crusaders-leetcode.vercel.app/potd/2126-destroying-asteroids)**

| Signal                    | Technique           |
| ------------------------- | ------------------- |
| Order can be chosen       | Sorting             |
| Growing resource          | Greedy Accumulation |
| Need to survive all steps | Simulation          |
| Early impossible state    | Immediate Return    |

Pattern →

---

**[Walkthrough](https://code-crusaders-leetcode.vercel.app/potd/2126-destroying-asteroids)**

> [SEE IT IN ACTION‼️](https://code-crusaders-leetcode.vercel.app/potd/2126-destroying-asteroids)

Input:

After sorting:

| Asteroid | Planet Mass Before | Can Destroy? | Planet Mass After |
| -------- | ------------------ | ------------ | ----------------- |
| 3        | 10                 | ✅ Yes        | 13                |
| 5        | 13                 | ✅ Yes        | 18                |
| 9        | 18                 | ✅ Yes        | 27                |
| 19       | 27                 | ✅ Yes        | 46                |
| 21       | 46                 | ✅ Yes        | 67                |

Final:

Answer:

---

| Sorted Asteroids    |
| ------------------- |
| 3 → 5 → 9 → 19 → 21 |

Result:

Planet keeps growing.

Every collision makes future collisions easier.

That's the entire greedy idea:

---

**[Why Sorting Works?](https://code-crusaders-leetcode.vercel.app/potd/2126-destroying-asteroids)**

Suppose the smallest asteroid cannot be absorbed.

Then:

which means:

And if we can absorb the smallest asteroid:

which only helps future collisions.

That's why the greedy choice is always optimal.

---

**[Code](https://code-crusaders-leetcode.vercel.app/potd/2126-destroying-asteroids)**

---

**[Complexity](https://code-crusaders-leetcode.vercel.app/potd/2126-destroying-asteroids)**

| Metric | Value          |
| ------ | -------------- |
| Time   | **O(n log n)** |
| Space  | **O(1)**       |

---

**[Recap](https://code-crusaders-leetcode.vercel.app/potd/2126-destroying-asteroids)**

Core idea:

Why?

Greedy choice:

Failure condition:

Pattern:

---

| ---------------------------------------------------------- |
[](https://code-crusaders-leetcode.vercel.app/potd/2126-destroying-asteroids)

_Explanation source: [original post](https://leetcode.com/problems/destroying-asteroids/solutions/8303342/)_

```java
import java.util.*;

public class Solution2126_DestroyingAsteroids_Approach3 {
    public boolean asteroidsDestroyed(int mass, int[] asteroids) {
        Arrays.sort(asteroids);

        long currentMass = mass;

        for (int asteroid : asteroids) {
            if (currentMass < asteroid) {
                return false;
            }

            currentMass += asteroid;
        }

        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2126_DestroyingAsteroids_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2126_destroying_asteroids/java/Solution2126_DestroyingAsteroids_Approach1Test.java)
- [`Solution2126_DestroyingAsteroids_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2126_destroying_asteroids/java/Solution2126_DestroyingAsteroids_Approach2Test.java)
- [`Solution2126_DestroyingAsteroids_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2126_destroying_asteroids/java/Solution2126_DestroyingAsteroids_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

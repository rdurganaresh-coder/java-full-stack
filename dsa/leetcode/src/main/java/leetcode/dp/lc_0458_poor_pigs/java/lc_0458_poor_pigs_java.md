<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #458 — Poor Pigs

### *Dynamic Programming · Math, Dynamic Programming, Combinatorics*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#458** | 🔴 Hard | Math, Dynamic Programming, Combinatorics | [`Solution0458_PoorPigs.java`](./Solution0458_PoorPigs.java) | [Open Problem](https://leetcode.com/problems/poor-pigs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `buckets` buckets of liquid, where **exactly one** of the buckets is poisonous. To figure out which one is poisonous, you feed some number of (poor) pigs the liquid to see whether they will die or not. Unfortunately, you only have `minutesToTest` minutes to determine which bucket is poisonous.

You can feed the pigs according to these steps:

  1. Choose some live pigs to feed.
  2. For each pig, choose which buckets to feed it. The pig will consume all the chosen buckets simultaneously and will take no time. Each pig can feed from any number of buckets, and each bucket can be fed from by any number of pigs.
  3. Wait for `minutesToDie` minutes. You may **not** feed any other pigs during this time.
  4. After `minutesToDie` minutes have passed, any pigs that have been fed the poisonous bucket will die, and all others will survive.
  5. Repeat this process until you run out of time.



Given `buckets`, `minutesToDie`, and `minutesToTest`, return _the**minimum** number of pigs needed to figure out which bucket is poisonous within the allotted time_.

**Example 1:**
    
    
    **Input:** buckets = 4, minutesToDie = 15, minutesToTest = 15
    **Output:** 2
    **Explanation:** We can determine the poisonous bucket as follows:
    At time 0, feed the first pig buckets 1 and 2, and feed the second pig buckets 2 and 3.
    At time 15, there are 4 possible outcomes:
    - If only the first pig dies, then bucket 1 must be poisonous.
    - If only the second pig dies, then bucket 3 must be poisonous.
    - If both pigs die, then bucket 2 must be poisonous.
    - If neither pig dies, then bucket 4 must be poisonous.
    

**Example 2:**
    
    
    **Input:** buckets = 4, minutesToDie = 15, minutesToTest = 30
    **Output:** 2
    **Explanation:** We can determine the poisonous bucket as follows:
    At time 0, feed the first pig bucket 1, and feed the second pig bucket 2.
    At time 15, there are 2 possible outcomes:
    - If either pig dies, then the poisonous bucket is the one it was fed.
    - If neither pig dies, then feed the first pig bucket 3, and feed the second pig bucket 4.
    At time 30, one of the two pigs must die, and the poisonous bucket is the one it was fed.
    

**Constraints:**

  * `1 <= buckets <= 1000`
  * `1 <= minutesToDie <= minutesToTest <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Math solution - O(log n) — [`Solution0458_PoorPigs.java`](./Solution0458_PoorPigs.java)

#### 📝 Explanation

**Intuition**

Here's what i thought:
Dont just use pigs as alive or dead counters,
each pig tells us when it died, whether round 1 or round 2 or never...

so if we have 4 rounds--
one pig can give 5 different outcomes
if it dies in:

    dies in:    poisoned bucket:
    round 1  --   bucket 1
    round 2  --   bucket 2
    round 3  --   bucket 3
    round 4  --   bucket 4
so if one pig can give 5 outcomes (which is rounds+1)
1 pig -> 5 outcomes
2 pigs -> 5*5 = 25 outcomes
so for each pig we add, it multiplies our coverage by base

so what we're really solving is: minimum no of pigs where base^pigs
covers all buckets

**Approach**

calculate base = minutesToTest/minutesToDie + 1, this is how many indications one pig can give

start with n = 1
n refers to: with current no of pigs, how many buckets can you handle

keep multiplying n by base and count pigs until n >= buckets
the no of pigs we counted will be the answer.

**Complexity**

- Time complexity:
$$O(log(n))$$

- Space complexity:
 $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/poor-pigs/solutions/7818391/)_

```java
import java.util.*;

public class Solution0458_PoorPigs {
    public int poorPigs(int buckets, int minutesToDie, int minutesToTest) {
        int base = minutesToTest / minutesToDie + 1;
        int ans = 0;
        long n = 1;

        while (n < buckets) {
            n *= base;
            ans++;
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0458_PoorPigsTest.java`](../../../../../../test/java/leetcode/dp/lc_0458_poor_pigs/java/Solution0458_PoorPigsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

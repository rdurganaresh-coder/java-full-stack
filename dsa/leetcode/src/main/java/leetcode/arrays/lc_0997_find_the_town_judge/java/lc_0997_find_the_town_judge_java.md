<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #997 — Find the Town Judge

### *Arrays, Hashing & Greedy · Array, Hash Table, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#997** | 🟢 Easy | Array, Hash Table, Graph Theory | [`Solution0997_FindTheTownJudge.java`](./Solution0997_FindTheTownJudge.java) | [Open Problem](https://leetcode.com/problems/find-the-town-judge/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In a town, there are `n` people labeled from `1` to `n`. There is a rumor that one of these people is secretly the town judge.

If the town judge exists, then:

  1. The town judge trusts nobody.
  2. Everybody (except for the town judge) trusts the town judge.
  3. There is exactly one person that satisfies properties **1** and **2**.



You are given an array `trust` where `trust[i] = [a_i, b_i]` representing that the person labeled `a_i` trusts the person labeled `b_i`. If a trust relationship does not exist in `trust` array, then such a trust relationship does not exist.

Return _the label of the town judge if the town judge exists and can be identified, or return_`-1` _otherwise_.

**Example 1:**
    
    
    **Input:** n = 2, trust = [[1,2]]
    **Output:** 2
    

**Example 2:**
    
    
    **Input:** n = 3, trust = [[1,3],[2,3]]
    **Output:** 3
    

**Example 3:**
    
    
    **Input:** n = 3, trust = [[1,3],[2,3],[3,1]]
    **Output:** -1
    

**Constraints:**

  * `1 <= n <= 1000`
  * `0 <= trust.length <= 10^4`
  * `trust[i].length == 2`
  * All the pairs of `trust` are **unique**.
  * `a_i != b_i`
  * `1 <= a_i, b_i <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0997_FindTheTownJudge.java`](./Solution0997_FindTheTownJudge.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

**For example, with N = 5 and trust = [[1,3],[2,3],[4,3],[4,1],[5,3],[5,1],[5,4]], town judge will be 3.**

**In graph theory, we say the outdegree of a vertex (person) is the number of directed edges going out of it. For this graph, the outdegree of the vertex represents the number of other people that person trusts.**

**Likewise, we say that the indegree of a vertex (person) is the number of directed edges going into it. So here, it represents the number of people trusted by that person.**
SAME CONCEPT WE WILL USE BELOW
1. decrements the trust count of the first person in the pair. This is done because if the first person trusts the second person, it means that the first person does not trust themselves.
2. increments the trust count of the second person in the pair. This is done because if the first person trusts the second person, it means that the second person is trusted by the first person.
3. check if there is a person who is trusted by everyone except themselves (n-1 people) and if such person exists it returns the index of that person.
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

1. Initialize an empty array count of size n+1 to keep track of the number of people that trust or are trusted by a particular person.
2. Iterate through the trust array, for each pair of people, decrement the trust count of the first person and increment the trust count of the second person.
3. Iterate through the count array, for each person, check if their trust count is equal to n-1, if yes return that person\'s index, as that person is the judge.
4. If no such person is found, return -1 as no judge exists.
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: **O(n)**

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: **O(n)**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-town-judge/solutions/3088104/)_

```java
import java.util.*;

public class Solution0997_FindTheTownJudge {
    public int findJudge(int n, int[][] trust) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0997_FindTheTownJudgeTest.java`](../../../../../../test/java/leetcode/arrays/lc_0997_find_the_town_judge/java/Solution0997_FindTheTownJudgeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

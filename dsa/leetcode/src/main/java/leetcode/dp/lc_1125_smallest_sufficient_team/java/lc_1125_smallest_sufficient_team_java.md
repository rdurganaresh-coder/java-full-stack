<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1125 — Smallest Sufficient Team

### *Dynamic Programming · Array, Dynamic Programming, Bit Manipulation, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1125** | 🔴 Hard | Array, Dynamic Programming, Bit Manipulation, Bitmask | [`Solution1125_SmallestSufficientTeam_Approach1.java`](./Solution1125_SmallestSufficientTeam_Approach1.java) · [`Solution1125_SmallestSufficientTeam_Approach2.java`](./Solution1125_SmallestSufficientTeam_Approach2.java) | [Open Problem](https://leetcode.com/problems/smallest-sufficient-team/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In a project, you have a list of required skills `req_skills`, and a list of people. The `i^th` person `people[i]` contains a list of skills that the person has.

Consider a sufficient team: a set of people such that for every required skill in `req_skills`, there is at least one person in the team who has that skill. We can represent these teams by the index of each person.

  * For example, `team = [0, 1, 3]` represents the people with skills `people[0]`, `people[1]`, and `people[3]`.



Return _any sufficient team of the smallest possible size, represented by the index of each person_. You may return the answer in **any order**.

It is **guaranteed** an answer exists.

**Example 1:**
    
    
    **Input:** req_skills = ["java","nodejs","reactjs"], people = [["java"],["nodejs"],["nodejs","reactjs"]]
    **Output:** [0,2]
    

**Example 2:**
    
    
    **Input:** req_skills = ["algorithms","math","java","reactjs","csharp","aws"], people = [["algorithms","math","java"],["algorithms","math","reactjs"],["java","csharp","aws"],["reactjs","csharp"],["csharp","math"],["aws","java"]]
    **Output:** [1,2]
    

**Constraints:**

  * `1 <= req_skills.length <= 16`
  * `1 <= req_skills[i].length <= 16`
  * `req_skills[i]` consists of lowercase English letters.
  * All the strings of `req_skills` are **unique**.
  * `1 <= people.length <= 60`
  * `0 <= people[i].length <= 16`
  * `1 <= people[i][j].length <= 16`
  * `people[i][j]` consists of lowercase English letters.
  * All the strings of `people[i]` are **unique**.
  * Every skill in `people[i]` is a skill in `req_skills`.
  * It is guaranteed a sufficient team exists.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1125_SmallestSufficientTeam_Approach1.java`](./Solution1125_SmallestSufficientTeam_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The goal is to find the smallest team of people that can cover all of the required skills.
We can apply dp solution, where
`dp[skills]` is a sufficient team to satisfy a required `skills` set.
<br>

**Explanation**

First creates a map of skills to `skill index`,
so that it can quickly look up which skill corresponds to which index.

We use the bit mask to represent a skills set.
`req_skills[0]` is `1 << 0`
`req_skills[i]` is `1 << 1`
`req_skills[n - 1]` is `1 << (n - 1)`
Then a skills set can be expressed as an integer bit mask.

Then creates a hashmap `dp` for size `1 << n`.
`dp[skills]` will contain the indices of the people required to satisfy the skills.

We loops through the people,
and for each person, find his `cur_skill` bit mask.
Then we check all `dp[prev]` in the existing `dp`.
we combine the new skills `comb = prev | cur_skill`
and then check if `dp[comb]` not found or `dp[comb].size() > 1 + dp[prev].size()`,
then we can update `dp[comb]` by `dp[prev] + [this person]`

We continuly do this and finally,
returns the indices of the people `dp[(1 << n) - 1]` with all skills covered.
<br>

**Complexity**

Time `O(people * 2^skill)`
Space `O(2^skill)`
<br>

**Java:**

**C++:**

**Python:**

_Explanation source: [original post](https://leetcode.com/problems/smallest-sufficient-team/solutions/334572/)_

```java
import java.util.*;

public class Solution1125_SmallestSufficientTeam_Approach1 {
    public int[] smallestSufficientTeam(String[] req_skills, List<List<String>> people) {
        int n = people.size(), m = req_skills.length;
        HashMap<String, Integer> skillId = new HashMap<String, Integer>();
        for (int i = 0; i < m; i++) {
            skillId.put(req_skills[i], i);
        }
        int skillsMaskOfPerson[] = new int[n];
        for (int i = 0; i < n; i++) {
            for (String skill : people.get(i)) {
                skillsMaskOfPerson[i] |= 1 << skillId.get(skill);
            }
        }
        long dp[] = new long [1 << m];
        Arrays.fill(dp, (1L << n) - 1);
        dp[0] = 0;
        for (int skillsMask = 1; skillsMask < (1 << m); skillsMask++) {
            for (int i = 0; i < n; i++) {
                int smallerSkillsMask = skillsMask & ~skillsMaskOfPerson[i];
                if (smallerSkillsMask != skillsMask) {
                    long peopleMask = dp[smallerSkillsMask] | (1L << i);
                    if (Long.bitCount(peopleMask) < Long.bitCount(dp[skillsMask])) {
                        dp[skillsMask] = peopleMask;
                    }
                }
            }
        }
        long answerMask = dp[(1 << m) - 1];
        int ans[] = new int [Long.bitCount(answerMask)];
        int ptr = 0;
        for (int i = 0; i < n; i++) {
            if (((answerMask >> i) & 1) == 1) {
                ans[ptr++] = i;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1125_SmallestSufficientTeam_Approach2.java`](./Solution1125_SmallestSufficientTeam_Approach2.java)

```java
import java.util.*;

public class Solution1125_SmallestSufficientTeam_Approach2 {
    int n;
    int skillsMaskOfPerson[];
    long dp[];
    private Long f(int skillsMask) {
        if (skillsMask == 0) {
            return 0L;
        }
        if (dp[skillsMask] != -1) {
            return dp[skillsMask];
        }
        for (int i = 0; i < n; i++) {
            int smallerSkillsMask = skillsMask & ~skillsMaskOfPerson[i];
            if (smallerSkillsMask != skillsMask) {
                long peopleMask = f(smallerSkillsMask) | (1L << i);
                if (dp[skillsMask] == -1 || Long.bitCount(peopleMask) <
                                                Long.bitCount(dp[skillsMask])) {
                    dp[skillsMask] = peopleMask;
                }
            }
        }
        return dp[skillsMask];
    }
    public int[] smallestSufficientTeam(String[] req_skills, List<List<String>> people) {
        n = people.size();
        int m = req_skills.length;
        HashMap<String, Integer> skillId = new HashMap<String, Integer>();
        for (int i = 0; i < m; i++) {
            skillId.put(req_skills[i], i);
        }
        skillsMaskOfPerson = new int[n];
        for (int i = 0; i < n; i++) {
            for (String skill : people.get(i)) {
                skillsMaskOfPerson[i] |= 1 << skillId.get(skill);
            }
        }
        dp = new long [1 << m];
        Arrays.fill(dp, -1);
        long answerMask = f((1 << m) - 1);
        int ans[] = new int [Long.bitCount(answerMask)];
        int ptr = 0;
        for (int i = 0; i < n; i++) {
            if (((answerMask >> i) & 1) == 1) {
                ans[ptr++] = i;
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1125_SmallestSufficientTeam_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1125_smallest_sufficient_team/java/Solution1125_SmallestSufficientTeam_Approach1Test.java)
- [`Solution1125_SmallestSufficientTeam_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1125_smallest_sufficient_team/java/Solution1125_SmallestSufficientTeam_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

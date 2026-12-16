<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1431 — Kids With the Greatest Number of Candies

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1431** | 🟢 Easy | Array | [`Solution1431_KidsWithTheGreatestNumberOfCandies_Approach1.java`](./Solution1431_KidsWithTheGreatestNumberOfCandies_Approach1.java) · [`Solution1431_KidsWithTheGreatestNumberOfCandies_Approach2.java`](./Solution1431_KidsWithTheGreatestNumberOfCandies_Approach2.java) | [Open Problem](https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` kids with candies. You are given an integer array `candies`, where each `candies[i]` represents the number of candies the `i^th` kid has, and an integer `extraCandies`, denoting the number of extra candies that you have.

Return _a boolean array_`result` _of length_`n` _, where_`result[i]`_is_`true` _if, after giving the_`i^th` _kid all the_`extraCandies` _, they will have the**greatest** number of candies among all the kids_ _, or_`false` _otherwise_.

Note that **multiple** kids can have the **greatest** number of candies.

**Example 1:**
    
    
    **Input:** candies = [2,3,5,1,3], extraCandies = 3
    **Output:** [true,true,true,false,true] 
    **Explanation:** If you give all extraCandies to:
    - Kid 1, they will have 2 + 3 = 5 candies, which is the greatest among the kids.
    - Kid 2, they will have 3 + 3 = 6 candies, which is the greatest among the kids.
    - Kid 3, they will have 5 + 3 = 8 candies, which is the greatest among the kids.
    - Kid 4, they will have 1 + 3 = 4 candies, which is not the greatest among the kids.
    - Kid 5, they will have 3 + 3 = 6 candies, which is the greatest among the kids.
    

**Example 2:**
    
    
    **Input:** candies = [4,2,1,1,2], extraCandies = 1
    **Output:** [true,false,false,false,false] 
    **Explanation:** There is only 1 extra candy.
    Kid 1 will always have the greatest number of candies, even if a different kid is given the extra candy.
    

**Example 3:**
    
    
    **Input:** candies = [12,1,12], extraCandies = 10
    **Output:** [true,false,true]
    

**Constraints:**

  * `n == candies.length`
  * `2 <= n <= 100`
  * `1 <= candies[i] <= 100`
  * `1 <= extraCandies <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1431_KidsWithTheGreatestNumberOfCandies_Approach1.java`](./Solution1431_KidsWithTheGreatestNumberOfCandies_Approach1.java)

```java
import java.util.*;

public class Solution1431_KidsWithTheGreatestNumberOfCandies_Approach1 {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        // Find out the greatest number of candies among all the kids.
        int maxCandies = 0;
        for (int candy : candies) {
            maxCandies = Math.max(candy, maxCandies);
        }
        // For each kid, check if they will have greatest number of candies
        // among all the kids.
        List<Boolean> result = new ArrayList<>();
        for (int candy : candies) {
            result.add(candy + extraCandies >= maxCandies);
        }

        return result;
    }
}
```

### 💡 Approach 2: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution1431_KidsWithTheGreatestNumberOfCandies_Approach2.java`](./Solution1431_KidsWithTheGreatestNumberOfCandies_Approach2.java)

#### 📝 Explanation

**Intuition**

This problem asks us to determine which kids can have the greatest number of candies if we give them all the extra candies. For each kid, we need to check if their current candies plus all extra candies would be at least as much as the current maximum. We need to find the current maximum first, then check each kid against this threshold.

**Approach**

We'll use a maximum-based threshold comparison strategy:
1. **Find current maximum**: Determine the highest number of candies any kid currently has
2. **Individual evaluation**: For each kid, calculate their potential total (current + extra)
3. **Threshold comparison**: Check if potential total meets or exceeds the current maximum
4. **Boolean collection**: Store true if they can reach maximum, false otherwise
5. **Result compilation**: Return the list of boolean results for all kids

This approach efficiently evaluates each kid's potential by comparing against a pre-computed maximum.

**Complexity**

- Time complexity: $$O(n)$$
  Where n is the number of kids. Finding max takes O(n), then checking each kid takes O(n).

- Space complexity: $$O(n)$$
  We create a result list storing one boolean value for each kid.

**Code (My Initial Approach)**

_Explanation source: [original post](https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/solutions/7250128/)_

```java
import java.util.*;

public class Solution1431_KidsWithTheGreatestNumberOfCandies_Approach2 {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int maxCandy = Arrays.stream(candies).max().getAsInt();
        List<Boolean> result = new ArrayList<>();

        for (int candy : candies) {
            result.add(candy + extraCandies >= maxCandy);
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1431_KidsWithTheGreatestNumberOfCandies_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1431_kids_with_the_greatest_number_of_candies/java/Solution1431_KidsWithTheGreatestNumberOfCandies_Approach1Test.java)
- [`Solution1431_KidsWithTheGreatestNumberOfCandies_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1431_kids_with_the_greatest_number_of_candies/java/Solution1431_KidsWithTheGreatestNumberOfCandies_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

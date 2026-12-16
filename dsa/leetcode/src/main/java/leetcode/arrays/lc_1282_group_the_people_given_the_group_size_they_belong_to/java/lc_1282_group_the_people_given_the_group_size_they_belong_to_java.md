<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1282 — Group the People Given the Group Size They Belong To

### *Arrays, Hashing & Greedy · Array, Hash Table, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1282** | 🟡 Medium | Array, Hash Table, Greedy | [`Solution1282_GroupThePeopleGivenTheGroupSizeTheyBelongTo.java`](./Solution1282_GroupThePeopleGivenTheGroupSizeTheyBelongTo.java) | [Open Problem](https://leetcode.com/problems/group-the-people-given-the-group-size-they-belong-to/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` people that are split into some unknown number of groups. Each person is labeled with a **unique ID** from `0` to `n - 1`.

You are given an integer array `groupSizes`, where `groupSizes[i]` is the size of the group that person `i` is in. For example, if `groupSizes[1] = 3`, then person `1` must be in a group of size `3`.

Return  _a list of groups such that each person`i` is in a group of size `groupSizes[i]`_.

Each person should appear in **exactly one group** , and every person must be in a group. If there are multiple answers, **return any of them**. It is **guaranteed** that there will be **at least one** valid solution for the given input.

**Example 1:**
    
    
    **Input:** groupSizes = [3,3,3,3,3,1,3]
    **Output:** [[5],[0,1,2],[3,4,6]]
    **Explanation:** 
    The first group is [5]. The size is 1, and groupSizes[5] = 1.
    The second group is [0,1,2]. The size is 3, and groupSizes[0] = groupSizes[1] = groupSizes[2] = 3.
    The third group is [3,4,6]. The size is 3, and groupSizes[3] = groupSizes[4] = groupSizes[6] = 3.
    Other possible solutions are [[2,1,6],[5],[0,4,3]] and [[5],[0,6,2],[4,3,1]].
    

**Example 2:**
    
    
    **Input:** groupSizes = [2,1,3,3,3,2]
    **Output:** [[1],[0,5],[2,3,4]]
    

**Constraints:**

  * `groupSizes.length == n`
  * `1 <= n <= 500`
  * `1 <= groupSizes[i] <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1282_GroupThePeopleGivenTheGroupSizeTheyBelongTo.java`](./Solution1282_GroupThePeopleGivenTheGroupSizeTheyBelongTo.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Comprehensive Guide to Solving "Group the People Given the Group Size They Belong To": Hash Table and Greedy Approaches**

**Introduction & Problem Statement**

Hello, coding enthusiasts! Today, we\'re diving into a fascinating problem that deals with grouping people based on certain constraints\u2014aptly named **Group the People Given the Group Size They Belong To**. You are given an array `groupSizes`, where `groupSizes[i]` represents the size of the group that person `i` belongs to. Your task is to return a list of groups such that each person `i` is in a group of size `groupSizes[i]`.

**Key Concepts and Constraints**

**What Makes this Problem Unique?**

1. **Grouping**:
   Each person is associated with a group size, and they should be grouped accordingly. For example, if `groupSizes[3] = 2`, person 3 must belong to a group of size 2.

2. **Multiplicity**:
   There can be multiple groups of the same size. For example, if there are four people with `groupSizes = [2, 2, 2, 2]`, they can be split into two groups of size 2.

3. **Constraints**:
   - The length of `groupSizes`, $$ n $$, is between 1 and 500.
   - The group size for any individual, $$ groupSizes[i] $$, is between 1 and $$ n $$.

---

**Live Coding + Explain + Hash Table**

**Strategies to Tackle the Problem**

**Greedy Algorithm: Grouping on the Fly**

**What is a Greedy Algorithm?**

Imagine you\'re putting together a puzzle. Instead of meticulously planning how all the pieces will fit, you start by connecting any two that match. You proceed in this manner, one piece at a time, until the puzzle is complete. This is the essence of a Greedy Algorithm\u2014you make the most logical or straightforward choice at each step without worrying about future implications.

**Detailed Steps**

**Step 1: Initialize Temporary Storage (Hash Table)**

- **Why use a Hash Table?**
  A hash table allows you to store and look up group sizes and corresponding members efficiently. For each group size, you\'ll keep a list of members who should belong to groups of that size.

**Step 2: Iterate and Group**

- **Why iterate through `groupSizes`?**
  For each person $$ i $$ with a group size $$ \\text{groupSizes}[i] $$, you\'ll add them to the temporary list associated with that group size in the hash table.

- **When to form a group?**
  Whenever the temporary list reaches the desired group size, you\'ll pull those members out and form a group, clearing that list for that size in the hash table.

**Step 3: Return the Groups**

- **What is the output?**
  Once you\'ve iterated through all people, the groups will be formed, and you can return them as a list of lists.

**Time and Space Complexity**

- **Time Complexity**: The Greedy Algorithm runs in linear time, $$ O(n) $$, as you only iterate through the list once.

- **Space Complexity**: The space complexity is also $$ O(n) $$, as the hash table stores all the group members before they are grouped.

**Performance**

| Language   | Time (ms) | Memory (MB) |
|------------|-----------|-------------|
| Go         | 0         | 5.2         |
| Rust       | 2         | 2.2         |
| C++        | 6         | 12.5        |
| Java       | 8         | 44.2        |
| PHP        | 16        | 19.2        |
| Python3    | 67        | 16.5        |
| JavaScript | 70        | 47.4        |
| C#         | 114       | 48.2        |

**Live Coding in GO**

**Code Highlights and Best Practices**

- The Greedy Algorithm is straightforward and efficient, offering a simple yet powerful way to solve the problem.
- Using a hash table for temporary storage makes the algorithm both easy to understand and efficient.
- The algorithm only iterates through the list once, making it highly efficient in terms of time complexity.

By mastering this Greedy Algorithm approach, you\'ll be well-equipped to tackle other grouping or partitioning problems, which are common in coding interviews and competitive programming. So, are you ready to group some people? Let\'s get coding!

_Explanation source: [original post](https://leetcode.com/problems/group-the-people-given-the-group-size-they-belong-to/solutions/4028895/)_

```java
import java.util.*;

public class Solution1282_GroupThePeopleGivenTheGroupSizeTheyBelongTo {
    public List<List<Integer>> groupThePeople(int[] groupSizes) {
        List<List<Integer>> ans = new ArrayList<>();
        
        // A map from group size to the list of indices that are there in the group.
        Map<Integer, List<Integer>> szToGroup = new HashMap<>();
        for (int i = 0; i < groupSizes.length; i++) {
            if (!szToGroup.containsKey(groupSizes[i])) {
                szToGroup.put(groupSizes[i], new ArrayList<>());
            }
            
            List<Integer> group = szToGroup.get(groupSizes[i]);
            group.add(i);

            // When the list size equals the group size, empty it and store it in the answer.
            if (group.size() == groupSizes[i]) {
                ans.add(group);
                szToGroup.remove(groupSizes[i]);
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1282_GroupThePeopleGivenTheGroupSizeTheyBelongToTest.java`](../../../../../../test/java/leetcode/arrays/lc_1282_group_the_people_given_the_group_size_they_belong_to/java/Solution1282_GroupThePeopleGivenTheGroupSizeTheyBelongToTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

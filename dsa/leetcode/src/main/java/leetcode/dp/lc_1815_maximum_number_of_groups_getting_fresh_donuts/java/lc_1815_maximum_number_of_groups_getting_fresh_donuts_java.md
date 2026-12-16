<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1815 — Maximum Number of Groups Getting Fresh Donuts

### *Dynamic Programming · Array, Dynamic Programming, Bit Manipulation, Memoization, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1815** | 🔴 Hard | Array, Dynamic Programming, Bit Manipulation, Memoization, Bitmask | [`Solution1815_MaximumNumberOfGroupsGettingFreshDonuts.java`](./Solution1815_MaximumNumberOfGroupsGettingFreshDonuts.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-groups-getting-fresh-donuts/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a donuts shop that bakes donuts in batches of `batchSize`. They have a rule where they must serve **all** of the donuts of a batch before serving any donuts of the next batch. You are given an integer `batchSize` and an integer array `groups`, where `groups[i]` denotes that there is a group of `groups[i]` customers that will visit the shop. Each customer will get exactly one donut.

When a group visits the shop, all customers of the group must be served before serving any of the following groups. A group will be happy if they all get fresh donuts. That is, the first customer of the group does not receive a donut that was left over from the previous group.

You can freely rearrange the ordering of the groups. Return _the**maximum** possible number of happy groups after rearranging the groups._

**Example 1:**
    
    
    **Input:** batchSize = 3, groups = [1,2,3,4,5,6]
    **Output:** 4
    **Explanation:** You can arrange the groups as [6,2,4,5,1,3]. Then the 1^st, 2^nd, 4^th, and 6^th groups will be happy.
    

**Example 2:**
    
    
    **Input:** batchSize = 4, groups = [1,3,2,5,2,2,1,6]
    **Output:** 4
    

**Constraints:**

  * `1 <= batchSize <= 9`
  * `1 <= groups.length <= 30`
  * `1 <= groups[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Maximum Number of Groups Getting Fresh Donuts — [`Solution1815_MaximumNumberOfGroupsGettingFreshDonuts.java`](./Solution1815_MaximumNumberOfGroupsGettingFreshDonuts.java)

#### 📝 Explanation

Maximum Number of Groups Getting Fresh Donuts

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-groups-getting-fresh-donuts/solutions/6919616/)_

```java
import java.util.*;

public class Solution1815_MaximumNumberOfGroupsGettingFreshDonuts {
    private HashMap<String, Integer> memo = new HashMap<>();
    private int batchSize;
    public int maxHappyGroups(int batchSize, int[] groups) {
        this.batchSize = batchSize;
        int[] counts = new int[batchSize];

        for (int group : groups) {
            counts[group % batchSize]++;
        }

        int result = counts[0];
        counts[0] = 0;

        for (int i = 1; i <= batchSize / 2; i++) {
            if (i * 2 == batchSize) {
                result = result + counts[i] / 2;
                counts[i] %= 2;
            }
            else {
                int pairs = Math.min(counts[i], counts[batchSize - i]);
                result = result + pairs;
                counts[i] = counts[i] - pairs;
                counts[batchSize - i] = counts[batchSize - i] - pairs;
            }
        }
        return result + dfs(counts, 0);

    }

    private int dfs(int[] counts, int leftover) {
        int totalGroups = 0;
        for (int count : counts) {
            totalGroups = totalGroups + count;
        }
        if (totalGroups == 0) return 0;

        String key = Arrays.toString(counts) + "," + leftover;

        if (memo.containsKey(key)) {
            return memo.get(key);
        }
        int maxHappy = 0;
        for (int remainder = 1; remainder < batchSize; remainder++) {
            if (counts[remainder] > 0) {
                int[] newCounts = counts.clone();
                newCounts[remainder]--;
                int newLeftover = (leftover + remainder) % batchSize;

                int happy = (leftover == 0) ? 1 : 0;
                maxHappy = Math.max(maxHappy, happy + dfs(newCounts, newLeftover));
            }
        }

        memo.put(key, maxHappy);
        return maxHappy;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1815_MaximumNumberOfGroupsGettingFreshDonutsTest.java`](../../../../../../test/java/leetcode/dp/lc_1815_maximum_number_of_groups_getting_fresh_donuts/java/Solution1815_MaximumNumberOfGroupsGettingFreshDonutsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

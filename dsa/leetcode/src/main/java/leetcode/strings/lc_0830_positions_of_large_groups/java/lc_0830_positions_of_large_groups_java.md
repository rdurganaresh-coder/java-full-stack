<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #830 — Positions of Large Groups

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#830** | 🟢 Easy | String | [`Solution0830_PositionsOfLargeGroups.java`](./Solution0830_PositionsOfLargeGroups.java) | [Open Problem](https://leetcode.com/problems/positions-of-large-groups/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In a string `s` of lowercase letters, these letters form consecutive groups of the same character.

For example, a string like `s = "abbxxxxzyy"` has the groups `"a"`, `"bb"`, `"xxxx"`, `"z"`, and `"yy"`.

A group is identified by an interval `[start, end]`, where `start` and `end` denote the start and end indices (inclusive) of the group. In the above example, `"xxxx"` has the interval `[3,6]`.

A group is considered **large** if it has 3 or more characters.

Return  _the intervals of every**large** group sorted in **increasing order by start index**_.

**Example 1:**
    
    
    **Input:** s = "abbxxxxzzy"
    **Output:** [[3,6]]
    **Explanation:** "xxxx" is the only large group with start index 3 and end index 6.
    

**Example 2:**
    
    
    **Input:** s = "abc"
    **Output:** []
    **Explanation:** We have groups "a", "b", and "c", none of which are large groups.
    

**Example 3:**
    
    
    **Input:** s = "abcdddeeeeaabbbcd"
    **Output:** [[3,5],[6,9],[12,14]]
    **Explanation:** The large groups are "ddd", "eeee", and "bbb".
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s` contains lowercase English letters only.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0830_PositionsOfLargeGroups.java`](./Solution0830_PositionsOfLargeGroups.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Complexity**

- Time complexity:O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/positions-of-large-groups/solutions/5864696/)_

```java
import java.util.*;

public class Solution0830_PositionsOfLargeGroups {
    public List<List<Integer>> largeGroupPositions(String S) {
        List<List<Integer>> ans = new ArrayList();
        int i = 0, N = S.length(); // i is the start of each group
        for (int j = 0; j < N; ++j) {
            if (j == N-1 || S.charAt(j) != S.charAt(j+1)) {
                // Here, [i, j] represents a group.
                if (j-i+1 >= 3)
                    ans.add(Arrays.asList(new Integer[]{i, j}));
                i = j + 1;
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0830_PositionsOfLargeGroupsTest.java`](../../../../../../test/java/leetcode/strings/lc_0830_positions_of_large_groups/java/Solution0830_PositionsOfLargeGroupsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

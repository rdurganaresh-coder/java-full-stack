<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #354 — Russian Doll Envelopes

### *Dynamic Programming · Array, Binary Search, Dynamic Programming, Sorting, Longest Increasing Subsequence*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#354** | 🔴 Hard | Array, Binary Search, Dynamic Programming, Sorting, Longest Increasing Subsequence | [`Solution0354_RussianDollEnvelopes.java`](./Solution0354_RussianDollEnvelopes.java) | [Open Problem](https://leetcode.com/problems/russian-doll-envelopes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D array of integers `envelopes` where `envelopes[i] = [w_i, h_i]` represents the width and the height of an envelope.

One envelope can fit into another if and only if both the width and height of one envelope are greater than the other envelope's width and height.

Return _the maximum number of envelopes you can Russian doll (i.e., put one inside the other)_.

**Note:** You cannot rotate an envelope.

**Example 1:**
    
    
    **Input:** envelopes = [[5,4],[6,4],[6,7],[2,3]]
    **Output:** 3
    **Explanation:** The maximum number of envelopes you can Russian doll is 3 ([2,3] => [5,4] => [6,7]).
    

**Example 2:**
    
    
    **Input:** envelopes = [[1,1],[1,1],[1,1]]
    **Output:** 1
    

**Constraints:**

  * `1 <= envelopes.length <= 10^5`
  * `envelopes[i].length == 2`
  * `1 <= w_i, h_i <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0354_RussianDollEnvelopes.java`](./Solution0354_RussianDollEnvelopes.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

1. Sort the array. Ascend on width and descend on height if width are same.
 2. Find the [longest increasing subsequence][1] based on height.

----------

 - Since the width is increasing, we only need to consider height.
 - [3, 4] cannot contains [3, 3], so we need to put [3, 4] before [3, 3] when sorting otherwise it will be counted as an increasing number if the order is [3, 3], [3, 4]

----------

    public int maxEnvelopes(int[][] envelopes) {
        if(envelopes == null || envelopes.length == 0
           || envelopes[0] == null || envelopes[0].length != 2)
            return 0;
        Arrays.sort(envelopes, new Comparator<int[]>(){
            public int compare(int[] arr1, int[] arr2){
                if(arr1[0] == arr2[0])
                    return arr2[1] - arr1[1];
                else
                    return arr1[0] - arr2[0];
           }
        });
        int dp[] = new int[envelopes.length];
        int len = 0;
        for(int[] envelope : envelopes){
            int index = Arrays.binarySearch(dp, 0, len, envelope[1]);
            if(index < 0)
                index = -(index + 1);
            dp[index] = envelope[1];
            if(index == len)
                len++;
        }
        return len;
    }

  [1]: https://leetcode.com/problems/longest-increasing-subsequence/

_Explanation source: [original post](https://leetcode.com/problems/russian-doll-envelopes/solutions/82763/)_

```java
import java.util.*;

public class Solution0354_RussianDollEnvelopes {
    public int maxEnvelopes(int[][] envelopes) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0354_RussianDollEnvelopesTest.java`](../../../../../../test/java/leetcode/dp/lc_0354_russian_doll_envelopes/java/Solution0354_RussianDollEnvelopesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2107 — Number of Unique Flavors After Sharing K Candies

### *Sliding Window & Two Pointers · Array, Hash Table, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2107** | 🟡 Medium | Array, Hash Table, Sliding Window | [`Solution2107_NumberOfUniqueFlavorsAfterSharingKCandies.java`](./Solution2107_NumberOfUniqueFlavorsAfterSharingKCandies.java) | [Open Problem](https://leetcode.com/problems/number-of-unique-flavors-after-sharing-k-candies/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/number-of-unique-flavors-after-sharing-k-candies/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2107_NumberOfUniqueFlavorsAfterSharingKCandies.java`](./Solution2107_NumberOfUniqueFlavorsAfterSharingKCandies.java)

```java
import java.util.*;

import java.util.HashMap;
import java.util.Map;

public class Solution2107_NumberOfUniqueFlavorsAfterSharingKCandies {

    public int shareCandies(int[] candies, int k) {
        int uniqueFlav = 0;

        // Store the total number of unique flavors in the array.
        Map<Integer, Integer> flavFreq = new HashMap<>();
        for (int c : candies) {
            flavFreq.put(c, flavFreq.getOrDefault(c, 0) + 1);
            if (flavFreq.get(c) == 1) {
                uniqueFlav++;
            }
        }

        // Get the flavors used completely in the window.
        int usedInWindow = 0;
        for (int i = 0; i < k; i++) {
            flavFreq.put(candies[i], flavFreq.get(candies[i]) - 1);
            if (flavFreq.get(candies[i]) == 0) {
                usedInWindow++;
            }
        }

        // Get the flavors in the remaining array currently.
        int maxFlav = uniqueFlav - usedInWindow;

        // Slide the window to the right.
        for (int i = k; i < candies.length; i++) {
            // Remove the candy on the left end from the window.
            flavFreq.put(candies[i - k], flavFreq.get(candies[i - k]) + 1);
            if (flavFreq.get(candies[i - k]) == 1) {
                usedInWindow--;
            }

            // Add the candy on the right end at index i.
            flavFreq.put(candies[i], flavFreq.get(candies[i]) - 1);
            if (flavFreq.get(candies[i]) == 0) {
                usedInWindow++;
            }

            maxFlav = Math.max(maxFlav, uniqueFlav - usedInWindow);
        }

        return maxFlav;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2107_NumberOfUniqueFlavorsAfterSharingKCandiesTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_2107_number_of_unique_flavors_after_sharing_k_candies/java/Solution2107_NumberOfUniqueFlavorsAfterSharingKCandiesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

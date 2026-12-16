<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #599 — Minimum Index Sum of Two Lists

### *Strings · Array, Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#599** | 🟢 Easy | Array, Hash Table, String | [`Solution0599_MinimumIndexSumOfTwoLists_Approach1.java`](./Solution0599_MinimumIndexSumOfTwoLists_Approach1.java) · [`Solution0599_MinimumIndexSumOfTwoLists_Approach2.java`](./Solution0599_MinimumIndexSumOfTwoLists_Approach2.java) · [`Solution0599_MinimumIndexSumOfTwoLists_Approach3.java`](./Solution0599_MinimumIndexSumOfTwoLists_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-index-sum-of-two-lists/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two arrays of strings `list1` and `list2`, find the **common strings with the least index sum**.

A **common string** is a string that appeared in both `list1` and `list2`.

A **common string with the least index sum** is a common string such that if it appeared at `list1[i]` and `list2[j]` then `i + j` should be the minimum value among all the other **common strings**.

Return _all the**common strings with the least index sum**_. Return the answer in **any order**.

**Example 1:**
    
    
    **Input:** list1 = ["Shogun","Tapioca Express","Burger King","KFC"], list2 = ["Piatti","The Grill at Torrey Pines","Hungry Hunter Steakhouse","Shogun"]
    **Output:** ["Shogun"]
    **Explanation:** The only common string is "Shogun".
    

**Example 2:**
    
    
    **Input:** list1 = ["Shogun","Tapioca Express","Burger King","KFC"], list2 = ["KFC","Shogun","Burger King"]
    **Output:** ["Shogun"]
    **Explanation:** The common string with the least index sum is "Shogun" with index sum = (0 + 1) = 1.
    

**Example 3:**
    
    
    **Input:** list1 = ["happy","sad","good"], list2 = ["sad","happy","good"]
    **Output:** ["sad","happy"]
    **Explanation:** There are three common strings:
    "happy" with index sum = (0 + 1) = 1.
    "sad" with index sum = (1 + 0) = 1.
    "good" with index sum = (2 + 2) = 4.
    The strings with the least index sum are "sad" and "happy".
    

**Constraints:**

  * `1 <= list1.length, list2.length <= 1000`
  * `1 <= list1[i].length, list2[i].length <= 30`
  * `list1[i]` and `list2[i]` consist of spaces `' '` and English letters.
  * All the strings of `list1` are **unique**.
  * All the strings of `list2` are **unique**.
  * There is at least a common string between `list1` and `list2`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0599_MinimumIndexSumOfTwoLists_Approach1.java`](./Solution0599_MinimumIndexSumOfTwoLists_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Time complexity: `O(N + M)`.
Space complexity: `O(min(N, M))`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-index-sum-of-two-lists/solutions/1148822/)_

```java
import java.util.*;

public class Solution0599_MinimumIndexSumOfTwoLists_Approach1 {
    public String[] findRestaurant(String[] list1, String[] list2) {
        HashMap < Integer, List < String >> map = new HashMap < > ();
        for (int i = 0; i < list1.length; i++) {
            for (int j = 0; j < list2.length; j++) {
                if (list1[i].equals(list2[j])) {
                    if (!map.containsKey(i + j))
                        map.put(i + j, new ArrayList < String > ());
                    map.get(i + j).add(list1[i]);
                }
            }
        }
        int min_index_sum = Integer.MAX_VALUE;
        for (int key: map.keySet())
            min_index_sum = Math.min(min_index_sum, key);
        String[] res = new String[map.get(min_index_sum).size()];
        return map.get(min_index_sum).toArray(res);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0599_MinimumIndexSumOfTwoLists_Approach2.java`](./Solution0599_MinimumIndexSumOfTwoLists_Approach2.java)

```java
import java.util.*;

public class Solution0599_MinimumIndexSumOfTwoLists_Approach2 {
    public String[] findRestaurant(String[] list1, String[] list2) {
        List < String > res = new ArrayList < > ();
        for (int sum = 0; sum < list1.length + list2.length - 1; sum++) {
            for (int i = 0; i <= sum; i++) {
                if (i < list1.length && sum - i < list2.length && list1[i].equals(list2[sum - i]))
                    res.add(list1[i]);
            }
            if (res.size() > 0)
                break;
        }
        return res.toArray(new String[res.size()]);
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0599_MinimumIndexSumOfTwoLists_Approach3.java`](./Solution0599_MinimumIndexSumOfTwoLists_Approach3.java)

```java
import java.util.*;

public class Solution0599_MinimumIndexSumOfTwoLists_Approach3 {
    public String[] findRestaurant(String[] list1, String[] list2) {
        HashMap < String, Integer > map = new HashMap < String, Integer > ();
        for (int i = 0; i < list1.length; i++)
            map.put(list1[i], i);
        List < String > res = new ArrayList < > ();
        int min_sum = Integer.MAX_VALUE, sum;
        for (int j = 0; j < list2.length && j <= min_sum; j++) {
            if (map.containsKey(list2[j])) {
                sum = j + map.get(list2[j]);
                if (sum < min_sum) {
                    res.clear();
                    res.add(list2[j]);
                    min_sum = sum;
                } else if (sum == min_sum)
                    res.add(list2[j]);
            }
        }
        return res.toArray(new String[res.size()]);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0599_MinimumIndexSumOfTwoLists_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0599_minimum_index_sum_of_two_lists/java/Solution0599_MinimumIndexSumOfTwoLists_Approach1Test.java)
- [`Solution0599_MinimumIndexSumOfTwoLists_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0599_minimum_index_sum_of_two_lists/java/Solution0599_MinimumIndexSumOfTwoLists_Approach2Test.java)
- [`Solution0599_MinimumIndexSumOfTwoLists_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0599_minimum_index_sum_of_two_lists/java/Solution0599_MinimumIndexSumOfTwoLists_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2456 — Most Popular Video Creator

### *Heaps & Priority Queues · Array, Hash Table, String, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2456** | 🟡 Medium | Array, Hash Table, String, Sorting, Heap (Priority Queue) | [`Solution2456_MostPopularVideoCreator.java`](./Solution2456_MostPopularVideoCreator.java) | [Open Problem](https://leetcode.com/problems/most-popular-video-creator/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two string arrays `creators` and `ids`, and an integer array `views`, all of length `n`. The `i^th` video on a platform was created by `creators[i]`, has an id of `ids[i]`, and has `views[i]` views.

The **popularity** of a creator is the **sum** of the number of views on **all** of the creator's videos. Find the creator with the **highest** popularity and the id of their **most** viewed video.

  * If multiple creators have the highest popularity, find all of them.
  * If multiple videos have the highest view count for a creator, find the lexicographically **smallest** id.



Note: It is possible for different videos to have the same `id`, meaning that `id`s do not uniquely identify a video. For example, two videos with the same ID are considered as distinct videos with their own viewcount.

Return __ a **2D array** of **strings** `answer` where `answer[i] = [creators_i, id_i]` means that `creators_i` has the **highest** popularity and `id_i` is the **id** of their most **popular** video. The answer can be returned in any order.

**Example 1:**

**Input:** creators = ["alice","bob","alice","chris"], ids = ["one","two","three","four"], views = [5,10,5,4]

**Output:** [["alice","one"],["bob","two"]]

**Explanation:**

The popularity of alice is 5 + 5 = 10.  
The popularity of bob is 10.  
The popularity of chris is 4.  
alice and bob are the most popular creators.  
For bob, the video with the highest view count is "two".  
For alice, the videos with the highest view count are "one" and "three". Since "one" is lexicographically smaller than "three", it is included in the answer.

**Example 2:**

**Input:** creators = ["alice","alice","alice"], ids = ["a","b","c"], views = [1,2,2]

**Output:** [["alice","b"]]

**Explanation:**

The videos with id "b" and "c" have the highest view count.  
Since "b" is lexicographically smaller than "c", it is included in the answer.

**Constraints:**

  * `n == creators.length == ids.length == views.length`
  * `1 <= n <= 10^5`
  * `1 <= creators[i].length, ids[i].length <= 5`
  * `creators[i]` and `ids[i]` consist only of lowercase English letters.
  * `0 <= views[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2456_MostPopularVideoCreator.java`](./Solution2456_MostPopularVideoCreator.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**The question was in the contest just to consume time**

Note : Solution added Below

**Solution 1 :** ***Using 3 Maps***

**Solution 2 :** ***Using 2 Maps***

*credit : @skate1512*

**Solution 3 :** ***Using 1 Map***

*credit : @dvisp*

_Explanation source: [original post](https://leetcode.com/problems/most-popular-video-creator/solutions/2758012/)_

```java
import java.util.*;

public class Solution2456_MostPopularVideoCreator {
    public List<List<String>> mostPopularCreator(String[] creators, String[] ids, int[] views) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2456_MostPopularVideoCreatorTest.java`](../../../../../../test/java/leetcode/heaps/lc_2456_most_popular_video_creator/java/Solution2456_MostPopularVideoCreatorTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

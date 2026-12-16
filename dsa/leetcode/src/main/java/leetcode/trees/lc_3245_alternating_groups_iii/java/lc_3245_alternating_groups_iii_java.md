<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3245 — Alternating Groups III

### *Trees & Tries · Array, Binary Indexed Tree, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3245** | 🔴 Hard | Array, Binary Indexed Tree, Ordered Set | [`Solution3245_AlternatingGroupsIii.java`](./Solution3245_AlternatingGroupsIii.java) | [Open Problem](https://leetcode.com/problems/alternating-groups-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are some red and blue tiles arranged circularly. You are given an array of integers `colors` and a 2D integers array `queries`.

The color of tile `i` is represented by `colors[i]`:

  * `colors[i] == 0` means that tile `i` is **red**.
  * `colors[i] == 1` means that tile `i` is **blue**.



An **alternating** group is a contiguous subset of tiles in the circle with **alternating** colors (each tile in the group except the first and last one has a different color from its **adjacent** tiles in the group).

You have to process queries of two types:

  * `queries[i] = [1, size_i]`, determine the count of **alternating** groups with size `size_i`.
  * `queries[i] = [2, index_i, color_i]`, change `colors[index_i]` to `color_i`.



Return an array `answer` containing the results of the queries of the first type _in order_.

**Note** that since `colors` represents a **circle** , the **first** and the **last** tiles are considered to be next to each other.

**Example 1:**

**Input:** colors = [0,1,1,0,1], queries = [[2,1,0],[1,4]]

**Output:** [2]

**Explanation:**

**![](./images/lc_3245_alternating_groups_iii_img1.png)**

First query:

Change `colors[1]` to 0.

![](./images/lc_3245_alternating_groups_iii_img2.png)

Second query:

Count of the alternating groups with size 4:

![](./images/lc_3245_alternating_groups_iii_img3.png)![](./images/lc_3245_alternating_groups_iii_img4.png)

**Example 2:**

**Input:** colors = [0,0,1,0,1,1], queries = [[1,3],[2,3,0],[1,5]]

**Output:** [2,0]

**Explanation:**

![](./images/lc_3245_alternating_groups_iii_img5.png)

First query:

Count of the alternating groups with size 3:

![](./images/lc_3245_alternating_groups_iii_img6.png)![](./images/lc_3245_alternating_groups_iii_img7.png)

Second query: `colors` will not change.

Third query: There is no alternating group with size 5.

**Constraints:**

  * `4 <= colors.length <= 5 * 10^4`
  * `0 <= colors[i] <= 1`
  * `1 <= queries.length <= 5 * 10^4`
  * `queries[i][0] == 1` or `queries[i][0] == 2`
  * For all `i` that: 
    * `queries[i][0] == 1`: `queries[i].length == 2`, `3 <= queries[i][1] <= colors.length - 1`
    * `queries[i][0] == 2`: `queries[i].length == 3`, `0 <= queries[i][1] <= colors.length - 1`, `0 <= queries[i][2] <= 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3245_AlternatingGroupsIii.java`](./Solution3245_AlternatingGroupsIii.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

The first useful observation is that the array can be split into a set of maximum alternating groups. Each group of size K contains 1 group of K elements, 2 groups of (K-1) elements, ... and K different groups of 1 element.

Now we can easily solve the task for a single count query in linear time or for multiple count queries in `O(N + Q)` time if we index the input data in advance (e.g. by pre-computing all counters).

The problem arises when we need to support update queries. Simple indices like a map with counters get screwed in no time and need to be re-built after every update.

At this moment we can remember about smart ways to handler updates and range queries by using a Binary Index Tree (BIT) or a Segment Tree as the tags and most solutions here suggest.

I though so too and have finally learned how BIT works. I\'d been going to do it for a long time and was glad that the moment had finally approached. But the good stuff ends here for me. I still don\'t get it quite well how to apply these structures to this problem even after checking other solutions.

Thanks to one of previous hard string questions I\'ve noticed that, even though the input array is big, the amount of unique group lengths in it is limited by square root of N. We get this maximum amount of groups if we have groups of size 1, 2, .., K. They represent an arithmetic progression and sum up to `K*(K+1) / 2`. For 50k input elements the max number of unique group sizes we get is 223 (`= sqrt(50_000)`).

As the number looks bearable, let\'s try to simply implement the brute force approach with grouping of current segment sizes. This way we can support update queries which are explained below.

So here goes my dumb and slow straightforward 120-liner. Beats about 10% of other java solutions.

**Approach**

<!-- Describe your approach to solving the problem. -->

Let\'s proceed with the initial idea and build 2 indices:
- a hash map of maximum segemnts: `map<start, length>`
- a map with counters for each unique group length: `map<group_length, counter>`

For update queries we iterate over all unique lengths, calculating the number of gruops as `max(1 + len - size, 0)` except for a case when all elements are in a cycle and there are N groups of any size from 1 to N.

For update queries we optionally break one of the current group that the updated element belongs to into 1, 2 or 3 groups, e.g. like spliiting \'1010101\' into \'101\' + \'1\' + \'101\'. In case the updated element is the first or / and the last element of the group it will need extra merging with neighbour groups (both of them if the upgraded group had length equal 1).
Update steps:
1. For the current group containing the updated element:
    - remove the current group from the maps
    - re-add the head / prefix group if it\'s not empty
    - re-add the tail / suffix group if it\'s not empty
    - extra attention is needed when breaking the only group of size N not to re-add it twice or select a new start in an inappropriate position in case of a perfect cycle
2. Keep the updated element as a new group of size 1.
    - if the next group\'s first element is different from the updated value, remove the next group and append it to the new one (actually the next group always has to be merged in case the updated element was the last in its group as the next group\'s first element was equal to the previous value of the updated element, for that reason they weren\'t in the same group)
    - if the previous group\'s last element is different from the updated value, remove the previous group and merge it with the new one
    - special handling is needed when both previous and next groups are the same
    - finally, add the new group to both index maps

**Complexity**

- Time complexity: $$O(N*log(N) + Q*(log(N) + sqrt(N)))$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

We add the original colors array of `N` elements into the index maps in `N * log(N)` operations (each put call into TreeMap is `log(N)`).
Then for `Q` queries we either count groups in `sqrt(N)` each or updating the index maps in `log(N)` each.

- Space complexity: $$O(N + Q)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

We keep two group index maps of maximum size `N`.
We also need up to `Q` result elements for count queries.

_Explanation source: [original post](https://leetcode.com/problems/alternating-groups-iii/solutions/5604073/)_

```java
import java.util.*;

public class Solution3245_AlternatingGroupsIii {
    public List<Integer> numberOfAlternatingGroups(int[] colors, int[][] queries) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3245_AlternatingGroupsIiiTest.java`](../../../../../../test/java/leetcode/trees/lc_3245_alternating_groups_iii/java/Solution3245_AlternatingGroupsIiiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

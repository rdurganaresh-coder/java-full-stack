<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1615 — Maximal Network Rank

### *Arrays, Hashing & Greedy · Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1615** | 🟡 Medium | Graph Theory | [`Solution1615_MaximalNetworkRank.java`](./Solution1615_MaximalNetworkRank.java) | [Open Problem](https://leetcode.com/problems/maximal-network-rank/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an infrastructure of `n` cities with some number of `roads` connecting these cities. Each `roads[i] = [a_i, b_i]` indicates that there is a bidirectional road between cities `a_i` and `b_i`.

The **network rank** __ of **two different cities** is defined as the total number of **directly** connected roads to **either** city. If a road is directly connected to both cities, it is only counted **once**.

The **maximal network rank** of the infrastructure is the **maximum network rank** of all pairs of different cities.

Given the integer `n` and the array `roads`, return _the**maximal network rank** of the entire infrastructure_.

**Example 1:**

**![](./images/lc_1615_maximal_network_rank_img1.png)**
    
    
    **Input:** n = 4, roads = [[0,1],[0,3],[1,2],[1,3]]
    **Output:** 4
    **Explanation:** The network rank of cities 0 and 1 is 4 as there are 4 roads that are connected to either 0 or 1. The road between 0 and 1 is only counted once.
    

**Example 2:**

**![](./images/lc_1615_maximal_network_rank_img2.png)**
    
    
    **Input:** n = 5, roads = [[0,1],[0,3],[1,2],[1,3],[2,3],[2,4]]
    **Output:** 5
    **Explanation:** There are 5 roads that are connected to cities 1 or 2.
    

**Example 3:**
    
    
    **Input:** n = 8, roads = [[0,1],[1,2],[2,3],[2,4],[5,6],[5,7]]
    **Output:** 5
    **Explanation:** The network rank of 2 and 5 is 5. Notice that all the cities do not have to be connected.
    

**Constraints:**

  * `2 <= n <= 100`
  * `0 <= roads.length <= n * (n - 1) / 2`
  * `roads[i].length == 2`
  * `0 <= a_i, b_i <= n-1`
  * `a_i != b_i`
  * Each pair of cities has **at most one** road connecting them.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1615_MaximalNetworkRank.java`](./Solution1615_MaximalNetworkRank.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Problem Understanding**

In the "Maximal Network Rank" problem, we are given an integer `n`  representing the number of cities and a list of roads connecting these cities. Each road connects two distinct cities and is bidirectional. The task is to compute the maximal network rank of the infrastructure, which is defined as the maximum network rank of all pairs of different cities. The network rank of two different cities is the total number of directly connected roads to either city.

For instance, given `n = 4`  and roads = `[[0,1],[0,3],[1,2],[1,3]]`, the output should be 4. This is because cities 0 and 1 have a combined network rank of 4.

---

**Live Coding in Python**

**Approach 1/2 - O(n^2)**

**Approach 2/2 - O(n+r)**

**Approach Comparison**

**Approach 1/2: Iterative Pairwise Comparison**

- **Strategy**: This approach calculates the degree of each city and then iterates over every possible pair of cities to compute their combined network rank.

- **Key Data Structures**:
  - Degree List: To store the number of roads connected to each city.
  - Road Set: For quick lookup of roads.

- **Major Steps**:
  - Calculate the degree of each city.
  - Iterate over all possible pairs of cities.
  - For each pair, compute the network rank and update the max rank.

- **Complexity**:
  - **Time**: $$O(n^2)$$ due to iterating over all pairs of cities.
  - **Space**: $$O(n + \\text{len(roads)})$$. The degree list occupies $$O(n)$$ and the road set occupies $$O(\\text{len(roads)})$$.

**Approach 2/2: Degree Counting with Direct Connection Check**

- **Strategy**: Instead of exhaustive pairwise comparison, this method identifies cities with the highest and second-highest degrees, and then restricts checks to a smaller subset of cities.

- **Key Data Structures**:
  - Degree List: To store the number of roads connected to each city.
  - Road Set: For quick O(1) lookup of roads.

- **Major Steps**:
  - Calculate the degree of each city.
  - Identify the highest and second-highest degree cities.
  - Check direct connections among these cities to compute the maximal rank.

- **Complexity**:
  - **Time**: $$O(n + \\text{len(roads)})$$ derived from counting degrees and checking direct connections among a few cities.
  - **Space**: $$O(n + \\text{len(roads)})$$. The degree list occupies $$O(n)$$ and the road set occupies $$O(\\text{len(roads)})$$.

---

**Differences**

- **Strategy**: The first approach involves a brute-force method of iterating through all pairs of cities. In contrast, the second approach is more optimized, focusing on cities with the highest and second-highest degrees.

- **Efficiency**: The second approach is generally more efficient as it avoids unnecessary computations by restricting the checks to a subset of city pairs.

- **Complexity**: The time complexity of the first approach is quadratic ($$O(n^2)$$), while the second approach has a linear time complexity ($$O(n + \\text{len(roads)})$$), making the latter more scalable for larger inputs.

By understanding the differences between these two approaches, one can appreciate the importance of optimizing algorithms and the benefits it brings in terms of efficiency and scalability.

**Approach 1/2: Iterative Pairwise Comparison**

To solve the "Maximal Network Rank" problem, we first compute the degree of each city (number of roads connected to it). Then, we iterate over every possible pair of cities to compute their combined network rank.

**Key Data Structures**

- **Degree List**: A list that stores the number of roads connected to each city.
- **Road Set**: A set that stores the roads for quick look-up.

**Enhanced Breakdown**

1. **Initialization**:
   - Initialize a list `degree` of size  `n` with zeros.
   - Initialize an empty set `road_set`.

2. **Processing Each Road**:
   - For each road connecting cities  `a`  and  `b` :
     - Increment the degree of both  `a` and `b`.
     - Add the road to `road_set`.

3. **Iterate Over All City Pairs**:
   - For each pair of distinct cities `i` and `j`:
     - Compute their network rank as the sum of their degrees.
     - If they are directly connected, subtract 1 from the rank.
     - Update the `max_rank` with the current rank if it\'s higher.

4. **Wrap-up**:
   - Return the computed `max_rank`.

**Example**

Based on the breakdown, here\'s how the algorithm processes the given example:

1. **Input**:
   - Number of cities  `n = 4`
   - Roads: `[ [0,1], [0,3], [1,2], [1,3] ]`

2. **Degree Calculation**:
   After processing all the roads, the degree of connection for each city is as follows:
   - City 0 is connected to 2 other cities.
   - City 1 is connected to 3 other cities.
   - City 2 is connected to 1 other city.
   - City 3 is connected to 2 other cities.

   Hence, the degree list is: `[2, 3, 1, 2]`.

3. **Network Rank Calculation for Each Pair**:
   For each unique pair of cities, we calculate their network rank:
   - Pair (0, 1): Network Rank = 4
   - Pair (0, 2): Network Rank = 3
   - Pair (0, 3): Network Rank = 3
   - Pair (1, 2): Network Rank = 3
   - Pair (1, 3): Network Rank = 4
   - Pair (2, 3): Network Rank = 3

4. **Result**:
   The maximal network rank among all pairs of cities is 4.

**Summary**

Given the input  `n = 4`  and roads `[ [0,1], [0,3], [1,2], [1,3] ]`:

After processing all roads, the degree list is `[2, 3, 1, 2]`. Iterating over city pairs, the pairs (0, 1) and (1, 3) both give a network rank of 4, which is the maximum. Thus, the output is 4.

---

**Complexity 1/2**

**Time Complexity:**
- The solution has a time complexity of $$ O(n^2) $$. This is because we iterate over all pairs of cities, resulting in $$ O(n^2) $$ complexity.

**Space Complexity:**
- The space complexity is $$ O(n + \\text{len(roads)}) $$. The `degree` list takes $$ O(n) $$ space, and the `road_set` takes $$ O(\\text{len(roads)}) $$ space.

---

**Performance 1/2**

Given the constraints, this solution is optimal and will efficiently handle scenarios where  `n` is up to 100.

| Language   | Runtime (ms) | Runtime Beat (%) | Memory (MB) | Memory Beat (%) |
|------------|--------------|------------------|-------------|-----------------|
| Rust       | 39           | 25%              | 3.3         | 25%             |
| Java       | 40           | 16.8%            | 44.8        | 8.4%            |
| Go         | 80           | 6.6%             | 7.5         | 45.45%          |
| JavaScript | 83           | 91.80%           | 50.5        | 44.26%          |
| C++        | 94           | 56.78%           | 39.0        | 37.23%          |
| C#         | 144          | 82.86%           | 85.4        | 5.71%           |
| Python3    | 297          | 93.4%            | 18.6        | 15.22%          |

---

**Code 1/2**

**Approach 2/2: Degree Counting with Direct Connection Check**

To solve the "Maximal Network Rank" problem in a more optimized manner, we focus on reducing the redundant work by using the degree counting method. Instead of iterating through all pairs of cities, which is inefficient, we first identify cities with the highest and second-highest degrees. By doing so, we can restrict our checks to a smaller subset of cities, thus saving time.

**Key Data Structures**

- **Degree List**: A list that stores the number of roads connected to each city.
- **Road Set**: A set to store the roads for quick O(1) lookup.

**Enhanced Breakdown**

1. **Degree Calculation**:
   - Initialize a list called `degrees` of size `n` with zeros.
   - For every road in the given list of roads, increment the degree of both connected cities.

2. **Identifying Key Nodes**:
   - Sort the unique degrees in descending order.
   - Identify the highest and second-highest degrees.
   - Count the number of cities with the highest and second-highest degrees.

3. **Maximal Rank Calculation**:
   - If there are multiple cities with the highest degree, check the direct connections among them. The rank is based on these connections.
   - If there\'s only one city with the highest degree, check its direct connections with cities having the second-highest degree. The rank is based on these connections.

4. **Wrap-up**:
   - Return the computed maximal network rank.

---

**Complexity 2/2**

**Time Complexity**:
- The solution has a time complexity of $$O(n + \\text{len(roads)})$$. This is derived from counting degrees and checking direct connections among a few cities, rather than iterating over all pairs.

**Space Complexity**:
- The space complexity is $$O(n+\\text{len(roads)})$$. The degree list occupies $$O(n)$$ space and the road set occupies $$O(\\text{len(roads)})$$ space.

---

**Performance 2/2**

| Language   | Runtime (ms) | Runtime Beat (%) | Memory (MB) | Memory Beat (%) |
|------------|--------------|------------------|-------------|-----------------|
| Java       | 4            | 88.27%           | 44.1        | 55.78%          |
| Rust       | 7            | 100%             | 2.4         | 100%            |
| Go         | 27           | 100%             | 7.3         | 75.76%          |
| C++        | 49           | 99.25%           | 27.9        | 97.68%          |
| JavaScript | 73           | 100%             | 47.4        | 98.36%          |
| C#         | 144          | 82.86%           | 85.4        | 5.71%           |
| Python3    | 268          | 100%             | 17.7        | 99.13%          |

**Code 2/2**

This problem beautifully showcases the importance of understanding the underlying structures of a network and the power of pairwise comparison. Keep coding and keep learning! \uD83D\uDCA1\uD83C\uDF20\uD83D\uDC69\u200D\uD83D\uDCBB\uD83D\uDC68\u200D\uD83D\uDCBB

_Explanation source: [original post](https://leetcode.com/problems/maximal-network-rank/solutions/3924639/)_

```java
import java.util.*;

public class Solution1615_MaximalNetworkRank {
    public int maximalNetworkRank(int n, int[][] roads) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1615_MaximalNetworkRankTest.java`](../../../../../../test/java/leetcode/arrays/lc_1615_maximal_network_rank/java/Solution1615_MaximalNetworkRankTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

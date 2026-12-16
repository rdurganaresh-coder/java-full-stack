<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3145 — Find Products of Elements of Big Array

### *Binary Search · Array, Binary Search, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3145** | 🔴 Hard | Array, Binary Search, Bit Manipulation | [`Solution3145_FindProductsOfElementsOfBigArray.java`](./Solution3145_FindProductsOfElementsOfBigArray.java) | [Open Problem](https://leetcode.com/problems/find-products-of-elements-of-big-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **powerful array** of a non-negative integer `x` is defined as the shortest sorted array of powers of two that sum up to `x`. The table below illustrates examples of how the **powerful array** is determined. It can be proven that the powerful array of `x` is unique.

num | Binary Representation | powerful array  
---|---|---  
1 | 0000 _1_ | [1]  
8 | 0 _1_ 000 | [8]  
10 | 0 _1_ 0 _1_ 0 | [2, 8]  
13 | 0 _11_ 0 _1_ | [1, 4, 8]  
23 | _1_ 0 _111_ | [1, 2, 4, 16]  
  
The array `big_nums` is created by concatenating the **powerful arrays** for every positive integer `i` in ascending order: 1, 2, 3, and so on. Thus, `big_nums` begins as `[_1_ , _2_ , _1, 2_ , _4_ , _1, 4_ , _2, 4_ , _1, 2, 4_ , _8_ , ...]`.

You are given a 2D integer matrix `queries`, where for `queries[i] = [from_i, to_i, mod_i]` you should calculate `(big_nums[from_i] * big_nums[from_i + 1] * ... * big_nums[to_i]) % mod_i`.

Return an integer array `answer` such that `answer[i]` is the answer to the `i^th` query.

**Example 1:**

**Input:** queries = [[1,3,7]]

**Output:** [4]

**Explanation:**

There is one query.

`big_nums[1..3] = [2,1,2]`. The product of them is 4. The result is `4 % 7 = 4.`

**Example 2:**

**Input:** queries = [[2,5,3],[7,7,4]]

**Output:** [2,2]

**Explanation:**

There are two queries.

First query: `big_nums[2..5] = [1,2,4,1]`. The product of them is 8. The result is `8 % 3 = 2`.

Second query: `big_nums[7] = 2`. The result is `2 % 4 = 2`.

**Constraints:**

  * `1 <= queries.length <= 500`
  * `queries[i].length == 3`
  * `0 <= queries[i][0] <= queries[i][1] <= 10^15`
  * `1 <= queries[i][2] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3145_FindProductsOfElementsOfBigArray.java`](./Solution3145_FindProductsOfElementsOfBigArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
For integers in ascending order, each power of 2 is present in a pattern. Let us consider the numbers up to 8 for reference and list their binary representations, up to 4 digits:

0 --> 0000
1 --> 0001
2 --> 0010
3 --> 0011
4 --> 0100
5 --> 0101
6 --> 0110
7 --> 0111
8 --> 1000

Now look at the pattern for each power of 2(column). Then each power of 2 has this pattern:
1 --> $$01$$0101010
2 --> $$0011$$00110
4 --> $$00001111$$0

1. We can use this to know the counts of each power of 2 in the *big_num* array before the representation starts for any given number x.

2. Using 1, we can find the counts for each power of 2 in the desired index range.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Process each query individually.
2. For each query [s, t, mod], binary search to find the numbers whose representation will contain the (s+1)th index and (t+1)th index, say m and n.
3. Calculate the counts of each power of 2 less than m and less than n, to get the counts of each powers of 2 in the desired range.
4. For a given ith power of 2 with count c, its contribution in the desired product will be $$2^{i*c}$$. Transfer over as much of the expoenent as you can to the next highest power of 2, by representing this exponent as:
$$i*c =  (i+1) * \\lfloor((c*i)/(i+1))\\rfloor + ((c*i) mod (i+1)))$$

    Now, the floor part of the previous formula is added to the count of the next power, while the remainder(which will be a lower power of 2 than i+1), is used in the product.
5. For the highest power of 2, reduce the count until it is zero, by doubling the base of the exponent iteratively.

**Complexity**

- Time complexity:

    1. Binary search in the given range [1, n] will take $$O(log(n))$$ iterations.
    2. For each number n, counting the sum of freq of powers of 2 will take $$O(log(n))$$ time.
    3. Reducing the counts of each power of 2 to 0 will take a further $$O(log(n))$$ time.

    Hence for Q queries, the total time taken will be $$O(Q*(log^{2}(n))$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
    $$O(Q + log(n))$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-products-of-elements-of-big-array/solutions/5144506/)_

```java
import java.util.*;

public class Solution3145_FindProductsOfElementsOfBigArray {
    public int[] findProductsOfElements(long[][] queries) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3145_FindProductsOfElementsOfBigArrayTest.java`](../../../../../../test/java/leetcode/binary_search/lc_3145_find_products_of_elements_of_big_array/java/Solution3145_FindProductsOfElementsOfBigArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

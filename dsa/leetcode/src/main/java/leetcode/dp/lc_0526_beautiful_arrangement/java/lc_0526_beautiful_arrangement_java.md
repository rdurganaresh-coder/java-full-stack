<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #526 — Beautiful Arrangement

### *Dynamic Programming · Array, Dynamic Programming, Backtracking, Bit Manipulation, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#526** | 🟡 Medium | Array, Dynamic Programming, Backtracking, Bit Manipulation, Bitmask | [`Solution0526_BeautifulArrangement_Approach1.java`](./Solution0526_BeautifulArrangement_Approach1.java) · [`Solution0526_BeautifulArrangement_Approach2.java`](./Solution0526_BeautifulArrangement_Approach2.java) · [`Solution0526_BeautifulArrangement_Approach3.java`](./Solution0526_BeautifulArrangement_Approach3.java) | [Open Problem](https://leetcode.com/problems/beautiful-arrangement/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Suppose you have `n` integers labeled `1` through `n`. A permutation of those `n` integers `perm` (**1-indexed**) is considered a **beautiful arrangement** if for every `i` (`1 <= i <= n`), **either** of the following is true:

  * `perm[i]` is divisible by `i`.
  * `i` is divisible by `perm[i]`.



Given an integer `n`, return _the**number** of the **beautiful arrangements** that you can construct_.

**Example 1:**
    
    
    **Input:** n = 2
    **Output:** 2
    **Explanation:** 
    The first beautiful arrangement is [1,2]:
        - perm[1] = 1 is divisible by i = 1
        - perm[2] = 2 is divisible by i = 2
    The second beautiful arrangement is [2,1]:
        - perm[1] = 2 is divisible by i = 1
        - i = 2 is divisible by perm[2] = 1
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** 1
    

**Constraints:**

  * `1 <= n <= 15`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0526_BeautifulArrangement_Approach1.java`](./Solution0526_BeautifulArrangement_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**BFS**

Starting from the base permutation, go to all possible valid permutations with 1 swap. Number of permutations we\'ll finally end up exploring gives us the result.

Time complexity: O(k n<sup>2</sup>) where k = number of valid permutations
Space complexity: O(k n)

**Permutations**

Same approach as mentioned in the [solution article](https://leetcode.com/problems/beautiful-arrangement/solution/) but I am generating them backwards.

Time complexity: O(k)
Space complexity: O(n)

**Backtracking**

Same approach as mentioned in the [solution article](https://leetcode.com/problems/beautiful-arrangement/solution/) except I am trying to place numbers from last index to first index.

Time complexity: \u03A9(k), O(n!) [No explanation in the solution article why k is an upper bound]
Space complexity: O(n)

**DP**

This is basically an improvement over previous approach. We can cache (or memoize) the number of ways to place certain collection of numbers starting from a certain index. Since numbers are only 15 at max, we can use an integer as a bitset to represent a collection of numbers. Also, we don\'t need starting index as part of the dp state because we\'re always placing numbers from index n-1 (towards index 0) so each collection automatically belongs to a unique starting index based on its size.

Time complexity: O(2<sup>n</sup>)
Space complexity: O(2<sup>n</sup>)

**Lookup table**

We can compute results using any reasonable approach and put them in a lookup table to return as needed. This approach might not help a person in an interview but solving problems offline using possibly lots of time, space and other resources and then serving computed results through a server is pretty common in real world.

Time complexity: O(1)
Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/beautiful-arrangement/solutions/1000589/)_

```java
import java.util.*;

public class Solution0526_BeautifulArrangement_Approach1 {

    int count = 0;

    public int countArrangement(int N) {
        int[] nums = new int[N];
        for (int i = 1; i <= N; i++) nums[i - 1] = i;
        permute(nums, 0);
        return count;
    }

    public void permute(int[] nums, int l) {
        if (l == nums.length - 1) {
            int i;
            for (i = 1; i <= nums.length; i++) {
                if (nums[i - 1] % i != 0 && i % nums[i - 1] != 0) break;
            }
            if (i == nums.length + 1) {
                count++;
            }
        }
        for (int i = l; i < nums.length; i++) {
            swap(nums, i, l);
            permute(nums, l + 1);
            swap(nums, i, l);
        }
    }

    public void swap(int[] nums, int x, int y) {
        int temp = nums[x];
        nums[x] = nums[y];
        nums[y] = temp;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0526_BeautifulArrangement_Approach2.java`](./Solution0526_BeautifulArrangement_Approach2.java)

```java
import java.util.*;

public class Solution0526_BeautifulArrangement_Approach2 {

    int count = 0;

    public int countArrangement(int N) {
        int[] nums = new int[N];
        for (int i = 1; i <= N; i++) nums[i - 1] = i;
        permute(nums, 0);
        return count;
    }

    public void permute(int[] nums, int l) {
        if (l == nums.length) {
            count++;
        }
        for (int i = l; i < nums.length; i++) {
            swap(nums, i, l);
            if (nums[l] % (l + 1) == 0 || (l + 1) % nums[l] == 0) permute(
                nums,
                l + 1
            );
            swap(nums, i, l);
        }
    }

    public void swap(int[] nums, int x, int y) {
        int temp = nums[x];
        nums[x] = nums[y];
        nums[y] = temp;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0526_BeautifulArrangement_Approach3.java`](./Solution0526_BeautifulArrangement_Approach3.java)

```java
import java.util.*;

public class Solution0526_BeautifulArrangement_Approach3 {

    int count = 0;

    public int countArrangement(int N) {
        boolean[] visited = new boolean[N + 1];
        calculate(N, 1, visited);
        return count;
    }

    public void calculate(int N, int pos, boolean[] visited) {
        if (pos > N) {
            count++;
            return;
        }

        for (int i = 1; i <= N; i++) {
            if (!visited[i] && (pos % i == 0 || i % pos == 0)) {
                visited[i] = true;
                calculate(N, pos + 1, visited);
                visited[i] = false;
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0526_BeautifulArrangement_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0526_beautiful_arrangement/java/Solution0526_BeautifulArrangement_Approach1Test.java)
- [`Solution0526_BeautifulArrangement_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0526_beautiful_arrangement/java/Solution0526_BeautifulArrangement_Approach2Test.java)
- [`Solution0526_BeautifulArrangement_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0526_beautiful_arrangement/java/Solution0526_BeautifulArrangement_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

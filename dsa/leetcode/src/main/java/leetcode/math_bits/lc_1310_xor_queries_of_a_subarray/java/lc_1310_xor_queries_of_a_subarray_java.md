<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1310 — XOR Queries of a Subarray

### *Bit Manipulation & Math · Array, Bit Manipulation, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1310** | 🟡 Medium | Array, Bit Manipulation, Prefix Sum | [`Solution1310_XorQueriesOfASubarray_Approach1.java`](./Solution1310_XorQueriesOfASubarray_Approach1.java) · [`Solution1310_XorQueriesOfASubarray_Approach2.java`](./Solution1310_XorQueriesOfASubarray_Approach2.java) · [`Solution1310_XorQueriesOfASubarray_Approach3.java`](./Solution1310_XorQueriesOfASubarray_Approach3.java) | [Open Problem](https://leetcode.com/problems/xor-queries-of-a-subarray/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `arr` of positive integers. You are also given the array `queries` where `queries[i] = [left_i, right_i]`.

For each query `i` compute the **XOR** of elements from `left_i` to `right_i` (that is, `arr[left_i] XOR arr[left_i + 1] XOR ... XOR arr[right_i]` ).

Return an array `answer` where `answer[i]` is the answer to the `i^th` query.

**Example 1:**
    
    
    **Input:** arr = [1,3,4,8], queries = [[0,1],[1,2],[0,3],[3,3]]
    **Output:** [2,7,14,8] 
    **Explanation:** 
    The binary representation of the elements in the array are:
    1 = 0001 
    3 = 0011 
    4 = 0100 
    8 = 1000 
    The XOR values for queries are:
    [0,1] = 1 xor 3 = 2 
    [1,2] = 3 xor 4 = 7 
    [0,3] = 1 xor 3 xor 4 xor 8 = 14 
    [3,3] = 8
    

**Example 2:**
    
    
    **Input:** arr = [4,8,2,10], queries = [[2,3],[1,3],[0,0],[0,3]]
    **Output:** [8,0,4,4]
    

**Constraints:**

  * `1 <= arr.length, queries.length <= 3 * 10^4`
  * `1 <= arr[i] <= 10^9`
  * `queries[i].length == 2`
  * `0 <= left_i <= right_i < arr.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1310_XorQueriesOfASubarray_Approach1.java`](./Solution1310_XorQueriesOfASubarray_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

**To watch the video please click on "Watch On Youtube" option  available the left bottom corner of the thumbnail.**

<!-- **If you want a video for this question please write in the comments** -->

Follow me on Instagram : https://www.instagram.com/divyansh.nishad/

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To solve the problem efficiently, we need to calculate the XOR of subarrays for multiple queries. Calculating the XOR for each subarray directly for every query can be slow and inefficient, especially with the given constraints. Instead, we use a preprocessing step to make the query responses faster.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Preprocessing with Prefix XOR Array**:
   - We first compute a prefix XOR array `pre`, where `pre[i]` is the XOR of all elements from the start of the array up to index `i`. This allows us to quickly compute the XOR for any subarray.

2. **Compute XOR for Queries**:
   - Given the prefix XOR array, for any query that asks for the XOR of the subarray from index `lefti` to `righti`, we can efficiently compute the result using:
     - `pre[righti]` if `lefti` is 0.
     - `pre[righti] ^ pre[lefti - 1]` otherwise. This is because `pre[righti]` gives the XOR from the start of the array up to `righti`, and subtracting `pre[lefti - 1]` removes the contribution of the elements before `lefti`.

**Step-by-Step Explanation**

Let\'s use the following arrays and queries:

- **Array (`arr`)**: `[1, 3, 4, 8]`
- **Queries**: `[[0, 1], [1, 2], [0, 3], [3, 3]]`

**1. Compute Prefix XOR Array**

First, we compute the prefix XOR array (`pre`). This array helps us quickly compute the XOR of any subarray.

**Initial Array**: `[1, 3, 4, 8]`

| Index `i` | `arr[i]` | `pre[i]`        | Explanation                            |
|-----------|----------|-----------------|----------------------------------------|
| 0         | 1        | 1               | `pre[0] = arr[0] = 1`                  |
| 1         | 3        | `1 ^ 3 = 2`     | `pre[1] = pre[0] ^ arr[1] = 1 ^ 3`    |
| 2         | 4        | `2 ^ 4 = 6`     | `pre[2] = pre[1] ^ arr[2] = 2 ^ 4`    |
| 3         | 8        | `6 ^ 8 = 14`    | `pre[3] = pre[2] ^ arr[3] = 6 ^ 8`    |

So the prefix XOR array is: `[1, 2, 6, 14]`.

**2. Answer Queries Using Prefix XOR Array**

Now, using the prefix XOR array, we can quickly answer each query.

**Queries**: `[[0, 1], [1, 2], [0, 3], [3, 3]]`

For each query `[left, right]`, we calculate:

- If `left == 0`: The result is `pre[right]`.
- Otherwise: The result is `pre[right] ^ pre[left - 1]`.

| Query     | `left` | `right` | Calculation                         | Result |
|-----------|--------|---------|-------------------------------------|--------|
| `[0, 1]`  | 0      | 1       | `pre[1] = 2`                         | 2      |
| `[1, 2]`  | 1      | 2       | `pre[2] ^ pre[0] = 6 ^ 1 = 7`       | 7      |
| `[0, 3]`  | 0      | 3       | `pre[3] = 14`                        | 14     |
| `[3, 3]`  | 3      | 3       | `pre[3] ^ pre[2] = 14 ^ 6 = 8`      | 8      |

**Explanation**

1. **Prefix XOR Array**: This array helps to quickly compute the XOR of any subarray. The value at each index `i` in `pre` represents the XOR of all elements from the start of the array to index `i`.

2. **Query Resolution**: For each query `[left, right]`:
   - If `left` is 0, the result is simply `pre[right]` because it represents the XOR from the start to `right`.
   - If `left` is not 0, we need to exclude the part of the array before `left`. This is done by XORing `pre[right]` with `pre[left - 1]`, which removes the XOR of elements before `left`.

**Complexity**

- **Time Complexity**:
  - **Preprocessing**: Building the prefix XOR array takes (O(n)), where (n) is the length of the input array.
  - **Query Processing**: Each query is processed in constant time (O(1)) using the precomputed prefix XOR array.
  - Overall, the time complexity is (O(n + q)), where (q) is the number of queries. This is efficient given the constraints.

- **Space Complexity**:
  - **Prefix XOR Array**: Requires (O(n)) space.
  - **Result Array**: Requires (O(q)) space.
  - Overall, the space complexity is (O(n + q)), which is manageable within the given constraints.

_Explanation source: [original post](https://leetcode.com/problems/xor-queries-of-a-subarray/solutions/5778700/)_

```java
import java.util.*;

public class Solution1310_XorQueriesOfASubarray_Approach1 {

    public int[] xorQueries(int[] arr, int[][] queries) {
        int[] result = new int[queries.length];
        // Process each query
        for (int i = 0; i < queries.length; i++) {
            int xorSum = 0;
            // Calculate XOR for the range [q[0], q[1]]
            for (int j = queries[i][0]; j <= queries[i][1]; j++) {
                xorSum ^= arr[j];
            }
            result[i] = xorSum;
        }
        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1310_XorQueriesOfASubarray_Approach2.java`](./Solution1310_XorQueriesOfASubarray_Approach2.java)

```java
import java.util.*;

public class Solution1310_XorQueriesOfASubarray_Approach2 {

    public int[] xorQueries(int[] arr, int[][] queries) {
        int n = arr.length;
        int[] prefixXOR = new int[n + 1];

        // Build prefix XOR array
        for (int i = 0; i < n; i++) {
            prefixXOR[i + 1] = prefixXOR[i] ^ arr[i];
        }

        int[] result = new int[queries.length];
        // Process each query using prefix XOR
        for (int i = 0; i < queries.length; i++) {
            result[i] = prefixXOR[queries[i][1] + 1] ^ prefixXOR[queries[i][0]];
        }
        return result;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1310_XorQueriesOfASubarray_Approach3.java`](./Solution1310_XorQueriesOfASubarray_Approach3.java)

```java
import java.util.*;

public class Solution1310_XorQueriesOfASubarray_Approach3 {

    public int[] xorQueries(int[] arr, int[][] queries) {
        List<Integer> result = new ArrayList<>();

        // Step 1: Convert arr into an in-place prefix XOR array
        for (int i = 1; i < arr.length; ++i) {
            arr[i] ^= arr[i - 1];
        }

        // Step 2: Resolve each query using the prefix XOR array
        for (int[] q : queries) {
            if (q[0] > 0) {
                result.add(arr[q[0] - 1] ^ arr[q[1]]);
            } else {
                result.add(arr[q[1]]);
            }
        }

        return result.stream().mapToInt(i -> i).toArray();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1310_XorQueriesOfASubarray_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1310_xor_queries_of_a_subarray/java/Solution1310_XorQueriesOfASubarray_Approach1Test.java)
- [`Solution1310_XorQueriesOfASubarray_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1310_xor_queries_of_a_subarray/java/Solution1310_XorQueriesOfASubarray_Approach2Test.java)
- [`Solution1310_XorQueriesOfASubarray_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1310_xor_queries_of_a_subarray/java/Solution1310_XorQueriesOfASubarray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

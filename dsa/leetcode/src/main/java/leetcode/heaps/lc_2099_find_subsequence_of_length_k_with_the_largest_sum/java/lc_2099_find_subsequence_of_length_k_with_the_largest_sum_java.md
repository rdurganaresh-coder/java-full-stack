<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2099 — Find Subsequence of Length K With the Largest Sum

### *Heaps & Priority Queues · Array, Hash Table, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2099** | 🟢 Easy | Array, Hash Table, Sorting, Heap (Priority Queue) | [`Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach1.java`](./Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach1.java) · [`Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach2.java`](./Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach2.java) · [`Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach3.java`](./Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-subsequence-of-length-k-with-the-largest-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`. You want to find a **subsequence** of `nums` of length `k` that has the **largest** sum.

Return ___**any** such subsequence as an integer array of length _`k`.

A **subsequence** is an array that can be derived from another array by deleting some or no elements without changing the order of the remaining elements.

**Example 1:**
    
    
    **Input:** nums = [2,1,3,3], k = 2
    **Output:** [3,3]
    **Explanation:**
    The subsequence has the largest sum of 3 + 3 = 6.

**Example 2:**
    
    
    **Input:** nums = [-1,-2,3,4], k = 3
    **Output:** [-1,3,4]
    **Explanation:** 
    The subsequence has the largest sum of -1 + 3 + 4 = 6.
    

**Example 3:**
    
    
    **Input:** nums = [3,4,3,3], k = 2
    **Output:** [3,4]
    **Explanation:**
    The subsequence has the largest sum of 3 + 4 = 7. 
    Another possible subsequence is [4, 3].
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `-10^5 <= nums[i] <= 10^5`
  * `1 <= k <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach1.java`](./Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach1.java)

```java
import java.util.*;

public class Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach1 {

    public int[] maxSubsequence(int[] nums, int k) {
        int n = nums.length;
        int[][] vals = new int[n][2]; // two-dimensional array stores index and value
        for (int i = 0; i < n; ++i) {
            vals[i][0] = i; // store index
            vals[i][1] = nums[i]; // store value
        }
        // sort by numerical value in descending order
        Arrays.sort(vals, (x1, x2) -> Integer.compare(x2[1], x1[1]));
        // select the first k elements and sort them in ascending order by index
        Arrays.sort(vals, 0, k, (x1, x2) -> Integer.compare(x1[0], x2[0]));
        int[] res = new int[k]; // target subsequence
        for (int i = 0; i < k; ++i) {
            res[i] = vals[i][1];
        }
        return res;
    }
}
```

### 💡 Approach 2: [Java/Python 3] From O(n * logn) to average O(n) w/ brief explanation and analysis. — [`Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach2.java`](./Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach2.java)

#### 📝 Explanation

**Method 1: Sort**

*Sort the whole array*
1. Combine each index with its corresponding value to create a 2-d array;
2. Sort the 2-d array reversely by value, then copy the largest k ones;
3. Sort the largest k ones by index, then return the corresponding values by index order.

**Analysis:**

Time: `O(n * logn)`, space: `O(n)`.

----

**Method 2: PriorityQueue/heap**

**Two Passes**

1. Travse input and use PriorityQueue / heap to store `k` largest items, poll out if its size bigger than `k`;
2. Use Map/dict to store the `k` items in 1.;
3. Traverse input again, if encounter any item in the afore-mentioned Map/ dict, save it into the output array, then remove the item from the Map/dict.

----

*Simplified the above to **One pass*** - credit to **@climberig**

Store indexes of the input array by PriorityQueue/heap, and get rid of Map/dict.

Time: `O(n * logk)`, space: `O(k)`

----

**Method 3: Quick Select**

Time: average `O(n)`, worst `O(n ^ 2)`, space: `O(n)`.

----

***Please feel free to let me know if you can make the codes better.***

_Explanation source: [original post](https://leetcode.com/problems/find-subsequence-of-length-k-with-the-largest-sum/solutions/1623436/)_

```java
import java.util.*;

public class Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach2 {
    public int[] maxSubsequence(int[] nums, int k) {
            int n = nums.length;
            int[][] indexAndVal = new int[n][2];
            for (int i = 0; i < n; ++i) {
                indexAndVal[i] = new int[]{i, nums[i]};
            }
            // Reversely sort by value.
            Arrays.sort(indexAndVal, Comparator.comparingInt(a -> -a[1]));
            int[][] maxK = Arrays.copyOf(indexAndVal, k);
            // Sort by index.
            Arrays.sort(maxK, Comparator.comparingInt(a -> a[0]));
            int[] seq = new int[k];
            for (int i = 0; i < k; ++i) {
                seq[i] = maxK[i][1];
            }
            return seq;
        }
}
```

### 💡 Approach 3: CPP / JAVA / PYTHON / GO ||🫅Priority Queue ||👍100% beats ||😊Easy to understand — [`Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach3.java`](./Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach3.java)

#### 📝 Explanation

**💡 Intuition**

To find the subsequence with the maximum sum of length `k`, our first thought might be to sort the array and take the `k` largest values. However, since a subsequence must maintain the original order, we need a way to select the `k` largest elements **by value**, but still return them **in original order**.

---

**🚀 Approach**

1. Use a **min-heap (priority queue)** to keep track of the top `k` largest elements along with their original indices.
2. For each element in `nums`, push `(value, index)` to the heap. If the heap size exceeds `k`, remove the smallest one.
3. This ensures that at the end, the heap contains the top `k` values along with their original positions.
4. Extract the indices from the heap, sort them to maintain the original order.
5. Finally, return the values from the original array using these sorted indices.

---
**⏱️ Complexity**

- **Time complexity:** $$O(n \log k + k \log k)$$
  - Heap operations take $$\log k$$ time for each of the $$n$$ elements.
  - Sorting the final `k` indices takes $$k \log k$$ time.
- **Space complexity:** $$O(k)$$

---
**✅ Code**

**🔹 C++**

**🔸 Java**

**🐍 Python**

**🟦 Go**

_Explanation source: [original post](https://leetcode.com/problems/find-subsequence-of-length-k-with-the-largest-sum/solutions/6893731/)_

```java
import java.util.*;

public class Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach3 {
    public int[] maxSubsequence(int[] nums, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        for (int i = 0; i < nums.length; i++) {
            pq.offer(new int[]{nums[i], i});
            if (pq.size() > k) pq.poll();
        }
        int[][] indices = pq.toArray(new int[0][0]);
        Arrays.sort(indices, Comparator.comparingInt(a -> a[1]));
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = nums[indices[i][1]];
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_2099_find_subsequence_of_length_k_with_the_largest_sum/java/Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach1Test.java)
- [`Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_2099_find_subsequence_of_length_k_with_the_largest_sum/java/Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach2Test.java)
- [`Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_2099_find_subsequence_of_length_k_with_the_largest_sum/java/Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

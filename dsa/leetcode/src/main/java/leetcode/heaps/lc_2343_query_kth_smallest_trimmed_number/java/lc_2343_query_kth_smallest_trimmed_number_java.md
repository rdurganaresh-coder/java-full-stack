<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2343 — Query Kth Smallest Trimmed Number

### *Heaps & Priority Queues · Array, String, Divide and Conquer, Sorting, Heap (Priority Queue), Radix Sort, Quickselect*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2343** | 🟡 Medium | Array, String, Divide and Conquer, Sorting, Heap (Priority Queue), Radix Sort, Quickselect | [`Solution2343_QueryKthSmallestTrimmedNumber.java`](./Solution2343_QueryKthSmallestTrimmedNumber.java) | [Open Problem](https://leetcode.com/problems/query-kth-smallest-trimmed-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array of strings `nums`, where each string is of **equal length** and consists of only digits.

You are also given a **0-indexed** 2D integer array `queries` where `queries[i] = [k_i, trim_i]`. For each `queries[i]`, you need to:

  * **Trim** each number in `nums` to its **rightmost** `trim_i` digits.
  * Determine the **index** of the `k_i^th` smallest trimmed number in `nums`. If two trimmed numbers are equal, the number with the **lower** index is considered to be smaller.
  * Reset each number in `nums` to its original length.



Return _an array_`answer` _of the same length as_`queries`,_where_`answer[i]`_is the answer to the_`i^th` _query._

**Note** :

  * To trim to the rightmost `x` digits means to keep removing the leftmost digit, until only `x` digits remain.
  * Strings in `nums` may contain leading zeros.



**Example 1:**
    
    
    **Input:** nums = ["102","473","251","814"], queries = [[1,1],[2,3],[4,2],[1,2]]
    **Output:** [2,2,1,0]
    **Explanation:**
    1. After trimming to the last digit, nums = ["2","3","1","4"]. The smallest number is 1 at index 2.
    2. Trimmed to the last 3 digits, nums is unchanged. The 2^nd smallest number is 251 at index 2.
    3. Trimmed to the last 2 digits, nums = ["02","73","51","14"]. The 4^th smallest number is 73.
    4. Trimmed to the last 2 digits, the smallest number is 2 at index 0.
       Note that the trimmed number "02" is evaluated as 2.
    

**Example 2:**
    
    
    **Input:** nums = ["24","37","96","04"], queries = [[2,1],[2,2]]
    **Output:** [3,0]
    **Explanation:**
    1. Trimmed to the last digit, nums = ["4","7","6","4"]. The 2^nd smallest number is 4 at index 3.
       There are two occurrences of 4, but the one at index 0 is considered smaller than the one at index 3.
    2. Trimmed to the last 2 digits, nums is unchanged. The 2^nd smallest number is 24.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i].length <= 100`
  * `nums[i]` consists of only digits.
  * All `nums[i].length` are **equal**.
  * `1 <= queries.length <= 100`
  * `queries[i].length == 2`
  * `1 <= k_i <= nums.length`
  * `1 <= trim_i <= nums[i].length`



**Follow up:** Could you use the **Radix Sort Algorithm** to solve this problem? What will be the complexity of that solution?

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2343_QueryKthSmallestTrimmedNumber.java`](./Solution2343_QueryKthSmallestTrimmedNumber.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Code:**

    public int[] smallestTrimmedNumbers(String[] nums, int[][] queries) {
        HashMap<Integer, Node[]> map = new HashMap<>();
        int[] res = new int[queries.length];
        int idx = 0, len = nums[0].length();
\t\t
        for(int[] query : queries){
            if(!map.containsKey(query[1])){
                Node[] arr = new Node[nums.length];
                for(int i=0; i<nums.length; i++){
                    String x = nums[i].substring(len-query[1], len);
                    arr[i] = new Node(i, x);
                }
\t\t\t\tArrays.sort(arr, (a, b)-> a.val.compareTo(b.val));
                map.put(query[1], arr);
            }
            res[idx++] = map.get(query[1])[query[0]-1].index;
        }
\t\t
        return res;
    }

    class Node{ int index; String val;
        Node(int i, String v){ this.index = i; this.val = v; } }
\t\t
**Logic:**

make the array with trimmed values, (store both index and value using a custom object class) sort it using it\'s "value" variable and then put it in a hashmap with it\'s associated trim value. Now, say we need to find the index of 4rd smallest value from nums trimmed to the 2nd rightmost value, we get the array assosiated with the trim value of 2, find the object at (4-1)th index, and get it\'s "index" variable.

_Explanation source: [original post](https://leetcode.com/problems/query-kth-smallest-trimmed-number/solutions/2292573/)_

```java
import java.util.*;

public class Solution2343_QueryKthSmallestTrimmedNumber {
    public int[] smallestTrimmedNumbers(String[] nums, int[][] queries) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2343_QueryKthSmallestTrimmedNumberTest.java`](../../../../../../test/java/leetcode/heaps/lc_2343_query_kth_smallest_trimmed_number/java/Solution2343_QueryKthSmallestTrimmedNumberTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

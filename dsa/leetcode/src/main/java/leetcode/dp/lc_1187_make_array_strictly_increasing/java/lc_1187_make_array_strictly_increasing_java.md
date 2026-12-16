<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1187 — Make Array Strictly Increasing

### *Dynamic Programming · Array, Binary Search, Dynamic Programming, Sorting, Longest Increasing Subsequence*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1187** | 🔴 Hard | Array, Binary Search, Dynamic Programming, Sorting, Longest Increasing Subsequence | [`Solution1187_MakeArrayStrictlyIncreasing_Approach1.java`](./Solution1187_MakeArrayStrictlyIncreasing_Approach1.java) · [`Solution1187_MakeArrayStrictlyIncreasing_Approach2.java`](./Solution1187_MakeArrayStrictlyIncreasing_Approach2.java) | [Open Problem](https://leetcode.com/problems/make-array-strictly-increasing/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integer arrays `arr1` and `arr2`, return the minimum number of operations (possibly zero) needed to make `arr1` strictly increasing.

In one operation, you can choose two indices `0 <= i < arr1.length` and `0 <= j < arr2.length` and do the assignment `arr1[i] = arr2[j]`.

If there is no way to make `arr1` strictly increasing, return `-1`.

**Example 1:**
    
    
    **Input:** arr1 = [1,5,3,6,7], arr2 = [1,3,2,4]
    **Output:** 1
    **Explanation:** Replace 5 with 2, then arr1 = [1, 2, 3, 6, 7].
    

**Example 2:**
    
    
    **Input:** arr1 = [1,5,3,6,7], arr2 = [4,3,1]
    **Output:** 2
    **Explanation:** Replace 5 with 3 and then replace 3 with 4. arr1 = [1, 3, 4, 6, 7].
    

**Example 3:**
    
    
    **Input:** arr1 = [1,5,3,6,7], arr2 = [1,6,3,3]
    **Output:** -1
    **Explanation:** You can't make arr1 strictly increasing.

**Constraints:**

  * `1 <= arr1.length, arr2.length <= 2000`
  * `0 <= arr1[i], arr2[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1187_MakeArrayStrictlyIncreasing_Approach1.java`](./Solution1187_MakeArrayStrictlyIncreasing_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Guys Please Voteup:))**

1. To solve this problem, we can use a dynamic programming approach. Let\'s define a two-dimensional array dp where dp[i][j] represents the minimum number of operations needed to make the subarray arr1[0:i] strictly increasing, where the last element of arr1 is arr1[i], and the last element of arr2 used in the operation is arr2[j].

1. Initially, we can set dp[i][j] to a large value or infinity for all elements in the dp array. We\'ll use Infinity to represent an invalid state.
1. We\'ll iterate through the elements of arr1 and arr2, and for each pair of indices (i, j), we\'ll update dp[i][j] based on the following conditions:

1. If arr1[i] > arr1[i-1], it means that arr1[i] is greater than the previous element in arr1, and we don\'t need any operations. So we can set dp[i][j] = dp[i-1][j].

1. If arr1[i] > arr2[j], it means that we can make arr1[i] greater by assigning it the value of arr2[j]. We\'ll choose the minimum number of operations between the current value of dp[i][j] and dp[i-1][k] + 1, where k iterates from 0 to j-1.

1. At the end of the iteration, we\'ll find the minimum number of operations needed to make the entire arr1 strictly increasing by finding the minimum value in the last row of the dp array.

1. If there is no way to make arr1 strictly increasing, the minimum number of operations will remain as Infinity, and we\'ll return -1.

Instead of considering dp[][] be the minimum number of swaps required, let\'s think of it in another way. Let\'s instead consider dp[i][j] be the minimum last number of a strictly increasing sequence from 0 ... i indexes of array 1 with j swaps. The intuition is that It is in our best interest in minimizing the last number to leave more rooms for the future numbers from i+1 ... arr1.length-1.
Transitions

For each arr1[i], we have 2 options - we either swap it with an element in arr2, or we don\'t, but it must be greater than arr1[i-1].
Thus, we have the following transitional states:

Let a = arr1[i] if arr1[i] > arr1[i-1], else INF (don\'t swap)
Let b = the higher element of dp[i-1][j-1] in arr2, else INF if it does not exist (swap)
Then, dp[i][j] = min(a, b)

Where is the answer?

In the end, we loop through all dp[arr1.length-1][j] from j = 0 ... arr2.length, and the first occurrence of not INF, we return j.
Java

**Time O(NMlogM)
Space O(M)**

**Java Code**

**C++ Code**

**Python Code**

_Explanation source: [original post](https://leetcode.com/problems/make-array-strictly-increasing/solutions/3646689/)_

```java
import java.util.*;

public class Solution1187_MakeArrayStrictlyIncreasing_Approach1 { 
    public int makeArrayIncreasing(int[] arr1, int[] arr2) {
        Arrays.sort(arr2);
        
        int answer = dfs(0, -1, arr1, arr2);
        
        return answer < 2_001 ? answer : -1;
    }
    
    Map<Pair<Integer, Integer>, Integer> dp = new HashMap<>();
    private int dfs(int i, int prev, int[] arr1, int[] arr2) {
        if (i == arr1.length) {
            return 0;
        }
        if (dp.containsKey(new Pair<>(i, prev))) {
            return dp.get(new Pair<>(i, prev));
        }

        int cost = 2_001;

        // If arr1[i] is already greater than prev, we can leave it be.
        if (arr1[i] > prev) {
            cost = dfs(i + 1, arr1[i], arr1, arr2);
        }

        // Find a replacement with the smallest value in arr2.
        int idx = bisectRight(arr2, prev);

        // Replace arr1[i], with a cost of 1 operation.
        if (idx < arr2.length) {
            cost = Math.min(cost, 1 + dfs(i + 1, arr2[idx], arr1, arr2));
        }

        dp.put(new Pair<>(i, prev), cost);
        return cost;
    }
    
    private static int bisectRight(int[] arr, int value) {
        int left = 0, right = arr.length;
        while (left < right) {
            int mid = (left + right) / 2;
            if (arr[mid] <= value) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    } 
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1187_MakeArrayStrictlyIncreasing_Approach2.java`](./Solution1187_MakeArrayStrictlyIncreasing_Approach2.java)

```java
import java.util.*;

public class Solution1187_MakeArrayStrictlyIncreasing_Approach2 {
    public int makeArrayIncreasing(int[] arr1, int[] arr2) {
        Map<Integer, Integer> dp = new HashMap<>();
        Arrays.sort(arr2);
        int n = arr2.length;
        dp.put(-1, 0);

        for (int i = 0; i < arr1.length; i++) {
            Map<Integer, Integer> newDp = new HashMap<>();
            for (int prev : dp.keySet()) {
                if (arr1[i] > prev) {
                    newDp.put(arr1[i], Math.min(newDp.getOrDefault(arr1[i], Integer.MAX_VALUE), dp.get(prev)));
                }
                int idx = bisectRight(arr2, prev);
                if (idx < n) {
                    newDp.put(arr2[idx], Math.min(newDp.getOrDefault(arr2[idx], Integer.MAX_VALUE), 1 + dp.get(prev)));
                }
            }
            dp = newDp;
        }
        
        int answer = Integer.MAX_VALUE;
        for (int value : dp.values()) {
            answer = Math.min(answer, value);
        }
        
        return answer == Integer.MAX_VALUE ? -1 : answer;
    }
    
    private static int bisectRight(int[] arr, int value) {
        int left = 0, right = arr.length;
        while (left < right) {
            int mid = (left + right) / 2;
            if (arr[mid] <= value) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1187_MakeArrayStrictlyIncreasing_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1187_make_array_strictly_increasing/java/Solution1187_MakeArrayStrictlyIncreasing_Approach1Test.java)
- [`Solution1187_MakeArrayStrictlyIncreasing_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1187_make_array_strictly_increasing/java/Solution1187_MakeArrayStrictlyIncreasing_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

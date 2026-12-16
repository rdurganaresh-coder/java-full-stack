<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #718 — Maximum Length of Repeated Subarray

### *Dynamic Programming · Array, Binary Search, Dynamic Programming, Sliding Window, Rolling Hash, Hash Function*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#718** | 🟡 Medium | Array, Binary Search, Dynamic Programming, Sliding Window, Rolling Hash, Hash Function | [`Solution0718_MaximumLengthOfRepeatedSubarray_Approach1.java`](./Solution0718_MaximumLengthOfRepeatedSubarray_Approach1.java) · [`Solution0718_MaximumLengthOfRepeatedSubarray_Approach2.java`](./Solution0718_MaximumLengthOfRepeatedSubarray_Approach2.java) · [`Solution0718_MaximumLengthOfRepeatedSubarray_Approach3.java`](./Solution0718_MaximumLengthOfRepeatedSubarray_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-length-of-repeated-subarray/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integer arrays `nums1` and `nums2`, return _the maximum length of a subarray that appears in**both** arrays_.

**Example 1:**
    
    
    **Input:** nums1 = [1,2,3,2,1], nums2 = [3,2,1,4,7]
    **Output:** 3
    **Explanation:** The repeated subarray with maximum length is [3,2,1].
    

**Example 2:**
    
    
    **Input:** nums1 = [0,0,0,0,0], nums2 = [0,0,0,0,0]
    **Output:** 5
    **Explanation:** The repeated subarray with maximum length is [0,0,0,0,0].
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 1000`
  * `0 <= nums1[i], nums2[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0718_MaximumLengthOfRepeatedSubarray_Approach1.java`](./Solution0718_MaximumLengthOfRepeatedSubarray_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**MEMOIZATION 1 -** *TC - O(N^3) & SC - O(N^3)*   **(TLE)**

**MEMOIZATION 2 -** *TC - O(N^2) & SC - O(N^2)*   **(ACCEPTED)**

**TABULATION 1 -** *TC - O(N^2) & SC - O(N^2)*   **(ACCEPTED)**

**TABULATION 2 -** *TC - O(N^2) & SC - O(N)*   **(BEST APPROACH)**

_Explanation source: [original post](https://leetcode.com/problems/maximum-length-of-repeated-subarray/solutions/1752606/)_

```java
import java.util.*;

public class Solution0718_MaximumLengthOfRepeatedSubarray_Approach1 {
    public int findLength(int[] A, int[] B) {
        int ans = 0;
        Map<Integer, ArrayList<Integer>> Bstarts = new HashMap();
        for (int j = 0; j < B.length; j++) {
            Bstarts.computeIfAbsent(B[j], x -> new ArrayList()).add(j);
        }

        for (int i = 0; i < A.length; i++) if (Bstarts.containsKey(A[i])) {
            for (int j: Bstarts.get(A[i])) {
                int k = 0;
                while (i+k < A.length && j+k < B.length && A[i+k] == B[j+k]) {
                    k++;
                }
                ans = Math.max(ans, k);
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0718_MaximumLengthOfRepeatedSubarray_Approach2.java`](./Solution0718_MaximumLengthOfRepeatedSubarray_Approach2.java)

```java
import java.util.*;

public class Solution0718_MaximumLengthOfRepeatedSubarray_Approach2 {
    public boolean check(int length, int[] A, int[] B) {
        Set<String> seen = new HashSet();
        for (int i = 0; i + length <= A.length; ++i) {
            seen.add(Arrays.toString(Arrays.copyOfRange(A, i, i+length)));
        }
        for (int j = 0; j + length <= B.length; ++j) {
            if (seen.contains(Arrays.toString(Arrays.copyOfRange(B, j, j+length)))) {
                return true;
            }
        }
        return false;
    }

    public int findLength(int[] A, int[] B) {
        int lo = 0, hi = Math.min(A.length, B.length) + 1;
        while (lo < hi) {
            int mi = (lo + hi) / 2;
            if (check(mi, A, B)) {
                lo = mi + 1;
            }
            else hi = mi;
        }
        return lo - 1;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0718_MaximumLengthOfRepeatedSubarray_Approach3.java`](./Solution0718_MaximumLengthOfRepeatedSubarray_Approach3.java)

```java
import java.util.*;

public class Solution0718_MaximumLengthOfRepeatedSubarray_Approach3 {
    public int findLength(int[] A, int[] B) {
        int ans = 0;
        int[][] memo = new int[A.length + 1][B.length + 1];
        for (int i = A.length - 1; i >= 0; --i) {
            for (int j = B.length - 1; j >= 0; --j) {
                if (A[i] == B[j]) {
                    memo[i][j] = memo[i+1][j+1] + 1;
                    if (ans < memo[i][j]) {
                        ans = memo[i][j];
                    }
                }
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0718_MaximumLengthOfRepeatedSubarray_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0718_maximum_length_of_repeated_subarray/java/Solution0718_MaximumLengthOfRepeatedSubarray_Approach1Test.java)
- [`Solution0718_MaximumLengthOfRepeatedSubarray_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0718_maximum_length_of_repeated_subarray/java/Solution0718_MaximumLengthOfRepeatedSubarray_Approach2Test.java)
- [`Solution0718_MaximumLengthOfRepeatedSubarray_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0718_maximum_length_of_repeated_subarray/java/Solution0718_MaximumLengthOfRepeatedSubarray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

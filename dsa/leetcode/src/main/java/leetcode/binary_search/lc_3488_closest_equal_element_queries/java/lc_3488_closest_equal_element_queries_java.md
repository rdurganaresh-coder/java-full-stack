<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3488 — Closest Equal Element Queries

### *Binary Search · Array, Hash Table, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3488** | 🟡 Medium | Array, Hash Table, Binary Search | [`Solution3488_ClosestEqualElementQueries_Approach1.java`](./Solution3488_ClosestEqualElementQueries_Approach1.java) · [`Solution3488_ClosestEqualElementQueries_Approach2.java`](./Solution3488_ClosestEqualElementQueries_Approach2.java) · [`Solution3488_ClosestEqualElementQueries_Approach3.java`](./Solution3488_ClosestEqualElementQueries_Approach3.java) | [Open Problem](https://leetcode.com/problems/closest-equal-element-queries/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **circular** array `nums` and an array `queries`.

For each query `i`, you have to find the following:

  * The **minimum** distance between the element at index `queries[i]` and **any** other index `j` in the **circular** array, where `nums[j] == nums[queries[i]]`. If no such index exists, the answer for that query should be -1.



Return an array `answer` of the **same** size as `queries`, where `answer[i]` represents the result for query `i`.

**Example 1:**

**Input:** nums = [1,3,1,4,1,3,2], queries = [0,3,5]

**Output:** [2,-1,3]

**Explanation:**

  * Query 0: The element at `queries[0] = 0` is `nums[0] = 1`. The nearest index with the same value is 2, and the distance between them is 2.
  * Query 1: The element at `queries[1] = 3` is `nums[3] = 4`. No other index contains 4, so the result is -1.
  * Query 2: The element at `queries[2] = 5` is `nums[5] = 3`. The nearest index with the same value is 1, and the distance between them is 3 (following the circular path: `5 -> 6 -> 0 -> 1`).



**Example 2:**

**Input:** nums = [1,2,3,4], queries = [0,1,2,3]

**Output:** [-1,-1,-1,-1]

**Explanation:**

Each value in `nums` is unique, so no index shares the same value as the queried element. This results in -1 for all queries.

**Constraints:**

  * `1 <= queries.length <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^6`
  * `0 <= queries[i] < nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3488_ClosestEqualElementQueries_Approach1.java`](./Solution3488_ClosestEqualElementQueries_Approach1.java)

```java
import java.util.*;

public class Solution3488_ClosestEqualElementQueries_Approach1 {

    public List<Integer> solveQueries(int[] nums, int[] queries) {
        int n = nums.length;
        HashMap<Integer, ArrayList<Integer>> numsPos = new HashMap<>();
        for (int i = 0; i < n; i++) {
            numsPos.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }
        for (ArrayList<Integer> pos : numsPos.values()) {
            int x = pos.get(0);
            int last = pos.get(pos.size() - 1);
            pos.add(0, last - n);
            pos.add(x + n);
        }
        List<Integer> result = new ArrayList<>();
        for (int q : queries) {
            int x = nums[q];
            ArrayList<Integer> posList = numsPos.get(x);

            if (posList.size() == 3) {
                result.add(-1);
                continue;
            }

            int idx = Collections.binarySearch(posList, q);
            if (idx < 0) idx = -idx - 1;

            int dist = Math.min(
                posList.get(idx + 1) - posList.get(idx),
                posList.get(idx) - posList.get(idx - 1)
            );
            result.add(dist);
        }
        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3488_ClosestEqualElementQueries_Approach2.java`](./Solution3488_ClosestEqualElementQueries_Approach2.java)

```java
import java.util.*;

public class Solution3488_ClosestEqualElementQueries_Approach2 {

    public List<Integer> solveQueries(int[] nums, int[] queries) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        HashMap<Integer, Integer> pos = new HashMap<>();
        for (int i = -n; i < n; i++) {
            if (i >= 0) {
                left[i] = pos.getOrDefault(nums[i], i - n);
            }
            pos.put(nums[((i % n) + n) % n], i);
        }

        pos.clear();
        for (int i = 2 * n - 1; i >= 0; i--) {
            if (i < n) {
                right[i] = pos.getOrDefault(nums[i], i + n);
            }
            pos.put(nums[i % n], i);
        }

        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < queries.length; i++) {
            int x = queries[i];
            if (x - left[x] == n) {
                result.add(-1);
            } else {
                result.add(Math.min(x - left[x], right[x] - x));
            }
        }
        return result;
    }
}
```

### 💡 Approach 3: solved using binary search and hash map | video solution available — [`Solution3488_ClosestEqualElementQueries_Approach3.java`](./Solution3488_ClosestEqualElementQueries_Approach3.java)

#### 📝 Explanation

**Intuition**

steps:
1. first group all the indices as per their value.
2. process each query,
take index = q[i]
find the value = nums[q[i]]
find all the indices where this same value is present = mp[value] or mp[nums[q[i]]]
then we find the position of query index in the list of indices using binary search
using the position we find the left and right index of the query index and then find the distances and take the minimum

distance between two indices i and j in circular array :
direct distance = abs[i-j]
circular distance = n-abs[i-j]

_Explanation source: [original post](https://leetcode.com/problems/closest-equal-element-queries/solutions/7932156/)_

```java
import java.util.*;

public class Solution3488_ClosestEqualElementQueries_Approach3 {
    public List<Integer> solveQueries(int[] nums, int[] queries) {
        int n = nums.length;
        Map<Integer, List<Integer>> map = new HashMap<>();

        // store indices
        for (int i = 0; i < n; i++) {
            map.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }

        List<Integer> ans = new ArrayList<>();

        for (int q : queries) {
            List<Integer> v = map.get(nums[q]);

            // only one time present
            if (v.size() == 1) {
                ans.add(-1);
                continue;
            }

            int pos = Collections.binarySearch(v, q);
            int res = Integer.MAX_VALUE;

            // left neighbor
            int left = v.get((pos - 1 + v.size()) % v.size());
            int d1 = Math.abs(q - left);
            res = Math.min(res, Math.min(d1, n - d1));

            // right neighbor
            int right = v.get((pos + 1) % v.size());
            int d2 = Math.abs(q - right);
            res = Math.min(res, Math.min(d2, n - d2));

            ans.add(res);
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3488_ClosestEqualElementQueries_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3488_closest_equal_element_queries/java/Solution3488_ClosestEqualElementQueries_Approach1Test.java)
- [`Solution3488_ClosestEqualElementQueries_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3488_closest_equal_element_queries/java/Solution3488_ClosestEqualElementQueries_Approach2Test.java)
- [`Solution3488_ClosestEqualElementQueries_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3488_closest_equal_element_queries/java/Solution3488_ClosestEqualElementQueries_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

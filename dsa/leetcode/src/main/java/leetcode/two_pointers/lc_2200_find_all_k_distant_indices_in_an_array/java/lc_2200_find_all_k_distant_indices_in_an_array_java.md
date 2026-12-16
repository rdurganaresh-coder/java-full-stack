<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2200 — Find All K-Distant Indices in an Array

### *Sliding Window & Two Pointers · Array, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2200** | 🟢 Easy | Array, Two Pointers | [`Solution2200_FindAllKDistantIndicesInAnArray_Approach1.java`](./Solution2200_FindAllKDistantIndicesInAnArray_Approach1.java) · [`Solution2200_FindAllKDistantIndicesInAnArray_Approach2.java`](./Solution2200_FindAllKDistantIndicesInAnArray_Approach2.java) · [`Solution2200_FindAllKDistantIndicesInAnArray_Approach3.java`](./Solution2200_FindAllKDistantIndicesInAnArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-all-k-distant-indices-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and two integers `key` and `k`. A **k-distant index** is an index `i` of `nums` for which there exists at least one index `j` such that `|i - j| <= k` and `nums[j] == key`.

Return _a list of all k-distant indices sorted in**increasing order**_.

**Example 1:**
    
    
    **Input:** nums = [3,4,9,1,3,9,5], key = 9, k = 1
    **Output:** [1,2,3,4,5,6]
    **Explanation:** Here, nums[2] == key and nums[5] == key.
    - For index 0, |0 - 2| > k and |0 - 5| > k, so there is no j where |0 - j| <= k and nums[j] == key. Thus, 0 is not a k-distant index.
    - For index 1, |1 - 2| <= k and nums[2] == key, so 1 is a k-distant index.
    - For index 2, |2 - 2| <= k and nums[2] == key, so 2 is a k-distant index.
    - For index 3, |3 - 2| <= k and nums[2] == key, so 3 is a k-distant index.
    - For index 4, |4 - 5| <= k and nums[5] == key, so 4 is a k-distant index.
    - For index 5, |5 - 5| <= k and nums[5] == key, so 5 is a k-distant index.
    - For index 6, |6 - 5| <= k and nums[5] == key, so 6 is a k-distant index.
    Thus, we return [1,2,3,4,5,6] which is sorted in increasing order. 
    

**Example 2:**
    
    
    **Input:** nums = [2,2,2,2,2], key = 2, k = 2
    **Output:** [0,1,2,3,4]
    **Explanation:** For all indices i in nums, there exists some index j such that |i - j| <= k and nums[j] == key, so every index is a k-distant index. 
    Hence, we return [0,1,2,3,4].
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 1000`
  * `key` is an integer from the array `nums`.
  * `1 <= k <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2200_FindAllKDistantIndicesInAnArray_Approach1.java`](./Solution2200_FindAllKDistantIndicesInAnArray_Approach1.java)

```java
import java.util.*;

public class Solution2200_FindAllKDistantIndicesInAnArray_Approach1 {

    public List<Integer> findKDistantIndices(int[] nums, int key, int k) {
        List<Integer> res = new ArrayList<>();
        int n = nums.length;
        // traverse number pairs
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                if (nums[j] == key && Math.abs(i - j) <= k) {
                    res.add(i);
                    break; // early termination to prevent duplicate addition
                }
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2200_FindAllKDistantIndicesInAnArray_Approach2.java`](./Solution2200_FindAllKDistantIndicesInAnArray_Approach2.java)

```java
import java.util.*;

public class Solution2200_FindAllKDistantIndicesInAnArray_Approach2 {

    public List<Integer> findKDistantIndices(int[] nums, int key, int k) {
        List<Integer> res = new ArrayList<>();
        int r = 0; // unjudged minimum index
        int n = nums.length;
        for (int j = 0; j < n; ++j) {
            if (nums[j] == key) {
                int l = Math.max(r, j - k);
                r = Math.min(n - 1, j + k) + 1;
                for (int i = l; i < r; ++i) {
                    res.add(i);
                }
            }
        }
        return res;
    }
}
```

### 💡 Approach 3: 2 Approaches🔥 || CPP / JAVA / PYTHON / GO ||😊100% beats ||👍easy to understand — [`Solution2200_FindAllKDistantIndicesInAnArray_Approach3.java`](./Solution2200_FindAllKDistantIndicesInAnArray_Approach3.java)

#### 📝 Explanation

**Problem Statement**

Given an integer array `nums`, a key, and an integer `k`, return all `i` such that there exists at least one index `j` where:
- `nums[j] == key`, and
- `abs(i - j) <= k`

---

**✅ Intuition**

Our goal is to identify all indices that lie within a distance `k` from any element equal to `key` in the array. The brute force way is to check every index and see if it lies within the desired distance of any matching index.

---

**✅ Approach 1: Difference Array (Efficient Range Update)**

We use a **difference array** to mark ranges `[i-k, i+k]` for every `nums[i] == key`. Then, we compute prefix sums to find which indices are affected.

**Complexity**

- **Time Complexity**: $$O(n)$$
- **Space Complexity**: $$O(n)$$

**🔷 C++ Code**

**🔷 Java Code**

**🔷 Python Code**

**🔷 Go Code**

---

**✅ Approach 2: Min-Heap / Priority Queue of Key Indices**

First, gather all indices where `nums[i] == key`, then for each index `i`, check if any key index is within distance `k`.

**Complexity**

- **Time Complexity**: $$O(n \cdot m)$$ in worst case (m = number of key indices)
- **Space Complexity**: $$O(m + n)$$

**🔷 C++ Code**

**🔷 Java Code**

**🔷 Python Code**

**🔷 Go Code**

_Explanation source: [original post](https://leetcode.com/problems/find-all-k-distant-indices-in-an-array/solutions/6874072/)_

```java
import java.util.*;

public class Solution2200_FindAllKDistantIndicesInAnArray_Approach3 {
    public List<Integer> findKDistantIndices(int[] nums, int key, int k) {
        int n = nums.length;
        int[] diff = new int[n + 1];
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (nums[i] == key) {
                int start = Math.max(0, i - k);
                int end = Math.min(n, i + k + 1);
                diff[start]++;
                if (end < n) diff[end]--;
            }
        }

        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += diff[i];
            if (sum > 0) result.add(i);
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2200_FindAllKDistantIndicesInAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2200_find_all_k_distant_indices_in_an_array/java/Solution2200_FindAllKDistantIndicesInAnArray_Approach1Test.java)
- [`Solution2200_FindAllKDistantIndicesInAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2200_find_all_k_distant_indices_in_an_array/java/Solution2200_FindAllKDistantIndicesInAnArray_Approach2Test.java)
- [`Solution2200_FindAllKDistantIndicesInAnArray_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2200_find_all_k_distant_indices_in_an_array/java/Solution2200_FindAllKDistantIndicesInAnArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #349 — Intersection of Two Arrays

### *Binary Search · Array, Hash Table, Two Pointers, Binary Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#349** | 🟢 Easy | Array, Hash Table, Two Pointers, Binary Search, Sorting | [`Solution0349_IntersectionOfTwoArrays_Approach1.java`](./Solution0349_IntersectionOfTwoArrays_Approach1.java) · [`Solution0349_IntersectionOfTwoArrays_Approach2.java`](./Solution0349_IntersectionOfTwoArrays_Approach2.java) · [`Solution0349_IntersectionOfTwoArrays_Approach3.java`](./Solution0349_IntersectionOfTwoArrays_Approach3.java) | [Open Problem](https://leetcode.com/problems/intersection-of-two-arrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integer arrays `nums1` and `nums2`, return _an array of their intersection_. Each element in the result must be **unique** and you may return the result in **any order**.

**Example 1:**
    
    
    **Input:** nums1 = [1,2,2,1], nums2 = [2,2]
    **Output:** [2]
    

**Example 2:**
    
    
    **Input:** nums1 = [4,9,5], nums2 = [9,4,9,8,4]
    **Output:** [9,4]
    **Explanation:** [4,9] is also accepted.
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 1000`
  * `0 <= nums1[i], nums2[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0349_IntersectionOfTwoArrays_Approach1.java`](./Solution0349_IntersectionOfTwoArrays_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

<!-- Describe your approach to solving the problem. -->
i have used HashSet to solve the Question.
- First i have copied the array to the Sets to Remove Duplicates.
- Then i checked whether Elements of 1st Hashset is present in the 2nd Hashset or not by using .contains() Function.
- Then Add to a new Set And then copied to the integer array.

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/intersection-of-two-arrays/solutions/3104940/)_

```java
import java.util.*;

public class Solution0349_IntersectionOfTwoArrays_Approach1 {
    public int[] intersection(int[] nums1, int[] nums2) {
        // Sort both arrays
        Arrays.sort(nums1);
        Arrays.sort(nums2);

        // Initialize two pointers
        int N = nums1.length;
        int M = nums2.length;
        int p1 = 0;
        int p2 = 0;
        
        // Create set that stores integers appearing in both arrays
        Set<Integer> intersection = new HashSet<>();

        // Iterate the pointers from left to right
        while (p1 < N && p2 < M) {
            // Add a value to the set if values at both pointers equal
            if (nums1[p1] == nums2[p2]) {
                intersection.add(nums1[p1]);
                p1++;
                p2++;
            }
            // Otherwise, increment the pointer of the smaller integer
            else if (nums1[p1] < nums2[p2]) {
                p1++;
            }
            else {
                p2++;
            }
        }

        // Convert intersection to an array
        int K = intersection.size();
        int[] result = new int[K];
        int curr = 0;
        for (int x: intersection) {
            result[curr++] = x;
        }

        //Return the result
        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0349_IntersectionOfTwoArrays_Approach2.java`](./Solution0349_IntersectionOfTwoArrays_Approach2.java)

```java
import java.util.*;

public class Solution0349_IntersectionOfTwoArrays_Approach2 {
  public int[] intersection(int[] nums1, int[] nums2) {
    Set<Integer> set1 = new HashSet<>();
    for (Integer n : nums1) {
        set1.add(n);
    } 
    Set<Integer> set2 = new HashSet<>();
    for (Integer n : nums2) {
        set2.add(n);
    }
    set1.retainAll(set2);
    int[] output = new int[set1.size()];
    int idx = 0;
    for (int s : set1) {
        output[idx++] = s;
    }
    return output;
  }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0349_IntersectionOfTwoArrays_Approach3.java`](./Solution0349_IntersectionOfTwoArrays_Approach3.java)

```java
import java.util.*;

public class Solution0349_IntersectionOfTwoArrays_Approach3 {
  public int[] setIntersection(Set<Integer> set1, Set<Integer> set2) {
    int[] output = new int[set1.size()];
    int idx = 0;
    for (Integer s : set1) {
        if (set2.contains(s)){
            output[idx++] = s;
        } 
    }
    return Arrays.copyOf(output, idx);
  }
  public int[] intersection(int[] nums1, int[] nums2) {
    Set<Integer> set1 = new HashSet<>();
    for (Integer n : nums1) {
        set1.add(n);
    } 
    Set<Integer> set2 = new HashSet<>();
    for (Integer n : nums2) {
        set2.add(n);
    }
    if (set1.size() < set2.size()){
        return setIntersection(set1, set2);
    } else {
        return setIntersection(set2, set1);
    } 
  }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0349_IntersectionOfTwoArrays_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0349_intersection_of_two_arrays/java/Solution0349_IntersectionOfTwoArrays_Approach1Test.java)
- [`Solution0349_IntersectionOfTwoArrays_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0349_intersection_of_two_arrays/java/Solution0349_IntersectionOfTwoArrays_Approach2Test.java)
- [`Solution0349_IntersectionOfTwoArrays_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0349_intersection_of_two_arrays/java/Solution0349_IntersectionOfTwoArrays_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

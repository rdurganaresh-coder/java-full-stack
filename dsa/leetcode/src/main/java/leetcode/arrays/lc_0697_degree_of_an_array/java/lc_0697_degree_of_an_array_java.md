<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #697 — Degree of an Array

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#697** | 🟢 Easy | Array, Hash Table | [`Solution0697_DegreeOfAnArray_Approach1.java`](./Solution0697_DegreeOfAnArray_Approach1.java) · [`Solution0697_DegreeOfAnArray_Approach2.java`](./Solution0697_DegreeOfAnArray_Approach2.java) | [Open Problem](https://leetcode.com/problems/degree-of-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a non-empty array of non-negative integers `nums`, the **degree** of this array is defined as the maximum frequency of any one of its elements.

Your task is to find the smallest possible length of a (contiguous) subarray of `nums`, that has the same degree as `nums`.

**Example 1:**
    
    
    **Input:** nums = [1,2,2,3,1]
    **Output:** 2
    **Explanation:** 
    The input array has a degree of 2 because both elements 1 and 2 appear twice.
    Of the subarrays that have the same degree:
    [1, 2, 2, 3, 1], [1, 2, 2, 3], [2, 2, 3, 1], [1, 2, 2], [2, 2, 3], [2, 2]
    The shortest length is 2. So return 2.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,2,3,1,4,2]
    **Output:** 6
    **Explanation:** 
    The degree is 3 because the element 2 is repeated 3 times.
    So [2,2,3,1,4,2] is the shortest subarray, therefore returning 6.
    

**Constraints:**

  * `nums.length` will be between 1 and 50,000.
  * `nums[i]` will be an integer between 0 and 49,999.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0697_DegreeOfAnArray_Approach1.java`](./Solution0697_DegreeOfAnArray_Approach1.java)

```java
import java.util.*;

public class Solution0697_DegreeOfAnArray_Approach1 {
    public int findShortestSubArray(int[] nums) {
        Map<Integer, Integer> left = new HashMap(),
            right = new HashMap(), count = new HashMap();

        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];
            if (left.get(x) == null) {
                left.put(x, I);
            }
            right.put(x, i);
            count.put(x, count.getOrDefault(x, 0) + 1);
        }

        int ans = nums.length;
        int degree = Collections.max(count.values());
        for (int x: count.keySet()) {
            if (count.get(x) == degree) {
                ans = Math.min(ans, right.get(x) - left.get(x) + 1);
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Simple Solution  || Using Map || java and cpp — [`Solution0697_DegreeOfAnArray_Approach2.java`](./Solution0697_DegreeOfAnArray_Approach2.java)

#### 📝 Explanation

**Intuition**

The degree of the array is determined by the element(s) that appear most frequently. To find the shortest subarray with the same degree, we need to identify the first and last occurrences of each element with maximum frequency. The distance between these positions gives the length of the subarray. Choosing the smallest such distance across all elements with maximum frequency gives the answer.

**Approach**

1. Use a `map<int,int>` (or `HashMap` in Java) to count the frequency of each number.
2. Find the **maximum frequency** `f` among all elements.
3. Initialize `ans` as `INT_MAX`.
4. For each element `x` with frequency equal to `f`:
   - Find the first occurrence (`l`) and last occurrence (`r`) of `x` in `nums`.
   - Update `ans = min(ans, r - l + 1)`.
5. Return `ans` as the length of the smallest contiguous subarray with the same degree.

**Complexity**

- **Time Complexity:** O(n²) in the worst case (for each element with max frequency, we scan the array to find first and last positions).
- **Space Complexity:** O(n) for storing the frequency map.

_Explanation source: [original post](https://leetcode.com/problems/degree-of-an-array/solutions/7321479/)_

```java
import java.util.*;

public class Solution0697_DegreeOfAnArray_Approach2 {
    public int findShortestSubArray(int[] nums) {
        Map<Integer, Integer> mp = new HashMap<>();
        for (int x : nums)
            mp.put(x, mp.getOrDefault(x, 0) + 1);

        int f = 0;
        for (int freq : mp.values())
            f = Math.max(f, freq);

        int ans = Integer.MAX_VALUE;
        for (int key : mp.keySet()) {
            if (mp.get(key) == f) {
                int l = 0, r = nums.length - 1;
                while (l <= r) {
                    if (nums[l] == key) break;
                    l++;
                }
                while (l < r) {
                    if (nums[r] == key) break;
                    r--;
                }
                ans = Math.min(ans, r - l + 1);
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0697_DegreeOfAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0697_degree_of_an_array/java/Solution0697_DegreeOfAnArray_Approach1Test.java)
- [`Solution0697_DegreeOfAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0697_degree_of_an_array/java/Solution0697_DegreeOfAnArray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

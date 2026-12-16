<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2215 — Find the Difference of Two Arrays

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2215** | 🟢 Easy | Array, Hash Table | [`Solution2215_FindTheDifferenceOfTwoArrays_Approach1.java`](./Solution2215_FindTheDifferenceOfTwoArrays_Approach1.java) · [`Solution2215_FindTheDifferenceOfTwoArrays_Approach2.java`](./Solution2215_FindTheDifferenceOfTwoArrays_Approach2.java) · [`Solution2215_FindTheDifferenceOfTwoArrays_Approach3.java`](./Solution2215_FindTheDifferenceOfTwoArrays_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-difference-of-two-arrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two **0-indexed** integer arrays `nums1` and `nums2`, return _a list_ `answer` _of size_ `2` _where:_

  * `answer[0]` _is a list of all**distinct** integers in_ `nums1` _which are**not** present in_ `nums2` _._
  * `answer[1]` _is a list of all**distinct** integers in_ `nums2` _which are**not** present in_ `nums1`.



**Note** that the integers in the lists may be returned in **any** order.

**Example 1:**
    
    
    **Input:** nums1 = [1,2,3], nums2 = [2,4,6]
    **Output:** [[1,3],[4,6]]
    **Explanation:** For nums1, nums1[1] = 2 is present at index 0 of nums2, whereas nums1[0] = 1 and nums1[2] = 3 are not present in nums2. Therefore, answer[0] = [1,3].
    For nums2, nums2[0] = 2 is present at index 1 of nums1, whereas nums2[1] = 4 and nums2[2] = 6 are not present in nums1. Therefore, answer[1] = [4,6].

**Example 2:**
    
    
    **Input:** nums1 = [1,2,3,3], nums2 = [1,1,2,2]
    **Output:** [[3],[]]
    **Explanation:** For nums1, nums1[2] and nums1[3] are not present in nums2. Since nums1[2] == nums1[3], their value is only included once and answer[0] = [3].
    Every integer in nums2 is present in nums1. Therefore, answer[1] = [].
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 1000`
  * `-1000 <= nums1[i], nums2[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2215_FindTheDifferenceOfTwoArrays_Approach1.java`](./Solution2215_FindTheDifferenceOfTwoArrays_Approach1.java)

```java
import java.util.*;

public class Solution2215_FindTheDifferenceOfTwoArrays_Approach1 {
    // Returns the elements in the first arg nums1 that don't exist in the second arg nums2.
    List<Integer> getElementsOnlyInFirstList(int[] nums1, int[] nums2) {
        Set<Integer> onlyInNums1 = new HashSet<> (); 
        
        // Iterate over each element in the list nums1.
        for (int num : nums1) {
            boolean existInNums2 = false;
            // Check if num is present in the second arg nums2.
            for (int x : nums2) {
                if (x == num) {
                    existInNums2 = true;
                    break;
                }
            }
            
            if (!existInNums2) {
                onlyInNums1.add(num);
            }
        }
        
        // Convert to vector.
        return new ArrayList<>(onlyInNums1);
    }
    
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        return Arrays.asList(getElementsOnlyInFirstList(nums1, nums2), getElementsOnlyInFirstList(nums2, nums1));
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2215_FindTheDifferenceOfTwoArrays_Approach2.java`](./Solution2215_FindTheDifferenceOfTwoArrays_Approach2.java)

```java
import java.util.*;

public class Solution2215_FindTheDifferenceOfTwoArrays_Approach2 {
    // Returns the elements in the first arg nums1 that don't exist in the second arg nums2.
    List<Integer> getElementsOnlyInFirstList(int[] nums1, int[] nums2) {
        Set<Integer> onlyInNums1 = new HashSet<> (); 
        
        // Store nums2 elements in an unordered set. 
        Set<Integer> existsInNums2 = new HashSet<> (); 
        for (int num : nums2) {
            existsInNums2.add(num);
        }
        
        // Iterate over each element in the list nums1.
        for (int num : nums1) {
            if (!existsInNums2.contains(num)) {
                onlyInNums1.add(num);
            }
        }
        
        // Convert to vector.
        return new ArrayList<>(onlyInNums1);
    }
    
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        return Arrays.asList(getElementsOnlyInFirstList(nums1, nums2), getElementsOnlyInFirstList(nums2, nums1));
    }
}
```

### 💡 Approach 3: 🏆 Easy to understand |⚡ Optimal O(N + M) | 🚀 Clean & Efficient — [`Solution2215_FindTheDifferenceOfTwoArrays_Approach3.java`](./Solution2215_FindTheDifferenceOfTwoArrays_Approach3.java)

#### 📝 Explanation

**🔹 Intuition & Approach 🔹**

💡 **Think of it as a "difference filter"!**
We need to find numbers that are **unique** in `nums1` and `nums2`, meaning they appear in one but **not** in the other.

---

**🚀 Steps to Solve**

1️⃣ **Store all unique numbers in sets** → 📦 `set1` for `nums1`, 📦 `set2` for `nums2`.
2️⃣ **Find elements in `set1` but not in `set2`** → 🧐 If `set2` **doesn’t contain** a number from `set1`, add it to the answer!
3️⃣ **Find elements in `set2` but not in `set1`** → Same process as step 2.
4️⃣ **Return both lists as a single answer!** ✅

---

**📌 Example for Better Understanding**

**Input**

**Steps**

- `set1` → `{1, 2, 3}` ✅ (removes duplicate `3`)
- `set2` → `{2, 4, 6}` ✅

- Elements **in `set1` but not in `set2`** → `{1, 3}` ➝ `[1, 3]`
- Elements **in `set2` but not in `set1`** → `{4, 6}` ➝ `[4, 6]`

**Output**

---

**⏱️ Time & Space Complexity**

**⏳ Time Complexity**

- **Adding elements to `HashSet`** → `O(N + M)`
- **Checking for distinct elements** → `O(N + M)`
- **Overall Complexity** → **O(N + M) ✅ (Most Optimal Solution)**

**🗂️ Space Complexity**

- **Two HashSets (`set1` & `set2`)** → `O(N + M)`
- **Two result lists (`list1` & `list2`)** → `O(N + M)`
- **Overall Complexity** → **O(N + M) ✅**

---

**🌟 Why Use `HashSet`?**

⚡ **Fast Lookup (`O(1)`)** → Checking if an element exists is super quick!
🚀 **Removes duplicates automatically** → No extra work needed!
🎯 **Optimized for large inputs** → No unnecessary loops!

---

_Explanation source: [original post](https://leetcode.com/problems/find-the-difference-of-two-arrays/solutions/6514833/)_

```java
import java.util.*;

public class Solution2215_FindTheDifferenceOfTwoArrays_Approach3 {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        // Use HashSets to store unique elements from both arrays
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();

        // Populate set1 with elements from nums1
        for (int num : nums1) {
            set1.add(num);
        }

        // Populate set2 with elements from nums2
        for (int num : nums2) {
            set2.add(num);
        }

        // Lists to store elements that are unique to each array
        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();

        // Find elements in set1 that are NOT in set2
        for (int num : set1) {
            if (!set2.contains(num)) {
                list1.add(num);
            }
        }

        // Find elements in set2 that are NOT in set1
        for (int num : set2) {
            if (!set1.contains(num)) {
                list2.add(num);
            }
        }

        // Return the two lists as a single result
        return Arrays.asList(list1, list2);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2215_FindTheDifferenceOfTwoArrays_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2215_find_the_difference_of_two_arrays/java/Solution2215_FindTheDifferenceOfTwoArrays_Approach1Test.java)
- [`Solution2215_FindTheDifferenceOfTwoArrays_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2215_find_the_difference_of_two_arrays/java/Solution2215_FindTheDifferenceOfTwoArrays_Approach2Test.java)
- [`Solution2215_FindTheDifferenceOfTwoArrays_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2215_find_the_difference_of_two_arrays/java/Solution2215_FindTheDifferenceOfTwoArrays_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

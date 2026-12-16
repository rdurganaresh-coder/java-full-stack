<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2570 — Merge Two 2D Arrays by Summing Values

### *Sliding Window & Two Pointers · Array, Hash Table, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2570** | 🟢 Easy | Array, Hash Table, Two Pointers | [`Solution2570_MergeTwo2dArraysBySummingValues_Approach1.java`](./Solution2570_MergeTwo2dArraysBySummingValues_Approach1.java) · [`Solution2570_MergeTwo2dArraysBySummingValues_Approach2.java`](./Solution2570_MergeTwo2dArraysBySummingValues_Approach2.java) · [`Solution2570_MergeTwo2dArraysBySummingValues_Approach3.java`](./Solution2570_MergeTwo2dArraysBySummingValues_Approach3.java) | [Open Problem](https://leetcode.com/problems/merge-two-2d-arrays-by-summing-values/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **2D** integer arrays `nums1` and `nums2.`

  * `nums1[i] = [id_i, val_i]` indicate that the number with the id `id_i` has a value equal to `val_i`.
  * `nums2[i] = [id_i, val_i]` indicate that the number with the id `id_i` has a value equal to `val_i`.



Each array contains **unique** ids and is sorted in **ascending** order by id.

Merge the two arrays into one array that is sorted in ascending order by id, respecting the following conditions:

  * Only ids that appear in at least one of the two arrays should be included in the resulting array.
  * Each id should be included **only once** and its value should be the sum of the values of this id in the two arrays. If the id does not exist in one of the two arrays, then assume its value in that array to be `0`.



Return _the resulting array_. The returned array must be sorted in ascending order by id.

**Example 1:**
    
    
    **Input:** nums1 = [[1,2],[2,3],[4,5]], nums2 = [[1,4],[3,2],[4,1]]
    **Output:** [[1,6],[2,3],[3,2],[4,6]]
    **Explanation:** The resulting array contains the following:
    - id = 1, the value of this id is 2 + 4 = 6.
    - id = 2, the value of this id is 3.
    - id = 3, the value of this id is 2.
    - id = 4, the value of this id is 5 + 1 = 6.
    

**Example 2:**
    
    
    **Input:** nums1 = [[2,4],[3,6],[5,5]], nums2 = [[1,3],[4,3]]
    **Output:** [[1,3],[2,4],[3,6],[4,3],[5,5]]
    **Explanation:** There are no common ids, so we just include each id with its value in the resulting list.
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 200`
  * `nums1[i].length == nums2[j].length == 2`
  * `1 <= id_i, val_i <= 1000`
  * Both arrays contain unique ids.
  * Both arrays are in strictly ascending order by id.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2570_MergeTwo2dArraysBySummingValues_Approach1.java`](./Solution2570_MergeTwo2dArraysBySummingValues_Approach1.java)

```java
import java.util.*;

public class Solution2570_MergeTwo2dArraysBySummingValues_Approach1 {

    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        Map<Integer, Integer> keyToSum = new TreeMap<>();

        // Copying the array nums1 to the map.
        for (int[] nums : nums1) {
            keyToSum.put(nums[0], nums[1]);
        }

        // Adding the values to existing keys or create new entries.
        for (int[] nums : nums2) {
            keyToSum.put(nums[0], keyToSum.getOrDefault(nums[0], 0) + nums[1]);
        }

        List<int[]> mergedList = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : keyToSum.entrySet()) {
            mergedList.add(new int[] { entry.getKey(), entry.getValue() });
        }

        // Convert the mergedList to int[][] array.
        int[][] mergedArray = new int[mergedList.size()][2];
        for (int i = 0; i < mergedList.size(); i++) {
            mergedArray[i] = mergedList.get(i);
        }

        return mergedArray;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2570_MergeTwo2dArraysBySummingValues_Approach2.java`](./Solution2570_MergeTwo2dArraysBySummingValues_Approach2.java)

```java
import java.util.*;

public class Solution2570_MergeTwo2dArraysBySummingValues_Approach2 {

    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        int N1 = nums1.length, N2 = nums2.length;
        int ptr1 = 0, ptr2 = 0;

        List<int[]> mergedArray = new ArrayList<>();
        while (ptr1 < N1 && ptr2 < N2) {
            // If the id is same, add the values and insert to the result.
            // Increment both pointers.
            if (nums1[ptr1][0] == nums2[ptr2][0]) {
                mergedArray.add(
                    new int[] {
                        nums1[ptr1][0],
                        nums1[ptr1][1] + nums2[ptr2][1],
                    }
                );
                ptr1++;
                ptr2++;
            } else if (nums1[ptr1][0] < nums2[ptr2][0]) {
                // If the id in nums1 is smaller, add it to result and increment the pointer
                mergedArray.add(nums1[ptr1]);
                ptr1++;
            } else {
                // If the id in nums2 is smaller, add it to result and increment the pointer
                mergedArray.add(nums2[ptr2]);
                ptr2++;
            }
        }

        // If pairs are remaining in the nums1, then add them to the result.
        while (ptr1 < N1) {
            mergedArray.add(nums1[ptr1]);
            ptr1++;
        }

        // If pairs are remaining in the nums2, then add them to the result.
        while (ptr2 < N2) {
            mergedArray.add(nums2[ptr2]);
            ptr2++;
        }

        // Convert List<int[]> to int[][]
        int[][] result = new int[mergedArray.size()][2];
        for (int i = 0; i < mergedArray.size(); i++) {
            result[i] = mergedArray.get(i);
        }

        return result;
    }
}
```

### 💡 Approach 3: Beats 100% | Merge Two 2D Arrays by Summing Values | Optimized Approach — [`Solution2570_MergeTwo2dArraysBySummingValues_Approach3.java`](./Solution2570_MergeTwo2dArraysBySummingValues_Approach3.java)

#### 📝 Explanation

**Youtube**

---

**🚀 **Beats 100% | Merge Two 2D Arrays by Summing Values | Optimized Approach**

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**💡 Problem Breakdown**

We are given two 2D integer arrays **nums1** and **nums2**, where:
- `nums1[i] = [id_i, val_i]` represents an ID with a value.
- `nums2[i] = [id_i, val_i]` represents an ID with a value.

**Goal**

Merge these two arrays into **one sorted 2D array** such that:
1. Each unique `id` appears **only once**.
2. If an `id` exists in both arrays, sum its values.
3. If an `id` appears in only one array, take its value as it is.
4. The final array must be **sorted in ascending order by `id`**.

---

**⏳ Complexity Analysis**

- **Time Complexity:** `O(N + M)`, where `N` and `M` are the sizes of `nums1` and `nums2`.
- **Space Complexity:** `O(N + M)`, for storing merged results.

---

**📝 Code Implementation**

**🔵 Java Solution**

---

**🟢 C++ Solution**

---

**🟣 Python3 Solution**

---

**🔴 C Solution**

---

**🟠 C# Solution**

---

**🟡 JavaScript Solution**

---

**🟣 TypeScript Solution**

---

**🔼 Please Upvote**

💡 **Let me know if you want further optimizations! 🚀🔥**

_Explanation source: [original post](https://leetcode.com/problems/merge-two-2d-arrays-by-summing-values/solutions/6483863/)_

```java
import java.util.*;

public class Solution2570_MergeTwo2dArraysBySummingValues_Approach3 {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        int m = nums1.length, n = nums2.length;
        int i = 0, j = 0;
        List<int[]> result = new ArrayList<>();

        while(i < m && j < n){
            if(nums1[i][0] == nums2[j][0]){
                result.add(new int[]{nums1[i][0], nums1[i][1] + nums2[j][1]});
                i++; j++;
            }
            else if(nums1[i][0] < nums2[j][0]){
                result.add(nums1[i]);
                i++;
            }
            else{
                result.add(nums2[j]);
                j++;
            }
        }
        while(i < m){
            result.add(nums1[i]);
            i++;
        }
        while(j < n){
            result.add(nums2[j]);
            j++;
        }
        return result.toArray(new int[result.size()][]);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2570_MergeTwo2dArraysBySummingValues_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2570_merge_two_2d_arrays_by_summing_values/java/Solution2570_MergeTwo2dArraysBySummingValues_Approach1Test.java)
- [`Solution2570_MergeTwo2dArraysBySummingValues_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2570_merge_two_2d_arrays_by_summing_values/java/Solution2570_MergeTwo2dArraysBySummingValues_Approach2Test.java)
- [`Solution2570_MergeTwo2dArraysBySummingValues_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2570_merge_two_2d_arrays_by_summing_values/java/Solution2570_MergeTwo2dArraysBySummingValues_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

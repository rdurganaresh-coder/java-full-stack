<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2089 — Find Target Indices After Sorting Array

### *Binary Search · Array, Binary Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2089** | 🟢 Easy | Array, Binary Search, Sorting | [`Solution2089_FindTargetIndicesAfterSortingArray_Approach1.java`](./Solution2089_FindTargetIndicesAfterSortingArray_Approach1.java) · [`Solution2089_FindTargetIndicesAfterSortingArray_Approach2.java`](./Solution2089_FindTargetIndicesAfterSortingArray_Approach2.java) · [`Solution2089_FindTargetIndicesAfterSortingArray_Approach3.java`](./Solution2089_FindTargetIndicesAfterSortingArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-target-indices-after-sorting-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and a target element `target`.

A **target index** is an index `i` such that `nums[i] == target`.

Return _a list of the target indices of_ `nums` after _sorting_`nums` _in**non-decreasing** order_. If there are no target indices, return _an**empty** list_. The returned list must be sorted in **increasing** order.

**Example 1:**
    
    
    **Input:** nums = [1,2,5,2,3], target = 2
    **Output:** [1,2]
    **Explanation:** After sorting, nums is [1,_**2**_ ,_**2**_ ,3,5].
    The indices where nums[i] == 2 are 1 and 2.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,5,2,3], target = 3
    **Output:** [3]
    **Explanation:** After sorting, nums is [1,2,2,_**3**_ ,5].
    The index where nums[i] == 3 is 3.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,5,2,3], target = 5
    **Output:** [4]
    **Explanation:** After sorting, nums is [1,2,2,3,_**5**_].
    The index where nums[i] == 5 is 4.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i], target <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2089_FindTargetIndicesAfterSortingArray_Approach1.java`](./Solution2089_FindTargetIndicesAfterSortingArray_Approach1.java)

```java
import java.util.*;

public class Solution2089_FindTargetIndicesAfterSortingArray_Approach1 {

    public List<Integer> targetIndices(int[] nums, int target) {
        int n = nums.length;
        Arrays.sort(nums);
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (nums[i] == target) {
                res.add(i);
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2089_FindTargetIndicesAfterSortingArray_Approach2.java`](./Solution2089_FindTargetIndicesAfterSortingArray_Approach2.java)

```java
import java.util.*;

public class Solution2089_FindTargetIndicesAfterSortingArray_Approach2 {

    public List<Integer> targetIndices(int[] nums, int target) {
        int cnt1 = 0; // Number of elements less than target
        int cnt2 = 0; // Number of elements equal to target

        for (int num : nums) {
            if (num < target) {
                cnt1++;
            } else if (num == target) {
                cnt2++;
            }
        }

        List<Integer> res = new ArrayList<>();
        for (int i = cnt1; i < cnt1 + cnt2; i++) {
            res.add(i);
        }
        return res;
    }
}
```

### 💡 Approach 3: ✅ Bisect Without Sorting | Count < and <= | O(n) Explained | 1 Line — [`Solution2089_FindTargetIndicesAfterSortingArray_Approach3.java`](./Solution2089_FindTargetIndicesAfterSortingArray_Approach3.java)

#### 📝 Explanation

**Intuition**

**After sorting, the targets form one block.** Smaller values come first, then every copy of , then the larger values. So the answer is the range from the first copy to the last one, which is exactly what  finds:

**Bisect is just counting.** In a sorted array,  stops right after the values , so it equals how many values are smaller than .  stops right after the values , so it equals how many values are at most . A count doesn't depend on the order, so the sort can go.

Example:
- values : just , so
- values : , so
- answer:  ✅ (sorted: )

**Approach: Count < and <= | O(n)**

1.  is the number of values .
2.  is the number of values .
3. Return . If  is missing,  and the list is empty.

**Complexity:** $O(n)$ time and $O(1)$ extra space besides the answer.

**Bonus: One Line**

_Explanation source: [original post](https://leetcode.com/problems/find-target-indices-after-sorting-array/solutions/8578835/)_

```java
import java.util.*;

public class Solution2089_FindTargetIndicesAfterSortingArray_Approach3 {
    public List<Integer> targetIndices(int[] nums, int target) {
        int left = (int) Arrays.stream(nums).filter(x -> x < target).count();  // bisect_left: the values that come before the targets
        int right = (int) Arrays.stream(nums).filter(x -> x <= target).count();  // bisect_right: the values up to the last target
        return IntStream.range(left, right).boxed().toList();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2089_FindTargetIndicesAfterSortingArray_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2089_find_target_indices_after_sorting_array/java/Solution2089_FindTargetIndicesAfterSortingArray_Approach1Test.java)
- [`Solution2089_FindTargetIndicesAfterSortingArray_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2089_find_target_indices_after_sorting_array/java/Solution2089_FindTargetIndicesAfterSortingArray_Approach2Test.java)
- [`Solution2089_FindTargetIndicesAfterSortingArray_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2089_find_target_indices_after_sorting_array/java/Solution2089_FindTargetIndicesAfterSortingArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

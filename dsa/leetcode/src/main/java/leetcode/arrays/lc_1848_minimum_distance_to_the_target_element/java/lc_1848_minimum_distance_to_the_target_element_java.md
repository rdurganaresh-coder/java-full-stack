<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1848 — Minimum Distance to the Target Element

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1848** | 🟢 Easy | Array | [`Solution1848_MinimumDistanceToTheTargetElement_Approach1.java`](./Solution1848_MinimumDistanceToTheTargetElement_Approach1.java) · [`Solution1848_MinimumDistanceToTheTargetElement_Approach2.java`](./Solution1848_MinimumDistanceToTheTargetElement_Approach2.java) · [`Solution1848_MinimumDistanceToTheTargetElement_Approach3.java`](./Solution1848_MinimumDistanceToTheTargetElement_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-distance-to-the-target-element/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` **(0-indexed)** and two integers `target` and `start`, find an index `i` such that `nums[i] == target` and `abs(i - start)` is **minimized**. Note that `abs(x)` is the absolute value of `x`.

Return `abs(i - start)`.

It is **guaranteed** that `target` exists in `nums`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5], target = 5, start = 3
    **Output:** 1
    **Explanation:** nums[4] = 5 is the only value equal to target, so the answer is abs(4 - 3) = 1.
    

**Example 2:**
    
    
    **Input:** nums = [1], target = 1, start = 0
    **Output:** 0
    **Explanation:** nums[0] = 1 is the only value equal to target, so the answer is abs(0 - 0) = 0.
    

**Example 3:**
    
    
    **Input:** nums = [1,1,1,1,1,1,1,1,1,1], target = 1, start = 0
    **Output:** 0
    **Explanation:** Every value of nums is 1, but nums[0] minimizes abs(i - start), which is abs(0 - 0) = 0.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 10^4`
  * `0 <= start < nums.length`
  * `target` is in `nums`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1848_MinimumDistanceToTheTargetElement_Approach1.java`](./Solution1848_MinimumDistanceToTheTargetElement_Approach1.java)

```java
import java.util.*;

public class Solution1848_MinimumDistanceToTheTargetElement_Approach1 {

    public int getMinDistance(int[] nums, int target, int start) {
        int res = nums.length;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                res = Math.min(res, Math.abs(i - start));
            }
        }
        return res;
    }
}
```

### 💡 Approach 2:   ✅ Easy to Understand Java Solution - Detailed Explanation !!!! 🧠 — [`Solution1848_MinimumDistanceToTheTargetElement_Approach2.java`](./Solution1848_MinimumDistanceToTheTargetElement_Approach2.java)

#### 📝 Explanation

**Intuition**

We need to find an index `i` such that:
- `nums[i] == target`
- Distance `|i - start|` is minimized

So, we search for the **closest occurrence of target** from the given `start` index.

---

**Approach 1 (Direct Solution)**

1. Initialize `min` with a large value.
2. Traverse the entire array:
   - If `nums[i] == target`:
     - Compute `|start - i|`
     - Update minimum distance
3. Return the minimum distance.

---

**Complexity**

**Time Complexity:**  `O(n)`
**Space Complexity:**  `O(1)`

---

**Approach 2 (According to Hint)**

1. Initialize `min` with a large value.
2. Traverse from `start → end`:
   - If `nums[i] == target`, update minimum distance.
3. Traverse from `start → beginning`:
   - If `nums[i] == target`, update minimum distance.
4. Return the minimum distance found.

---

**Complexity**

- **Time Complexity:**  `O(n)`
- **Space Complexity:**  `O(1)`

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-distance-to-the-target-element/solutions/7885690/)_

```java
import java.util.*;

public class Solution1848_MinimumDistanceToTheTargetElement_Approach2 {
    public int getMinDistance(int[] nums, int target, int start) {

        int min = Integer.MAX_VALUE;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                min = Math.min(min, Math.abs(start - i));
            }
        }

        return min;
    }
}
```

### 💡 Approach 3: two different approaches | video solution available — [`Solution1848_MinimumDistanceToTheTargetElement_Approach3.java`](./Solution1848_MinimumDistanceToTheTargetElement_Approach3.java)

#### 📝 Explanation

**Intuition**

***Approach 1: Scan whole array***
**Approach 2: move outward from start**

_Explanation source: [original post](https://leetcode.com/problems/minimum-distance-to-the-target-element/solutions/7884482/)_

```java
import java.util.*;

public class Solution1848_MinimumDistanceToTheTargetElement_Approach3 {
    public int getMinDistance(int[] nums, int target, int start) {

        int result = nums.length;

        for(int i = 0; i < nums.length; i++){
            if(nums[i] == target){
                result = Math.min(result, Math.abs(i - start));
            }
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1848_MinimumDistanceToTheTargetElement_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1848_minimum_distance_to_the_target_element/java/Solution1848_MinimumDistanceToTheTargetElement_Approach1Test.java)
- [`Solution1848_MinimumDistanceToTheTargetElement_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1848_minimum_distance_to_the_target_element/java/Solution1848_MinimumDistanceToTheTargetElement_Approach2Test.java)
- [`Solution1848_MinimumDistanceToTheTargetElement_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1848_minimum_distance_to_the_target_element/java/Solution1848_MinimumDistanceToTheTargetElement_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

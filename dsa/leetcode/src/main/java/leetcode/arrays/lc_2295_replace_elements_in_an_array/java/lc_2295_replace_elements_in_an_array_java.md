<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2295 — Replace Elements in an Array

### *Arrays, Hashing & Greedy · Array, Hash Table, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2295** | 🟡 Medium | Array, Hash Table, Simulation | [`Solution2295_ReplaceElementsInAnArray_Approach1.java`](./Solution2295_ReplaceElementsInAnArray_Approach1.java) · [`Solution2295_ReplaceElementsInAnArray_Approach2.java`](./Solution2295_ReplaceElementsInAnArray_Approach2.java) · [`Solution2295_ReplaceElementsInAnArray_Approach3.java`](./Solution2295_ReplaceElementsInAnArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/replace-elements-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `nums` that consists of `n` **distinct** positive integers. Apply `m` operations to this array, where in the `i^th` operation you replace the number `operations[i][0]` with `operations[i][1]`.

It is guaranteed that in the `i^th` operation:

  * `operations[i][0]` **exists** in `nums`.
  * `operations[i][1]` does **not** exist in `nums`.



Return _the array obtained after applying all the operations_.

**Example 1:**
    
    
    **Input:** nums = [1,2,4,6], operations = [[1,3],[4,7],[6,1]]
    **Output:** [3,2,7,1]
    **Explanation:** We perform the following operations on nums:
    - Replace the number 1 with 3. nums becomes [_**3**_ ,2,4,6].
    - Replace the number 4 with 7. nums becomes [3,2,_**7**_ ,6].
    - Replace the number 6 with 1. nums becomes [3,2,7,_**1**_].
    We return the final array [3,2,7,1].
    

**Example 2:**
    
    
    **Input:** nums = [1,2], operations = [[1,3],[2,1],[3,2]]
    **Output:** [2,1]
    **Explanation:** We perform the following operations to nums:
    - Replace the number 1 with 3. nums becomes [_**3**_ ,2].
    - Replace the number 2 with 1. nums becomes [3,_**1**_].
    - Replace the number 3 with 2. nums becomes [_**2**_ ,1].
    We return the array [2,1].
    

**Constraints:**

  * `n == nums.length`
  * `m == operations.length`
  * `1 <= n, m <= 10^5`
  * All the values of `nums` are **distinct**.
  * `operations[i].length == 2`
  * `1 <= nums[i], operations[i][0], operations[i][1] <= 10^6`
  * `operations[i][0]` will exist in `nums` when applying the `i^th` operation.
  * `operations[i][1]` will not exist in `nums` when applying the `i^th` operation.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2295_ReplaceElementsInAnArray_Approach1.java`](./Solution2295_ReplaceElementsInAnArray_Approach1.java)

```java
import java.util.*;

public class Solution2295_ReplaceElementsInAnArray_Approach1 {

    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer, Integer> pos = new HashMap<>();
        for (int i = 0; i < n; i++) {
            pos.put(nums[i], i);
        }

        for (int[] op : operations) {
            int x = op[0],
                y = op[1];
            int index = pos.get(x);
            nums[index] = y;
            pos.remove(x);
            pos.put(y, index);
        }

        return nums;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2295_ReplaceElementsInAnArray_Approach2.java`](./Solution2295_ReplaceElementsInAnArray_Approach2.java)

```java
import java.util.*;

public class Solution2295_ReplaceElementsInAnArray_Approach2 {

    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> trans = new HashMap<>();
        int m = operations.length;
        for (int i = m - 1; i >= 0; --i) {
            int x = operations[i][0],
                y = operations[i][1];
            trans.put(x, trans.containsKey(y) ? trans.get(y) : y);
        }

        for (int i = 0; i < nums.length; i++) {
            if (trans.containsKey(nums[i])) {
                nums[i] = trans.get(nums[i]);
            }
        }
        return nums;
    }
}
```

### 💡 Approach 3: ✅ Back from the Future | No Positions — [`Solution2295_ReplaceElementsInAnArray_Approach3.java`](./Solution2295_ReplaceElementsInAnArray_Approach3.java)

#### 📝 Explanation

**Follow One Number**

A replaced number stays at its place, only its value changes. So positions don't matter: for every number of  we only need to know what it finally becomes.

**What One Operation Tells Us**

An operation  says: from this moment  lives on as . So  ends as whatever  ends as.

**What do we need to use that?**
The end of . It is decided only by the operations that come after this one.

**So read those first.**
Go through the operations from the last to the first. When we reach , the end of  is already known, or nothing replaces it later and it stays .

**The answer.**
Every number of  is replaced with its final value. A number that no operation touches is not in  and stays as it is.

**Complexity**

$$O(n + m)$$ Time and $$O(m)$$ Space

_Explanation source: [original post](https://leetcode.com/problems/replace-elements-in-an-array/solutions/8641012/)_

```java
import java.util.*;

public class Solution2295_ReplaceElementsInAnArray_Approach3 {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> ends = new HashMap<>();
        for (int i = operations.length - 1; i >= 0; i--)
            ends.put(operations[i][0], ends.getOrDefault(operations[i][1], operations[i][1]));
        for (int i = 0; i < nums.length; i++)
            nums[i] = ends.getOrDefault(nums[i], nums[i]);
        return nums;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2295_ReplaceElementsInAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2295_replace_elements_in_an_array/java/Solution2295_ReplaceElementsInAnArray_Approach1Test.java)
- [`Solution2295_ReplaceElementsInAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2295_replace_elements_in_an_array/java/Solution2295_ReplaceElementsInAnArray_Approach2Test.java)
- [`Solution2295_ReplaceElementsInAnArray_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2295_replace_elements_in_an_array/java/Solution2295_ReplaceElementsInAnArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

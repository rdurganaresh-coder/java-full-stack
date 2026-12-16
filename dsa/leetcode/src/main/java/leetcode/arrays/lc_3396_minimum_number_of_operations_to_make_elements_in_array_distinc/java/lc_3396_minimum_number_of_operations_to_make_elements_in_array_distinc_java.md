<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3396 — Minimum Number of Operations to Make Elements in Array Distinct

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3396** | 🟢 Easy | Array, Hash Table | [`Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach1.java`](./Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach1.java) · [`Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach2.java`](./Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach2.java) · [`Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach3.java`](./Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-operations-to-make-elements-in-array-distinct/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. You need to ensure that the elements in the array are **distinct**. To achieve this, you can perform the following operation any number of times:

  * Remove 3 elements from the beginning of the array. If the array has fewer than 3 elements, remove all remaining elements.



**Note** that an empty array is considered to have distinct elements. Return the **minimum** number of operations needed to make the elements in the array distinct.

**Example 1:**

**Input:** nums = [1,2,3,4,2,3,3,5,7]

**Output:** 2

**Explanation:**

  * In the first operation, the first 3 elements are removed, resulting in the array `[4, 2, 3, 3, 5, 7]`.
  * In the second operation, the next 3 elements are removed, resulting in the array `[3, 5, 7]`, which has distinct elements.



Therefore, the answer is 2.

**Example 2:**

**Input:** nums = [4,5,6,4,4]

**Output:** 2

**Explanation:**

  * In the first operation, the first 3 elements are removed, resulting in the array `[4, 4]`.
  * In the second operation, all remaining elements are removed, resulting in an empty array.



Therefore, the answer is 2.

**Example 3:**

**Input:** nums = [6,7,8,9]

**Output:** 0

**Explanation:**

The array already contains distinct elements. Therefore, the answer is 0.

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach1.java`](./Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach1.java)

```java
import java.util.*;

public class Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach1 {

    public int minimumOperations(int[] nums) {
        int ans = 0;
        for (int i = 0; i < nums.length; i += 3, ans++) {
            if (checkUnique(nums, i)) {
                return ans;
            }
        }
        return ans;
    }

    private boolean checkUnique(int[] nums, int start) {
        HashSet<Integer> cnt = new HashSet<>();
        for (int i = start; i < nums.length; i++) {
            if (cnt.contains(nums[i])) {
                return false;
            }
            cnt.add(nums[i]);
        }
        return true;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach2.java`](./Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach2.java)

```java
import java.util.*;

public class Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach2 {

    public int minimumOperations(int[] nums) {
        boolean[] seen = new boolean[128];
        for (int i = nums.length - 1; i >= 0; i--) {
            if (seen[nums[i]]) {
                return i / 3 + 1;
            }
            seen[nums[i]] = true;
        }
        return 0;
    }
}
```

### 💡 Approach 3: Brute Force + Greedy |✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java — [`Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach3.java`](./Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach3.java)

#### 📝 Explanation

**🤔 Understanding the Question**

- You're given an array `nums` and in one operation you can **remove 3 elements from the beginning** of `nums`. Return the **minimum number of operations** needed to make the **elements in the array distinct.**
---
**💡 Approach 1 → Brute Force**

- The Brute Force method involves doing what is directly asked in the question so,
- In this approach we simulate the **removal of 3 elements** per operation and keep updating the frequency map `mpp` every time we do this.
- **Time Complexity :** Worst case can approach $$O(n^2)$$ due to redundant calls to `erase()` function for the vector and hashmap.
- **Space Complexity :** $$O(n)$$.

---
**🛠️ Implementation**

---
**🚀 Approach 2 → Greedy**

- In this approach we traverse in the array from its **back** and detect the **first point where a duplicate appears**.
- We then calculate the **minimal number of operations** of removal of 3 elements from the start that are needed to remove all elements up to that point.
- To calculate the **minimal number of operations** we use the formula `(i + 3) / 3`, the proof of which is given below.
- **Time Complexity :** $$O(n)$$.
- **Space Complexity :** $$O(101)$$.

---
**🔎 How did we come to the formula (i + 3) / 3**

- To remove 3 elements from the start we need 1 operation, for 6 elements we need 2 operations and so on...
- So in terms of index, at index `i = 2`, we need 1 operation, at index `i = 5`, we need 2 operations.
- Therefore we're computing the number of operations using `ceil((i + 1) / 3)`.
- Inorder to avoid floating point or decimal issues we can manually implement ceil using `ceil(a / b) = (a + b - 1) / b`
- And as we have `a = i + 1`, `b = 3` in our formula,
- We come to the **final formula** of **`(i + 3) / 3`**
- **Note →** All 3 formulas `ceil(double((i + 1) / 3))` or `(i + 3) / 3` or `(i / 3) + 1` work here.

---
**🚶‍♂️Example Walkthrough**

- **For Example →** For the array `nums = [1, 2, 3, 4, 2, 5]`,
- So as mentioned in the code let's start traversing from the back of the array,

<br>

<br>

<br>

<br>

- Now as we've hit a duplicate we **stop our iteration** at `i = 1`.
- The total operations required are `(i + 3) / 3` or `(1 + 3) / 3` = 1.
- And as you can observe yourself we only need one operation of deletions to **reach the first duplicate**, that is `2`.

---
**💻 Implementation**

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-operations-to-make-elements-in-array-distinct/solutions/6627114/)_

```java
import java.util.*;

public class Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach3 {
    public int minimumOperations(int[] nums) {
        int cnt = 0, temp;
        List<Integer> list = new ArrayList<>();
        for (int n : nums)
            list.add(n);
        while (true) {
            HashMap<Integer, Integer> mpp = new HashMap<>();
            temp = 0;
            for (int num : list)
                if (mpp.put(num, mpp.getOrDefault(num, 0) + 1) != null && mpp.get(num) == 2)
                    temp++;
            if (temp == 0)
                break;
            int removeCount = Math.min(3, list.size());
            for (int i = 0; i < removeCount; i++)
                list.remove(0);
            cnt++;
        }
        return cnt;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3396_minimum_number_of_operations_to_make_elements_in_array_distinc/java/Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach1Test.java)
- [`Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3396_minimum_number_of_operations_to_make_elements_in_array_distinc/java/Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach2Test.java)
- [`Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3396_minimum_number_of_operations_to_make_elements_in_array_distinc/java/Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

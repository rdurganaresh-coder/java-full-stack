<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2966 — Divide Array Into Arrays With Max Difference

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2966** | 🟡 Medium | Array, Greedy, Sorting | [`Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach1.java`](./Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach1.java) · [`Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach2.java`](./Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach2.java) · [`Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach3.java`](./Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach3.java) | [Open Problem](https://leetcode.com/problems/divide-array-into-arrays-with-max-difference/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of size `n` where `n` is a multiple of 3 and a positive integer `k`.

Divide the array `nums` into `n / 3` arrays of size **3** satisfying the following condition:

  * The difference between **any** two elements in one array is **less than or equal** to `k`.



Return a **2D** array containing the arrays. If it is impossible to satisfy the conditions, return an empty array. And if there are multiple answers, return **any** of them.

**Example 1:**

**Input:** nums = [1,3,4,8,7,9,3,5,1], k = 2

**Output:** [[1,1,3],[3,4,5],[7,8,9]]

**Explanation:**

The difference between any two elements in each array is less than or equal to 2.

**Example 2:**

**Input:** nums = [2,4,2,2,5,2], k = 2

**Output:** []

**Explanation:**

Different ways to divide `nums` into 2 arrays of size 3 are:

  * [[2,2,2],[2,4,5]] (and its permutations)
  * [[2,2,4],[2,2,5]] (and its permutations)



Because there are four 2s there will be an array with the elements 2 and 5 no matter how we divide it. since `5 - 2 = 3 > k`, the condition is not satisfied and so there is no valid division.

**Example 3:**

**Input:** nums = [4,2,9,8,2,12,7,12,10,5,8,5,5,7,9,2,5,11], k = 14

**Output:** [[2,2,2],[4,5,5],[5,5,7],[7,8,8],[9,9,10],[11,12,12]]

**Explanation:**

The difference between any two elements in each array is less than or equal to 14.

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^5`
  * `n `is a multiple of 3
  * `1 <= nums[i] <= 10^5`
  * `1 <= k <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach1.java`](./Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach1.java)

```java
import java.util.*;

public class Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach1 {
    public int[][] divideArray(int[] nums, int k) {
        Arrays.sort(nums);
        int[][] ans = new int[nums.length / 3][3];
        for (int i = 0; i < nums.length; i += 3) {
            if (nums[i + 2] - nums[i] > k) {
                return new int[0][0];
            }
            ans[i / 3] = new int[]{nums[i], nums[i + 1], nums[i + 2]};
        }
        return ans;
    }
}
```

### 💡 Approach 2: Very Very Easy with a Little bit Comedic Example Scenario || additional diagram/illustration  — [`Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach2.java`](./Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach2.java)

#### 📝 Explanation

**Video Explanation**

**Thinking Analogy**

So We had given an array which we have to break and create new array's each of size 3,
They Allowed we can take any element, okay !!

Now lets take an example, `arr[] = {1,6,5,4,3,2,7,9,8}`

Now think of them as **heights of your junior classmates**, Your teacher gave you a task to create a group of 3 people such that no student bully each other.
If any bullying is done You lose some grade points 😅

💀**Bully Condition** : if height difference between any two student in a group is greater than k

So You will be like okay, i will try to put similar or close height students together to put stop to bullying,

1. You sort the students according to height, so that you can do quick evaluation
2. Now check if any group have possibilities of bullying
-> check `biggest height - smallest height` in a group of 3

> You are done for if you find any bullying

**Lecture Notes & Observation**

> This notes are hand prepared, They are long but ensures you grasp the concept and approach to solve this problem
This Might have illustration, dry run, concept approaches, etc...

Question Understanding and Briefing
<details>
<summary>Click to View</summary>

</details>

>

**Observation - 01** : Why Sorting came up ?
<details>
<summary>Click to View</summary>

</details>

>

**Observation - 02** : How to check difference [ $$condition$$ $$optimization$$ ]
<details>
<summary>Click to View</summary>

</details>

**Complexity**

- Time complexity: `O( N * log(N) )`
- Space complexity: `O( 1 )`

_Explanation source: [original post](https://leetcode.com/problems/divide-array-into-arrays-with-max-difference/solutions/6855832/)_

```java
import java.util.*;

public class Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach2 {
    public List<List<Integer>> divideArray(int[] nums, int k) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < nums.length; i += 3) {
            if ( nums[i + 2] - nums[i] > k) {
                return new ArrayList<>();
            }
            ans.add(Arrays.asList(nums[i], nums[i + 1], nums[i + 2]));
        }

        return ans;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach3.java`](./Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach3.java)

#### 📝 Explanation

---

**✅ Intuition**

The problem asks us to divide the array into groups of **three elements** such that the **maximum difference within any group is ≤ k**.
The first thought is to **sort the array**, then greedily check if every **consecutive triplet** satisfies the condition.

---

**✅ Approach**

1. **Sort the input array**.
2. Traverse the array in steps of 3:

   * Check whether `nums[i + 2] - nums[i] <= k` (which ensures the max difference in the triplet is within `k`).
   * If valid, add `[nums[i], nums[i+1], nums[i+2]]` to the result.
   * Otherwise, return `[]` (as we cannot form a valid group).
3. After all groups are formed, return the final list.

---

**✅ Complexity**

* **Time complexity:** $O(n \log n)$
  Due to sorting.
* **Space complexity:** $O(n)$
  For storing the result groups.
  ----

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/divide-array-into-arrays-with-max-difference/solutions/6856553/)_

```java
import java.util.*;

public class Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach3 {
    public List<List<Integer>> divideArray(int[] nums, int k) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();

        for (int i = 0; i < nums.length; i += 3) {
            if (i + 2 >= nums.length || nums[i + 2] - nums[i] > k) return new ArrayList<>();
            res.add(Arrays.asList(nums[i], nums[i + 1], nums[i + 2]));
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2966_divide_array_into_arrays_with_max_difference/java/Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach1Test.java)
- [`Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2966_divide_array_into_arrays_with_max_difference/java/Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach2Test.java)
- [`Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2966_divide_array_into_arrays_with_max_difference/java/Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

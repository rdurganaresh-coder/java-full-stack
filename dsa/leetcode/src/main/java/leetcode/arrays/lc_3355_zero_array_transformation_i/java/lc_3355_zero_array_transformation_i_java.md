<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3355 — Zero Array Transformation I

### *Arrays, Hashing & Greedy · Array, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3355** | 🟡 Medium | Array, Prefix Sum | [`Solution3355_ZeroArrayTransformationI_Approach1.java`](./Solution3355_ZeroArrayTransformationI_Approach1.java) · [`Solution3355_ZeroArrayTransformationI_Approach2.java`](./Solution3355_ZeroArrayTransformationI_Approach2.java) · [`Solution3355_ZeroArrayTransformationI_Approach3.java`](./Solution3355_ZeroArrayTransformationI_Approach3.java) | [Open Problem](https://leetcode.com/problems/zero-array-transformation-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of length `n` and a 2D array `queries`, where `queries[i] = [l_i, r_i]`.

For each `queries[i]`:

  * Select a subset of indices within the range `[l_i, r_i]` in `nums`.
  * Decrement the values at the selected indices by 1.



A **Zero Array** is an array where all elements are equal to 0.

Return `true` if it is _possible_ to transform `nums` into a **Zero Array** after processing all the queries sequentially, otherwise return `false`.

**Example 1:**

**Input:** nums = [1,0,1], queries = [[0,2]]

**Output:** true

**Explanation:**

  * **For i = 0:**
    * Select the subset of indices as `[0, 2]` and decrement the values at these indices by 1.
    * The array will become `[0, 0, 0]`, which is a Zero Array.



**Example 2:**

**Input:** nums = [4,3,2,1], queries = [[1,3],[0,2]]

**Output:** false

**Explanation:**

  * **For i = 0:**
    * Select the subset of indices as `[1, 2, 3]` and decrement the values at these indices by 1.
    * The array will become `[4, 2, 1, 0]`.
  * **For i = 1:**
    * Select the subset of indices as `[0, 1, 2]` and decrement the values at these indices by 1.
    * The array will become `[3, 1, 0, 0]`, which is not a Zero Array.



**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`
  * `1 <= queries.length <= 10^5`
  * `queries[i].length == 2`
  * `0 <= l_i <= r_i < nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3355_ZeroArrayTransformationI_Approach1.java`](./Solution3355_ZeroArrayTransformationI_Approach1.java)

```java
import java.util.*;

public class Solution3355_ZeroArrayTransformationI_Approach1 {

    public boolean isZeroArray(int[] nums, int[][] queries) {
        int[] deltaArray = new int[nums.length + 1];
        for (int[] query : queries) {
            int left = query[0];
            int right = query[1];
            deltaArray[left] += 1;
            deltaArray[right + 1] -= 1;
        }
        int[] operationCounts = new int[deltaArray.length];
        int currentOperations = 0;
        for (int i = 0; i < deltaArray.length; i++) {
            currentOperations += deltaArray[i];
            operationCounts[i] = currentOperations;
        }
        for (int i = 0; i < nums.length; i++) {
            if (operationCounts[i] < nums[i]) {
                return false;
            }
        }
        return true;
    }
}
```

### 💡 Approach 2: Difference Array |✅With Images |🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution3355_ZeroArrayTransformationI_Approach2.java`](./Solution3355_ZeroArrayTransformationI_Approach2.java)

#### 📝 Explanation

**🤔 Understanding The Problem**

- We're given an array `nums` and some `queries`
- For each query :
    - We've two numbers `l` & `r`
    - We can decrement the value of any set of numbers in the range `[l, r]` by 1
- We need to check if we can convert all the numbers of the `nums` array into 0.
- **For example :** for `nums = [1,0,1]`, `queries = [[0,2]]`
- Here is how our setup looks like for the query

- So on executing the first query :

- As we can see that on deducing the numbers within the query, we could turn the entire `nums` array into 0's, therefore its true.
---
**🐢 Using Brute Force [TLE]**

- We simply walk through all the queries one by one and check whether the number is `> 0`
- If yes then we decrement it and try to form a zero array.
- After performing all the queries, we check for the array being a zero array.
---
**🛠️ Brute Force Implementation**

---
**🚀 Using Difference Array**

- Here while traversing the queries, we only operate over the ranges `l` and `r` instead of walking through that entire query.
- We initialize a difference array `diff` and use it to track the `start` and `end` of queries.
- That is, we use the queries only to update `diff[l]` and `diff[r + 1]` values to check whether the array can be transformed into a **zero array** instead of checking for all numbers in `[l, r]`
- This is how this looks like :

- Instead of checking for all the numbers in the queries, we simply here incremented the numbers at index `l` and `r + 1` in `diff`.
---
**🧐 Why r + 1 and not r?**

- As the **ranges are inclusive**, `r` is actually included in the range of numbers where we can perform operations.
- So to mark off the end of our range or the number from which onwards we can not make operation under the current query, we increment the number after `r`, that is, `r + 1`.
---
- After performing all such queries we traverse over the `diff` array & maintain a **running sum** of `diff` known as `cnt`.
- This running sum of `cnt` tells us at index `i`, how many total decrements we can apply to `nums[i]`
- So now the situation we're in for both the arrays is that
    - `nums[i]` **:** Decrements we **need to make** inorder to **turn this element 0**.
    - `cnt` **:** Decrements we **can make** on element at index `i`
- So if at any index, decrements **we need to make** are **more than** decrements we **can make**.

- Then we simply return false as the number cannot be converted to 0.
- So `cnt` checks whether there exists an element with `value != 0` in the array while we're traversing through it.
---
**🚶‍♂️ Example Walkthrough**

- For `nums = [4,3,2,1]`, `queries = [[1,3],[0,2]]`
- Here is how our setup initially looks like :

- For first query : `l = 1` & `r = 3`,
- Here as `r + 1` is out of bounds, we do not increment it

- For second query : `l = 0` & `r = 2`,

- Now as we're done with all queries, we start traversing with our running sum.

---
**💻 Difference Array Implementation**

---
**📝 Some Other Difference Array Practice Problems**

- Problems like these in some cases can also be solved using prefix sum. Here are some more to try :
**Leetcode**

- [1674. Minimum Moves to Make Array Complementary](https://leetcode.com/problems/minimum-moves-to-make-array-complementary/description/)
- [3015. Count the Number of Houses at a Certain Distance I](https://leetcode.com/problems/count-the-number-of-houses-at-a-certain-distance-i/)
- [2528. Maximize the Minimum Powered City](https://leetcode.com/problems/maximize-the-minimum-powered-city/description/)
**External Sources**

- [Cses - Range Update Queries](https://cses.fi/problemset/task/1651)
- [USACO - Haybale Stacking](https://usaco.org/index.php?page=viewproblem2&cpid=104)
- [USACO - Painting the Barn](https://usaco.org/index.php?page=viewproblem2&cpid=919)
- [Codeforces - Black & White Stripes](https://codeforces.com/problemset/problem/1690/D)
---

_Explanation source: [original post](https://leetcode.com/problems/zero-array-transformation-i/solutions/6761307/)_

```java
import java.util.*;

public class Solution3355_ZeroArrayTransformationI_Approach2 {
    public boolean isZeroArray(int[] nums, int[][] queries) {
        for (int i = 0; i < queries.length; i++) {
            for (int j = queries[i][0]; j <= queries[i][1]; j++) {
                if (nums[j] > 0) {
                    nums[j]--;
                }
            }
        }

        for (int x : nums) {
            if (x != 0) {
                return false;
            }
        }
        return true;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution3355_ZeroArrayTransformationI_Approach3.java`](./Solution3355_ZeroArrayTransformationI_Approach3.java)

#### 📝 Explanation

---

________

**PART:2-------->>>>>>>>>>>>>>>>>>>>>>>>**

https://leetcode.com/problems/zero-array-transformation-ii/solutions/6531593/beats-super-easy-beginners-java-c-c-python-javascript-dart/

---

**🧠 **Intuition**

To transform the array `nums` into all zeroes using a set of range increment operations, we can think in reverse: instead of applying increments, we compute how many times each index was incremented and see if those increments are enough to reduce each number in `nums` to 0.

---

**🧭 **Approach**

1. Use a **difference array** (`delta`) to efficiently apply all the range increment operations:

   * For a range `[l, r]`, increment `delta[l]` and decrement `delta[r + 1]` to mark the start and end.
2. Convert the difference array into the actual **prefix sum array** (`newDelta`) representing how many times each index is incremented.
3. Subtract the accumulated increments from the original values in `nums`, and clip the result at 0 using `max(0, value)`.
4. If any value in the transformed array is **non-zero**, return `false`; otherwise, return `true`.

---

**⏱️ **Complexity**

* **Time Complexity:**
  $O(n + q)$

  * Where `n` is the length of `nums`, and `q` is the number of queries.
  * We make one pass to apply all queries, one pass to compute prefix sums, and one pass to validate the final array.

* **Space Complexity:**
  $O(n)$

  * We use additional arrays of size `n` or `n + 1` (`delta`, `newDelta`, and `transformedNums`).

---

**✅ **Code**

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/zero-array-transformation-i/solutions/6761821/)_

```java
import java.util.*;

public class Solution3355_ZeroArrayTransformationI_Approach3 {
    public boolean isZeroArray(int[] nums, List<List<Integer>> queries) {
        int n = nums.length;
        int[] delta = new int[n + 1];

        // Apply range increments using difference array
        for (List<Integer> q : queries) {
            int l = q.get(0);
            int r = q.get(1);
            delta[l]++;
            if (r + 1 < n) delta[r + 1]--;
        }

        // Build prefix sum array to get final increment count at each index
        int[] newDelta = new int[n];
        newDelta[0] = delta[0];
        for (int i = 1; i < n; i++) {
            newDelta[i] = newDelta[i - 1] + delta[i];
        }

        // Apply the reverse transformation
        for (int i = 0; i < n; i++) {
            int reduced = nums[i] - newDelta[i];
            if (reduced > 0) return false;
        }

        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3355_ZeroArrayTransformationI_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3355_zero_array_transformation_i/java/Solution3355_ZeroArrayTransformationI_Approach1Test.java)
- [`Solution3355_ZeroArrayTransformationI_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3355_zero_array_transformation_i/java/Solution3355_ZeroArrayTransformationI_Approach2Test.java)
- [`Solution3355_ZeroArrayTransformationI_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3355_zero_array_transformation_i/java/Solution3355_ZeroArrayTransformationI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

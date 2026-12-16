<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1385 — Find the Distance Value Between Two Arrays

### *Binary Search · Array, Two Pointers, Binary Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1385** | 🟢 Easy | Array, Two Pointers, Binary Search, Sorting | [`Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach1.java`](./Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach1.java) · [`Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach2.java`](./Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach2.java) · [`Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach3.java`](./Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-distance-value-between-two-arrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integer arrays `arr1` and `arr2`, and an integer `d`.

An element `arr1[i]` is called **far** when every element `arr2[j]` satisfies `|arr1[i] - arr2[j]| > d`. In other words, no element of `arr2` lies within distance `d` of it.

Return the **distance** value, which is the number of **far** elements in `arr1`.

**Example 1:**

**Input:** arr1 = [4,5,8], arr2 = [10,9,1,8], d = 2

**Output:** 2

**Explanation:**

  * 4 is far. Its nearest value in `arr2` is 1, and `|4 - 1| = 3`, which is greater than `d = 2`.
  * 5 is far. Its nearest value in `arr2` is 8, and `|5 - 8| = 3`, which is greater than `d = 2`.
  * 8 is not far, because `|8 - 8| = 0` is at most `d = 2`.
  * Two elements are far, so the distance value is 2.



**Example 2:**

**Input:** arr1 = [1,4,2,3], arr2 = [-4,-3,6,10,20,30], d = 3

**Output:** 2

**Explanation:**

  * 1 is far. Its nearest value in `arr2` is -3, and `|1 - (-3)| = 4`, which is greater than `d = 3`.
  * 2 is far. Its nearest value in `arr2` is 6, and `|2 - 6| = 4`, which is greater than `d = 3`.
  * 4 is not far, because `|4 - 6| = 2` is at most `d = 3`.
  * 3 is not far, because `|3 - 6| = 3` is at most `d = 3`.
  * Two elements are far, so the distance value is 2.



**Example 3:**

**Input:** arr1 = [2,1,100,3], arr2 = [-5,-2,10,-3,7], d = 6

**Output:** 1

**Explanation:**

  * 100 is far. Its nearest value in `arr2` is 10, and `|100 - 10| = 90`, which is greater than `d = 6`.
  * 2 is not far, because `|2 - (-2)| = 4` is at most `d = 6`.
  * 1 is not far, because `|1 - (-2)| = 3` is at most `d = 6`.
  * 3 is not far, because `|3 - 7| = 4` is at most `d = 6`.
  * One element is far, so the distance value is 1.



**Constraints:**

  * `1 <= arr1.length, arr2.length <= 500`
  * `-1000 <= arr1[i], arr2[j] <= 1000`
  * `0 <= d <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach1.java`](./Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach1.java)

```java
import java.util.*;

public class Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach1 {

    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        int cnt = 0;
        for (int x : arr1) {
            boolean ok = true;
            for (int y : arr2) {
                ok &= Math.abs(x - y) > d;
            }
            cnt += ok ? 1 : 0;
        }
        return cnt;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach2.java`](./Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach2.java)

```java
import java.util.*;

public class Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach2 {

    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        Arrays.sort(arr2);
        int cnt = 0;
        for (int x : arr1) {
            int p = binarySearch(arr2, x);
            boolean ok = true;
            if (p < arr2.length) {
                ok &= arr2[p] - x > d;
            }
            if (p - 1 >= 0 && p - 1 <= arr2.length) {
                ok &= x - arr2[p - 1] > d;
            }
            cnt += ok ? 1 : 0;
        }
        return cnt;
    }

    public int binarySearch(int[] arr, int target) {
        int low = 0,
            high = arr.length - 1;
        if (arr[high] < target) {
            return high + 1;
        }
        while (low < high) {
            int mid = (high - low) / 2 + low;
            if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }
}
```

### 💡 Approach 3: ✅ Beats 99% 🚀 | Check Every Pair, Stop at the First Close Value 🔥 | Java, C++, Python, JS — [`Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach3.java`](./Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
An element of `arr1` counts only if no value in `arr2` is within distance `d` of it. The constraints are small (both arrays have at most 500 elements), so there is no need to sort or search. Just check `each element against every value in arr2 and stop at the first one that is too close`.
**Approach**

<!-- Describe your approach to solving the problem. -->
This is a brute force solution using nested iteration with early exit.

- Keep a counter c for valid elements of `arr1`.
- For each n in arr1, call a helper `isValid(n, arr2, d)`.
- The helper scans arr2. If any `|e - n| <= d`, it returns `false` immediately, since one close value is enough to reject` n`.
- If the scan finishes with no close value, it `returns true` and `c is incremented`.
- Edge cases need no special handling. The distance uses `<= because the problem rejects a distance equal to d, and negative values are handled by Math.abs`.
- ### Example Dry Run

| Input | Expected Output |
|:---:|:---:|
| $arr1 = [4,5,8]$, $arr2 = [10,9,1,8]$, $d = 2$ | $2$ |

| $n$ | Values checked in $arr2$ ($e$) | Distances $\lvert e - n \rvert$ | Stops early? | Valid? | $c$ |
|:---:|:---:|:---:|:---:|:---:|:---:|
| $4$ | $10, 9, 1, 8$ | $6, 5, 3, 4$ | No (all $> 2$) | Yes | $1$ |
| $5$ | $10, 9, 1, 8$ | $5, 4, 4, 3$ | No (all $> 2$) | Yes | $2$ |
| $8$ | $10$ | $2$ | Yes ($2 \le 2$) | No | $2$ |

| Final count $c$ | Answer |
|:---:|:---:|
| $2$ | $\boldsymbol{2}$ |
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(n .m )
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(1)

_Explanation source: [original post](https://leetcode.com/problems/find-the-distance-value-between-two-arrays/solutions/8602139/)_

```java
import java.util.*;

public class Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach3 {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
           int c = 0;
        for(int n : arr1){
            if(isValid(n, arr2, d)) c++;
        }
        return c;
    }
    boolean isValid(int n, int[] arr, int d){
        for(int e : arr){
            if(Math.abs(e - n) <= d) return false;
        }
        return true;

    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1385_find_the_distance_value_between_two_arrays/java/Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach1Test.java)
- [`Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1385_find_the_distance_value_between_two_arrays/java/Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach2Test.java)
- [`Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1385_find_the_distance_value_between_two_arrays/java/Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1674 — Minimum Moves to Make Array Complementary

### *Arrays, Hashing & Greedy · Array, Hash Table, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1674** | 🟡 Medium | Array, Hash Table, Prefix Sum | [`Solution1674_MinimumMovesToMakeArrayComplementary_Approach1.java`](./Solution1674_MinimumMovesToMakeArrayComplementary_Approach1.java) · [`Solution1674_MinimumMovesToMakeArrayComplementary_Approach2.java`](./Solution1674_MinimumMovesToMakeArrayComplementary_Approach2.java) · [`Solution1674_MinimumMovesToMakeArrayComplementary_Approach3.java`](./Solution1674_MinimumMovesToMakeArrayComplementary_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-moves-to-make-array-complementary/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of **even** length `n` and an integer `limit`. In one move, you can replace any integer from `nums` with another integer between `1` and `limit`, inclusive.

The array `nums` is **complementary** if for all indices `i` (**0-indexed**), `nums[i] + nums[n - 1 - i]` equals the same number. For example, the array `[1,2,3,4]` is complementary because for all indices `i`, `nums[i] + nums[n - 1 - i] = 5`.

Return the _**minimum** number of moves required to make _`nums` _**complementary**_.

**Example 1:**
    
    
    **Input:** nums = [1,2,4,3], limit = 4
    **Output:** 1
    **Explanation:** In 1 move, you can change nums to [1,2,_2_ ,3] (underlined elements are changed).
    nums[0] + nums[3] = 1 + 3 = 4.
    nums[1] + nums[2] = 2 + 2 = 4.
    nums[2] + nums[1] = 2 + 2 = 4.
    nums[3] + nums[0] = 3 + 1 = 4.
    Therefore, nums[i] + nums[n-1-i] = 4 for every i, so nums is complementary.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,2,1], limit = 2
    **Output:** 2
    **Explanation:** In 2 moves, you can change nums to [_2_ ,2,2,_2_]. You cannot change any number to 3 since 3 > limit.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,1,2], limit = 2
    **Output:** 0
    **Explanation:** nums is already complementary.
    

**Constraints:**

  * `n == nums.length`
  * `2 <= n <= 10^5`
  * `1 <= nums[i] <= limit <= 10^5`
  * `n` is even.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1674_MinimumMovesToMakeArrayComplementary_Approach1.java`](./Solution1674_MinimumMovesToMakeArrayComplementary_Approach1.java)

```java
import java.util.*;

public class Solution1674_MinimumMovesToMakeArrayComplementary_Approach1 {

    public int minMoves(int[] nums, int limit) {
        int n = nums.length;
        int[] diff = new int[2 * limit + 2];

        for (int i = 0; i < n / 2; i++) {
            int a = Math.min(nums[i], nums[n - 1 - i]);
            int b = Math.max(nums[i], nums[n - 1 - i]);

            diff[2] += 2;
            diff[a + 1] -= 1;
            diff[a + b] -= 1;
            diff[a + b + 1] += 1;
            diff[b + limit + 1] += 1;
        }

        int minOps = n;
        int currentOps = 0;

        for (int c = 2; c <= 2 * limit; c++) {
            currentOps += diff[c];
            minOps = Math.min(minOps, currentOps);
        }

        return minOps;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1674_MinimumMovesToMakeArrayComplementary_Approach2.java`](./Solution1674_MinimumMovesToMakeArrayComplementary_Approach2.java)

```java
import java.util.*;

public class Solution1674_MinimumMovesToMakeArrayComplementary_Approach2 {

    public int minMoves(int[] nums, int limit) {
        int n = nums.length;
        Map<Integer, Integer> sumCount = new HashMap<>();
        int[] minArr = new int[n / 2];
        int[] maxArr = new int[n / 2];

        for (int i = 0; i < n / 2; i++) {
            int a = Math.min(nums[i], nums[n - 1 - i]);
            int b = Math.max(nums[i], nums[n - 1 - i]);

            sumCount.merge(a + b, 1, Integer::sum);
            minArr[i] = a;
            maxArr[i] = b;
        }

        Arrays.sort(minArr);
        Arrays.sort(maxArr);

        int minOps = n;

        for (int c = 2; c <= 2 * limit; c++) {
            int addLeft = n / 2 - lowerBound(minArr, c);
            int addRight = lowerBound(maxArr, c - limit);

            int currentOps =
                n / 2 + addLeft + addRight - sumCount.getOrDefault(c, 0);
            minOps = Math.min(minOps, currentOps);
        }

        return minOps;
    }

    private int lowerBound(int[] arr, int target) {
        int left = 0;
        int right = arr.length;
        while (left < right) {
            int mid = (left + right) >>> 1;
            if (arr[mid] >= target) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}
```

### 💡 Approach 3: difference array + prefix sum | video solution available — [`Solution1674_MinimumMovesToMakeArrayComplementary_Approach3.java`](./Solution1674_MinimumMovesToMakeArrayComplementary_Approach3.java)

#### 📝 Explanation

**Intuition**

steps:
1. for every pair (a,b) we have three possibilities of a target
2. target range: [2, 2*limit]
3. case 1: 0 moves
target = a+b , then no change is required
4. case 2: 1 move
targets in range [1+ min(a,b), limit + max(a,b)] can be reached in 1 move either by changing a or b
5. case 3: 2 moves
rest of all the targets require 2 moves
6. for every pair,
- all sums initially require 2 moves
- one continuous range improves to 1 move
- one exact sum improves further to 0 moves
7. so to update these range efficiently we use difference array
8. then apply prefix sum on the difference array that will give us the total number of moves for each target sum
9. we take the minimum move as the answer.

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-make-array-complementary/solutions/8206912/)_

```java
import java.util.*;

public class Solution1674_MinimumMovesToMakeArrayComplementary_Approach3 {

    public int minMoves(int[] nums, int limit) {

        int n = nums.length;

        // difference array
        int[] diff = new int[2 * limit + 2];

        for (int i = 0; i < n / 2; i++) {

            int a = nums[i];
            int b = nums[n - 1 - i];

            int low = Math.min(a, b) + 1;
            int high = Math.max(a, b) + limit;

            int sum = a + b;

            // initially all sums need 2 moves
            diff[2] += 2;
            diff[2 * limit + 1] -= 2;

            // one move range
            diff[low] -= 1;
            diff[high + 1] += 1;

            // exact sum needs 0 move
            diff[sum] -= 1;
            diff[sum + 1] += 1;
        }

        int ans = Integer.MAX_VALUE;
        int moves = 0;

        // calculate prefix sum
        for (int target = 2; target <= 2 * limit; target++) {
            moves += diff[target];
            ans = Math.min(ans, moves);
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1674_MinimumMovesToMakeArrayComplementary_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1674_minimum_moves_to_make_array_complementary/java/Solution1674_MinimumMovesToMakeArrayComplementary_Approach1Test.java)
- [`Solution1674_MinimumMovesToMakeArrayComplementary_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1674_minimum_moves_to_make_array_complementary/java/Solution1674_MinimumMovesToMakeArrayComplementary_Approach2Test.java)
- [`Solution1674_MinimumMovesToMakeArrayComplementary_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1674_minimum_moves_to_make_array_complementary/java/Solution1674_MinimumMovesToMakeArrayComplementary_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

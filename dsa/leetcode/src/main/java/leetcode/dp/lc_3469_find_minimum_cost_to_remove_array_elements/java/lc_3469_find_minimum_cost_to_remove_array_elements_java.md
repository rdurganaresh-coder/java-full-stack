<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3469 — Find Minimum Cost to Remove Array Elements

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3469** | 🟡 Medium | Array, Dynamic Programming | [`Solution3469_FindMinimumCostToRemoveArrayElements_Approach1.java`](./Solution3469_FindMinimumCostToRemoveArrayElements_Approach1.java) · [`Solution3469_FindMinimumCostToRemoveArrayElements_Approach2.java`](./Solution3469_FindMinimumCostToRemoveArrayElements_Approach2.java) · [`Solution3469_FindMinimumCostToRemoveArrayElements_Approach3.java`](./Solution3469_FindMinimumCostToRemoveArrayElements_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-minimum-cost-to-remove-array-elements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. Your task is to remove **all elements** from the array by performing one of the following operations at each step until `nums` is empty:

  * Choose any two elements from the first three elements of `nums` and remove them. The cost of this operation is the **maximum** of the two elements removed.
  * If fewer than three elements remain in `nums`, remove all the remaining elements in a single operation. The cost of this operation is the **maximum** of the remaining elements.



Return the **minimum** cost required to remove all the elements.

**Example 1:**

**Input:** nums = [6,2,8,4]

**Output:** 12

**Explanation:**

Initially, `nums = [6, 2, 8, 4]`.

  * In the first operation, remove `nums[0] = 6` and `nums[2] = 8` with a cost of `max(6, 8) = 8`. Now, `nums = [2, 4]`.
  * In the second operation, remove the remaining elements with a cost of `max(2, 4) = 4`.



The cost to remove all elements is `8 + 4 = 12`. This is the minimum cost to remove all elements in `nums`. Hence, the output is 12.

**Example 2:**

**Input:** nums = [2,1,3,3]

**Output:** 5

**Explanation:**

Initially, `nums = [2, 1, 3, 3]`.

  * In the first operation, remove `nums[0] = 2` and `nums[1] = 1` with a cost of `max(2, 1) = 2`. Now, `nums = [3, 3]`.
  * In the second operation remove the remaining elements with a cost of `max(3, 3) = 3`.



The cost to remove all elements is `2 + 3 = 5`. This is the minimum cost to remove all elements in `nums`. Hence, the output is 5.

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: [C++ & Java & Python] || Simple Memoization — [`Solution3469_FindMinimumCostToRemoveArrayElements_Approach1.java`](./Solution3469_FindMinimumCostToRemoveArrayElements_Approach1.java)

#### 📝 Explanation

**Approach**

The problem requires us to remove all elements from the array while minimizing the total cost, where at each step, we can:

- Choose any two elements from the first three elements and remove them. The cost is the maximum of the two removed elements.
- If fewer than three elements remain, remove all remaining elements in one operation. The cost is the maximum of these remaining elements.
- The solution uses Dynamic Programming (DP) with Memoization to find the minimum cost.

**Understanding the Recursive Function**

**Parameters:**
- ext: The index of an element still in the array from a previous operation.
- ind: The current index from where we are considering elements to remove.
- nums: The input array.
- dp: Memoization table to store results and avoid redundant calculations.

**Base Case**

1. Only one element left `(ind == nums.size())`
    - We cannot perform any more two-element removals.
    - The only option is to remove the last remaining element with a cost of nums[ext].

2. Only two elements left `(ind == nums.size() - 1)`
    - We must remove both elements in one step.
    - The cost is the maximum of the two (max(nums[ext], nums[ind])).

**Recursive Transitions**

We have three choices to remove two elements from the first three available elements:

1. Choose nums[ind] and nums[ind+1]
    - Cost: `max(nums[ind], nums[ind+1])`
    - Continue from ind+2 while keeping ext unchanged.

2. Choose nums[ext] and nums[ind+1]
    - Cost: `max(nums[ext], nums[ind+1])`
    - Update ext to ind, meaning nums[ind] is now the element still in the array.

3. Choose nums[ext] and nums[ind]
    - Cost: `max(nums[ext], nums[ind])`
    - Update ext to ind+1.

Since we need the minimum total cost, we take:
`dp[ind][ext] = min({f, s, t});`

**Complexity**

- **Time complexity:** O(n^2)
- **Space complexity:** O(n^2)

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-cost-to-remove-array-elements/solutions/6482075/)_

```java
import java.util.*;

public class Solution3469_FindMinimumCostToRemoveArrayElements_Approach1 {
    public int cal(int ext, int ind, int[] nums, int[][] dp) {
        // Single element left
        if (ind == nums.length) return nums[ext];

        // 2 Elements left
        if (ind == nums.length - 1) return Math.max(nums[ext], nums[ind]);

        if (dp[ind][ext] != -1) return dp[ind][ext];

        // Trying all 3 cases of choosing 2 elements
        int f = Math.max(nums[ind], nums[ind + 1]) + cal(ext, ind + 2, nums, dp);
        int s = Math.max(nums[ext], nums[ind + 1]) + cal(ind, ind + 2, nums, dp);
        int t = Math.max(nums[ext], nums[ind]) + cal(ind + 1, ind + 2, nums, dp);

        // Returning min among the 3
        return dp[ind][ext] = Math.min(f, Math.min(s, t));
    }

    public int minCost(int[] nums) {
        int n = nums.length;

        // Memoization Table
        int[][] dp = new int[n + 1][n + 1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return cal(0, 1, nums, dp);
    }
}
```

### 💡 Approach 2: ⭐️Simple  DP Solution ✅ with Explanantion || Recursive DP || Cpp | Java | Python — [`Solution3469_FindMinimumCostToRemoveArrayElements_Approach2.java`](./Solution3469_FindMinimumCostToRemoveArrayElements_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
In one operation if there are more than 3 elements present in the vector, then we can select any 2 from the first 3 and remove them, so only 1 of it will be present after the operation. So we need to store this element's index because it will be one of the factor of our future choices as it still will be present among the first 3 elements.

So we have choices at every instance and we need to optimize it, so DP !!

**Approach**

<!-- Describe your approach to solving the problem. -->
In the memoization, we need to store the current index and previous left index i.e. $$p$$. So both range upto $$1000$$. So we can use 2D dp.

So regarding the choices please refer to the figure:

- **Here filled up boxes represent removed elements.**
$$p$$ -> previous left index
$$i$$ -> current index
$$i+1$$ will be the next elemnt of first 3 elements in vector.

So if we choose $${p,i}$$, then we increment our current cost by maximum of (v[p],v[i]) and add the further answer using recursion with memoization.

So total 3 cases will be there, and the updates of $$p,i$$ are described in the figure.

Also I did typecasting at several places, to avoid integer overflow as our maximum answer can range upto $$(1000)*(1e6)=1e9$$, so although I could have set my answer's upper limit to 1e9, but for avoiding any problem, I used $$long long$$ instead of $$int$$ and incremented the limit to $$1e11$$.
**Complexity**

- Time complexity:$$O(n^2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
As we are just filling the 2D dp, with maximum size of $$n*n$$, T.C. will be $$O(n^2)$$.
- Space complexity:$$O(n^2)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
We need space only for the dp table and it is of size $$n*n$$.

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-cost-to-remove-array-elements/solutions/6482257/)_

```java
import java.util.*;

public class Solution3469_FindMinimumCostToRemoveArrayElements_Approach2 {
    List<List<Long>> dp;

    long sol(int[] nums, long i, long p) {
        long n = nums.length;
        if (i >= n) {
            if (p < n && p >= 0)
                return nums[(int) p];
            return 0;
        }
        if (i == n - 1) {
            long maxi = nums[(int) i];
            if (p < n && p >= 0)
                maxi = Math.max(maxi, nums[(int) p]);
            return maxi;
        }
        if (dp.get((int) i).get((int) p) != -1)
            return dp.get((int) i).get((int) p);
        long ans = (long) 1e11;
        long j = i + 1;
        ans = Math.min(ans, Math.max(nums[(int) p], nums[(int) i]) + sol(nums, i + 2, i + 1));
        ans = Math.min(ans, Math.max(nums[(int) p], nums[(int) (i + 1)]) + sol(nums, i + 2, i));
        ans = Math.min(ans, Math.max(nums[(int) i], nums[(int) (i + 1)]) + sol(nums, i + 2, p));
        dp.get((int) i).set((int) p, ans);
        return ans;
    }

    public int minCost(int[] nums) {
        int n = nums.length;
        if (n < 3) {
            if (n == 1)
                return nums[n - 1];
            return Math.max(nums[0], nums[1]);
        }
        dp = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            List<Long> temp = new ArrayList<>(Collections.nCopies(n + 1, -1L));
            dp.add(temp);
        }
        long ans = (long) 1e11;
        ans = sol(nums, 1, 0);
        return (int) ans;
    }
}
```

### 💡 Approach 3: JAVA | MEMO | TABUL | SPACE OPTIMISED | 4codes — [`Solution3469_FindMinimumCostToRemoveArrayElements_Approach3.java`](./Solution3469_FindMinimumCostToRemoveArrayElements_Approach3.java)

#### 📝 Explanation

**Complexity**

- Time complexity:
$$O(n*n)$$

- Space complexity:
$$O(n*n)$$

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-cost-to-remove-array-elements/solutions/6484315/)_

```java
import java.util.*;

public class Solution3469_FindMinimumCostToRemoveArrayElements_Approach3 {
    private int[][] dp;
    private int recur(int prev,int i,int nums[],int n){
        if(n<=2){
            return Math.max(nums[0],nums[n-1]);
        }
        if(i>=n) return nums[prev];
        if(i==n-1){
            return Math.max(nums[prev],nums[i]);
        }
        if(dp[prev][i] != 0) return dp[prev][i];
        int a = Math.max(nums[i],nums[i+1])+recur(prev,i+2,nums,n);
        int b = Math.max(nums[prev],nums[i+1]) +recur(i,i+2,nums,n);
        int c = Math.max(nums[prev],nums[i]) +recur(i+1,i+2,nums,n);
        return dp[prev][i] = Math.min(a,Math.min(b,c));

    }
    public int minCost(int[] nums) {
        int n = nums.length;
        dp = new int[n][n];
        return recur(0,1,nums,n);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3469_FindMinimumCostToRemoveArrayElements_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3469_find_minimum_cost_to_remove_array_elements/java/Solution3469_FindMinimumCostToRemoveArrayElements_Approach1Test.java)
- [`Solution3469_FindMinimumCostToRemoveArrayElements_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3469_find_minimum_cost_to_remove_array_elements/java/Solution3469_FindMinimumCostToRemoveArrayElements_Approach2Test.java)
- [`Solution3469_FindMinimumCostToRemoveArrayElements_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3469_find_minimum_cost_to_remove_array_elements/java/Solution3469_FindMinimumCostToRemoveArrayElements_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3489 — Zero Array Transformation IV

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3489** | 🟡 Medium | Array, Dynamic Programming | [`Solution3489_ZeroArrayTransformationIv_Approach1.java`](./Solution3489_ZeroArrayTransformationIv_Approach1.java) · [`Solution3489_ZeroArrayTransformationIv_Approach2.java`](./Solution3489_ZeroArrayTransformationIv_Approach2.java) · [`Solution3489_ZeroArrayTransformationIv_Approach3.java`](./Solution3489_ZeroArrayTransformationIv_Approach3.java) | [Open Problem](https://leetcode.com/problems/zero-array-transformation-iv/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of length `n` and a 2D array `queries`, where `queries[i] = [l_i, r_i, val_i]`.

Each `queries[i]` represents the following action on `nums`:

  * Select a subset of indices in the range `[l_i, r_i]` from `nums`.
  * Decrement the value at each selected index by **exactly** `val_i`.



A **Zero Array** is an array with all its elements equal to 0.

Return the **minimum** possible **non-negative** value of `k`, such that after processing the first `k` queries in **sequence** , `nums` becomes a **Zero Array**. If no such `k` exists, return -1.

**Example 1:**

**Input:** nums = [2,0,2], queries = [[0,2,1],[0,2,1],[1,1,3]]

**Output:** 2

**Explanation:**

  * **For query 0 (l = 0, r = 2, val = 1):**
    * Decrement the values at indices `[0, 2]` by 1.
    * The array will become `[1, 0, 1]`.
  * **For query 1 (l = 0, r = 2, val = 1):**
    * Decrement the values at indices `[0, 2]` by 1.
    * The array will become `[0, 0, 0]`, which is a Zero Array. Therefore, the minimum value of `k` is 2.



**Example 2:**

**Input:** nums = [4,3,2,1], queries = [[1,3,2],[0,2,1]]

**Output:** -1

**Explanation:**

It is impossible to make nums a Zero Array even after all the queries.

**Example 3:**

**Input:** nums = [1,2,3,2,1], queries = [[0,1,1],[1,2,1],[2,3,2],[3,4,1],[4,4,1]]

**Output:** 4

**Explanation:**

  * **For query 0 (l = 0, r = 1, val = 1):**
    * Decrement the values at indices `[0, 1]` by `1`.
    * The array will become `[0, 1, 3, 2, 1]`.
  * **For query 1 (l = 1, r = 2, val = 1):**
    * Decrement the values at indices `[1, 2]` by 1.
    * The array will become `[0, 0, 2, 2, 1]`.
  * **For query 2 (l = 2, r = 3, val = 2):**
    * Decrement the values at indices `[2, 3]` by 2.
    * The array will become `[0, 0, 0, 0, 1]`.
  * **For query 3 (l = 3, r = 4, val = 1):**
    * Decrement the value at index 4 by 1.
    * The array will become `[0, 0, 0, 0, 0]`. Therefore, the minimum value of `k` is 4.



**Example 4:**

**Input:** nums = [1,2,3,2,6], queries = [[0,1,1],[0,2,1],[1,4,2],[4,4,4],[3,4,1],[4,4,5]]

**Output:** 4

**Constraints:**

  * `1 <= nums.length <= 10`
  * `0 <= nums[i] <= 1000`
  * `1 <= queries.length <= 1000`
  * `queries[i] = [l_i, r_i, val_i]`
  * `0 <= l_i <= r_i < nums.length`
  * `1 <= val_i <= 10`

---

## ☕ Java Solutions

### 💡 Approach 1: ⭐️Binary Search + DP ✅| With Explanation || Cpp | Java | python — [`Solution3489_ZeroArrayTransformationIv_Approach1.java`](./Solution3489_ZeroArrayTransformationIv_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We need to find Minimum K so we can use Binary search because, the function of number of Querries to tranform the Given Array into Zero Array, is Monotonic so Binary Search will be valid.
**Approach**

<!-- Describe your approach to solving the problem. -->
Using Binary Search we fix the Number of First k Querries.
Then for each possible/current value we find wether it is possible or not to get the Desired Zero Array.

Now as we can select any subset of indices in $$l$$ to $$r$$ for $$ith$$ querry, we will use target sum DP concept for each of the index in given array.

DP Part:

**Complexity**

- Time complexity:**$$O(n*sum*m*log(m))$$**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
Binary search contributes: **$$log(m)$$**
DP: **$$(n*sum)$$**
Poss fucntion: **$$O(m)$$**

Total = (DP*poss)*Binary Search = **$$O(n*sum *m * log(m))$$**
- Space complexity:**$$O(n*sum)$$**
- We need extra space for only the DP part and the DP table is of size n*sum

- **NOTE**: SUM can range upto only $$1e4$$, so I have made the DP table of $$1e4+10$$ for avoiding segmentation error.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/zero-array-transformation-iv/solutions/6541436/)_

```java
import java.util.*;

public class Solution3489_ZeroArrayTransformationIv_Approach1 {
    private int[][] dp;
    
    private boolean poss1(List<Integer> v, int i, int t) {
        if (t == 0) 
            return true;
        if (t < 0 || i >= v.size()) 
            return false;
        if (dp[i][t] != -1) 
            return dp[i][t] == 1;
        
        boolean result = poss1(v, i + 1, t) || poss1(v, i + 1, t - v.get(i));
        dp[i][t] = result ? 1 : 0;
        return result;
    }
    
    private boolean poss(List<Integer> v, List<int[]> q, int k) {
        int n = v.size();
        
        for (int i = 0; i < n; i++) {
            List<Integer> t = new ArrayList<>();
            for (int j = 0; j < k; j++) {
                if (q.get(j)[0] <= i && q.get(j)[1] >= i) 
                    t.add(q.get(j)[2]);
            }
            
            dp = new int[t.size()][10010];
            for (int[] row : dp) Arrays.fill(row, -1);
            
            if (!poss1(t, 0, v.get(i))) 
                return false;
        }
        return true;
    }
    
    public int minZeroArray(int[] v, int[][] q) {
        int n = v.length, m = q.length;
        int l = 0, r = m;
        int ans = m + 10;
        
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (poss(Arrays.stream(v).boxed().toList(), Arrays.asList(q), mid)) {
                ans = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        
        return ans <= m ? ans : -1;
    }
}
```

### 💡 Approach 2: [Java/Python 3] 🔥Subset sums bottom-up iterative version of dp. — [`Solution3489_ZeroArrayTransformationIv_Approach2.java`](./Solution3489_ZeroArrayTransformationIv_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Build all subset sums for each item in `nums` during traversal of `queries`. Once all items in `nums` are contained in the corresponding subset sums, we found a solution; otherwise return `-1`.
**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
`O(q * 2 ^ n)`
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
`O(q * 2 ^ n)`
where `q = queries.length`, `n = nums.length`.

_Explanation source: [original post](https://leetcode.com/problems/zero-array-transformation-iv/solutions/6541515/)_

```java
import java.util.*;

public class Solution3489_ZeroArrayTransformationIv_Approach2 {
    public int minZeroArray(int[] nums, int[][] queries) {
            int n = nums.length, k = 0;
            Set<Integer>[] subsetSums = new Set[n];
            for (int i = 0; i < n; ++i) {
                subsetSums[i] = new HashSet<>(List.of(0));
            } 
            for (int[] query : queries) {
                if (IntStream.range(0, n).allMatch(i -> subsetSums[i].contains(nums[i]))) {
                    return k;
                }
                for (int i = query[0]; i <= query[1]; ++i) {
                    List<Integer> sums = new ArrayList<>();
                    for (int x : subsetSums[i]) {
                        sums.add(x + query[2]);
                    }
                    subsetSums[i].addAll(sums);
                }
                ++k;
            }
            if (IntStream.range(0, n).allMatch(i -> subsetSums[i].contains(nums[i]))) {
                return k;
            }
            return -1;
        }
}
```

### 💡 Approach 3: ✅Very Intuitive | Explained All possible ways | Easy Explanation | why not segTree & Diff+BS  💎 — [`Solution3489_ZeroArrayTransformationIv_Approach3.java`](./Solution3489_ZeroArrayTransformationIv_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
range query so what might be the possible thought ?
- Segment Tree
- Binary Indexed Tree (Fenwick tree)
- Difference Array + Binary Search

Segment Tree and BITree are out of thought because we need o decrement values thus they take O(n) (cant use lazy propogation for decrement) So not efficient

Difference Array was ruled out because
we need to choose combinations from the queries to use on the nums[i] to make it zero in simpler words... first lets talk about why DP?

**Why DP?**

as we are told that we need to select a subset from L to R in the query and then decrement the val and also we should decrement the exact value
basically they are saying that we need to pick the available decrements and chose from them to make a sum equal to nums[i]

Hinting us for using **targetSum approach**

**Binary Search Comes into play**

As we are selecting queries to make sum equal to nums[i]
we can use BS to limit the number of queries to be used
and find the least amount of queries that will be required to form a sum equal to nums[i]

**Approach**

<!-- Describe your approach to solving the problem. -->
Now the code is simple , the main part was the intuition part
i hope it helped

**Complexity**

- Time complexity:
$$O(n*q*log(q))$$

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Segment Tree**

_Explanation source: [original post](https://leetcode.com/problems/zero-array-transformation-iv/solutions/6546062/)_

```java
import java.util.*;

public class Solution3489_ZeroArrayTransformationIv_Approach3{
    public int minZeroArray(int[] nums, int[][] queries) {
        if(Arrays.stream(nums).allMatch(x -> x == 0)) return 0 ; 
        int n = nums.length ; 
        int q = queries.length ;
        int l = 0 ; 
        int r = q-1 ; 
        int interRes = -1 ;
        while(l <= r){
            int mid = l + (r-l)/2 ; 
            if(isPossible(nums , queries , mid)){
                interRes = mid+1 ; 
                r = mid - 1; 
            }else{
                l = mid + 1; 
            }
        }
        return interRes ;
    }
    public boolean isPossible(int[] nums ,int[][] queries , int k){
        for(int j = 0 ; j < nums.length ; j++){
            if(nums[j] == 0) continue ; 
            List<Integer> arr = new ArrayList<>();
            for(int i = 0 ; i <= k ; i++){
                int L = queries[i][0];
                int R = queries[i][1];
                int val = queries[i][2];
                if(j >= L && j <= R){
                    arr.add(val);
                }
            }
            if(!targetSum(arr , nums[j])){
                return false ;
            }
        }
        return true ;
    }
    public boolean targetSum(List<Integer> nums , int target){
        //We'll use tabulation for target SUm 
        int n = nums.size();
        boolean[][] dp = new boolean[n+1][target+1];
        for(int i = 0 ; i <= n ; i++){
            dp[i][0] = true ;//bae case as sum of 0 is always possible
        }
        for(int i = 1 ; i <= n ; i++){
            for(int j = 0 ; j <= target ; j++){
                if(j < nums.get(i-1)){
                    dp[i][j] = dp[i-1][j];
                }else{
                    dp[i][j] = dp[i-1][j] || dp[i-1][j-nums.get(i-1)];
                }
            }
        }
        return dp[n][target];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3489_ZeroArrayTransformationIv_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3489_zero_array_transformation_iv/java/Solution3489_ZeroArrayTransformationIv_Approach1Test.java)
- [`Solution3489_ZeroArrayTransformationIv_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3489_zero_array_transformation_iv/java/Solution3489_ZeroArrayTransformationIv_Approach2Test.java)
- [`Solution3489_ZeroArrayTransformationIv_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3489_zero_array_transformation_iv/java/Solution3489_ZeroArrayTransformationIv_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

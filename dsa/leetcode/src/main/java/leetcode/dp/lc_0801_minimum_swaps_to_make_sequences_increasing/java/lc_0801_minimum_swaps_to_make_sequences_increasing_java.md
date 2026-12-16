<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #801 — Minimum Swaps To Make Sequences Increasing

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#801** | 🔴 Hard | Array, Dynamic Programming | [`Solution0801_MinimumSwapsToMakeSequencesIncreasing.java`](./Solution0801_MinimumSwapsToMakeSequencesIncreasing.java) | [Open Problem](https://leetcode.com/problems/minimum-swaps-to-make-sequences-increasing/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integer arrays of the same length `nums1` and `nums2`. In one operation, you are allowed to swap `nums1[i]` with `nums2[i]`.

  * For example, if `nums1 = [1,2,3,_8_]`, and `nums2 = [5,6,7,_4_]`, you can swap the element at `i = 3` to obtain `nums1 = [1,2,3,4]` and `nums2 = [5,6,7,8]`.



Return _the minimum number of needed operations to make_`nums1` _and_`nums2` _**strictly increasing**_. The test cases are generated so that the given input always makes it possible.

An array `arr` is **strictly increasing** if and only if `arr[0] < arr[1] < arr[2] < ... < arr[arr.length - 1]`.

**Example 1:**
    
    
    **Input:** nums1 = [1,3,5,4], nums2 = [1,2,3,7]
    **Output:** 1
    **Explanation:** 
    Swap nums1[3] and nums2[3]. Then the sequences are:
    nums1 = [1, 3, 5, 7] and nums2 = [1, 2, 3, 4]
    which are both strictly increasing.
    

**Example 2:**
    
    
    **Input:** nums1 = [0,3,5,8,9], nums2 = [2,1,4,6,9]
    **Output:** 1
    

**Constraints:**

  * `2 <= nums1.length <= 10^5`
  * `nums2.length == nums1.length`
  * `0 <= nums1[i], nums2[i] <= 2 * 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Java solution using dynamic programming approach O(1) — [`Solution0801_MinimumSwapsToMakeSequencesIncreasing.java`](./Solution0801_MinimumSwapsToMakeSequencesIncreasing.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

The basic idea behind this problem is same what we uses in 0 1 knapsack.
So what is the idea in **0 1 knapsack**. The idea is that we provide some condition during function call, and if condition is satisfied then we have two options (i,e) either include the current element or do not include the current element.But if condition is not satisfied then we have only one option (i,e) we do not include the current element.

We will use that same idea here.
So what are the different conditions here.

Condition 1 - Ok lets suppose we have two arrays as follows :-
\tnums1[] = [3,2]
\tnums2[] = [1,4]
\tand we are at index 1.we can see that for nums1 we have nums1[ind-1]>= nums1[ind], So for this condition we have only one option i,e we have to swap the elements so that array can be made strictly increasing. So we will swap elements and recursively call next functions.
\t
\tAfter swapping element at index 1 array will now becomes nums1[] = {3,4} and nums2[] = {1,2} (i,e strictly increasing)
\t
Condition 2- lets take another example:-
nums1[] = {1,2}
nums2[] = {3,4}
index = 1;

if we do swapping of the current element then our array will be nums1[] = {1,4} and nums2[] = {3,2}. We can see that the elements in nums2 is not in increasing order.

Therefore if (nums1[ind-1] >= nums2[ind] || nums2[ind-1] >= nums1[ind] ) we cannot swap the current element.

Condition 3 -
Now lets take another example
nums1[] = {1,5}
nums2[] = {3,4}
index = 1;

Here we have two options either we swap the current element or we do not swap. So here we will take the minimum answer of both the option and return the answer.

Any suggestions are welcome.
Thanks

class Solution {

    public int minSwap(int[] nums1, int[] nums2) {
\t
        int dp[] = new int[nums1.length];
        Arrays.fill(dp,-1);

        int ans = solve(nums1,nums2,0,dp);

        return ans;
    }

    public int solve(int nums1[],int nums2[],int ind,int[] dp){

        if(ind == nums1.length) return 0;

\t\t// Condition 1
\t\t
        if(ind>0 && (nums1[ind-1]>=nums1[ind] || nums2[ind-1]>=nums2[ind])) {

\t\t\t\t//\tnums1[] = [3,2]
\t\t\t\t//\tnums2[] = [1,4]
\t\t\t\t
                int t = nums1[ind];
                nums1[ind] = nums2[ind];
                nums2[ind] = t;

               int val = 1+solve(nums1,nums2,ind+1,dp);

\t\t\t// Since after swapping array becomes
\t\t\t// nums1[] = [3,4]
\t\t\t// nums2[] = [1,2]
\t\t\t// therefore we have to swap it back so that we can have our original array.
\t\t\t
                t = nums1[ind];
                nums1[ind] = nums2[ind];
                nums2[ind] = t;

            return val;

        }
\t\t// Condition 2
\t\t
\t\telse if(ind>0 && (nums1[ind-1]>=nums2[ind] || nums2[ind-1]>=nums1[ind])) {
\t\t\t\treturn solve(nums1,nums2,ind+1,dp);
        }
\t\t// Condition 3
\t\t
        else {
            if(dp[ind] != -1) return dp[ind];

                int tempAns1 = solve(nums1,nums2,ind+1,dp);

                int t = nums1[ind];
                nums1[ind] = nums2[ind];
                nums2[ind] = t;

                int tempAns2 = 1+solve(nums1,nums2,ind+1,dp);

                t = nums1[ind];
                nums1[ind] = nums2[ind];
                nums2[ind] = t;

             return dp[ind] = Math.min(tempAns1,tempAns2);
        }

    }
}

A pictorial representation of why we are updating dp[] array only in condition 3.
**nums1[] = [4,4,5];
nums2[] = [1,6,8];**

_Explanation source: [original post](https://leetcode.com/problems/minimum-swaps-to-make-sequences-increasing/solutions/1849616/)_

```java
import java.util.*;

public class Solution0801_MinimumSwapsToMakeSequencesIncreasing {
    public int minSwap(int[] A, int[] B) {
        int n = A.length;
        int swap = 1, notSwap = 0;

        for (int i = 1; i < n; i++) {
            int newSwap = Integer.MAX_VALUE;
            int newNotSwap = Integer.MAX_VALUE;

            if (A[i - 1] < A[i] && B[i - 1] < B[i]) {
                newNotSwap = notSwap;      
                newSwap = swap + 1; 
            }
            if (A[i - 1] < B[i] && B[i - 1] < A[i]) {
                newNotSwap = Math.min(newNotSwap, swap);  
                newSwap = Math.min(newSwap, notSwap + 1);      
            }

            swap = newSwap;
            notSwap = newNotSwap;
        }

        return Math.min(swap, notSwap);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0801_MinimumSwapsToMakeSequencesIncreasingTest.java`](../../../../../../test/java/leetcode/dp/lc_0801_minimum_swaps_to_make_sequences_increasing/java/Solution0801_MinimumSwapsToMakeSequencesIncreasingTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

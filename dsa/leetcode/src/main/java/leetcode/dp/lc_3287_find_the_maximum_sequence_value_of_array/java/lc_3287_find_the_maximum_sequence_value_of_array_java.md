<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3287 — Find the Maximum Sequence Value of Array

### *Dynamic Programming · Array, Dynamic Programming, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3287** | 🔴 Hard | Array, Dynamic Programming, Bit Manipulation | [`Solution3287_FindTheMaximumSequenceValueOfArray.java`](./Solution3287_FindTheMaximumSequenceValueOfArray.java) | [Open Problem](https://leetcode.com/problems/find-the-maximum-sequence-value-of-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and a **positive** integer `k`.

The **value** of a sequence `seq` of size `2 * x` is defined as:

  * `(seq[0] OR seq[1] OR ... OR seq[x - 1]) XOR (seq[x] OR seq[x + 1] OR ... OR seq[2 * x - 1])`.



Return the **maximum** **value** of any subsequence of `nums` having size `2 * k`.

**Example 1:**

**Input:** nums = [2,6,7], k = 1

**Output:** 5

**Explanation:**

The subsequence `[2, 7]` has the maximum value of `2 XOR 7 = 5`.

**Example 2:**

**Input:** nums = [4,2,5,6,7], k = 2

**Output:** 2

**Explanation:**

The subsequence `[4, 5, 6, 7]` has the maximum value of `(4 OR 5) XOR (6 OR 7) = 2`.

**Constraints:**

  * `2 <= nums.length <= 400`
  * `1 <= nums[i] < 2^7`
  * `1 <= k <= nums.length / 2`

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest brute force solution !!! — [`Solution3287_FindTheMaximumSequenceValueOfArray.java`](./Solution3287_FindTheMaximumSequenceValueOfArray.java)

#### 📝 Explanation

**Intuition**

Since the constraints are small, we can afford to try every possible index to partition the array.
For each index, we compute:

i) All The bitwise OR values in the left part of size k  (including the current index)

ii) All The bitwise OR values in the right part of size k  (excluding the current index)

For every OR value in the left part, we compute its XOR with every OR value in the right part, and keep track of the maximum result obtained.

The maximum of all such XOR results across all splits is the final answer.

**Approach**

What I have done is ( U can optimize it more)
For left part
3d dp [index][size][value] = 1 if its possible to get a value v till index with size ( number of elements)

for right part I reversed the array
and did the same

Now loop through each index and loop through all or values possible
U can refer the code if u have any doubts
**Complexity**

- Time complexity:
O(n * K * 128)
- Space complexity:
O(n * K * 128)

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-sequence-value-of-array/solutions/7026677/)_

```java
import java.util.*;

public class Solution3287_FindTheMaximumSequenceValueOfArray {
    public int maxValue(int[] nums, int k) {
            int n = nums.length;
            int[] revnums = new int[n];
            int p1 = n-1;
            for(int i=0;i<n;i++) {
                revnums[p1] = nums[i];
                p1--;
            }
            int ma = (int)Math.pow(2,7);
            int[][][] dp = new int[n+1][k+1][ma],
                      dp1 = new int[n+1][k+1][ma];
            dp[0][0][0] = 1;
            for(int i=1;i<n+1;i++){
                for(int j = 0;j<k+1;j++){
                    if(j==0) {
                        dp[i][j][0]=1;continue;
                    }
                    for(int l = 0 ;l < ma ; l++){
                        if(dp[i-1][j-1][l]==1) {
                            dp[i][j][l | nums[i-1]]=1;
                            // System.out.println
                        }
                        if(dp[i-1][j][l] == 1)
                            dp[i][j][l]=1;
                    }
                }
            }
            dp1[0][0][0] = 1;
            for(int i=1;i<n+1;i++){
                for(int j = 0;j<k+1;j++){
                    if(j==0) {
                        dp1[i][j][0]=1;continue;
                    }
                    for(int l = 0 ;l < ma ; l++){
                        if(dp1[i-1][j-1][l]==1) {
                            dp1[i][j][l | revnums[i-1]]=1;
                        }
                        if(dp1[i-1][j][l] == 1)
                            dp1[i][j][l]=1;
                    }
                }
            }
            int ans = 0 ;
            for(int i=0;i<n-k;i++){
                for(int j=0;j<ma;j++){
                    for(int l=0;l<ma;l++){
                        if(dp[i+1][k][j] == 1 && 
                            dp1[n-i-1][k][l] == 1
                        ){
                            ans = Math.max(ans,j ^ l);
                        }
                        
                    }
                }
            }
            return ans;

        }
    }
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3287_FindTheMaximumSequenceValueOfArrayTest.java`](../../../../../../test/java/leetcode/dp/lc_3287_find_the_maximum_sequence_value_of_array/java/Solution3287_FindTheMaximumSequenceValueOfArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

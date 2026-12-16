<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3277 — Maximum XOR Score Subarray Queries

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3277** | 🔴 Hard | Array, Dynamic Programming | [`Solution3277_MaximumXorScoreSubarrayQueries.java`](./Solution3277_MaximumXorScoreSubarrayQueries.java) | [Open Problem](https://leetcode.com/problems/maximum-xor-score-subarray-queries/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` of `n` integers, and a 2D integer array `queries` of size `q`, where `queries[i] = [l_i, r_i]`.

For each query, you must find the **maximum XOR score** of any subarray of `nums[l_i..r_i]`.

The **XOR score** of an array `a` is found by repeatedly applying the following operations on `a` so that only one element remains, that is the **score** :

  * Simultaneously replace `a[i]` with `a[i] XOR a[i + 1]` for all indices `i` except the last one.
  * Remove the last element of `a`.



Return an array `answer` of size `q` where `answer[i]` is the answer to query `i`.

**Example 1:**

**Input:** nums = [2,8,4,32,16,1], queries = [[0,2],[1,4],[0,5]]

**Output:** [12,60,60]

**Explanation:**

In the first query, `nums[0..2]` has 6 subarrays `[2]`, `[8]`, `[4]`, `[2, 8]`, `[8, 4]`, and `[2, 8, 4]` each with a respective XOR score of 2, 8, 4, 10, 12, and 6. The answer for the query is 12, the largest of all XOR scores.

In the second query, the subarray of `nums[1..4]` with the largest XOR score is `nums[1..4]` with a score of 60.

In the third query, the subarray of `nums[0..5]` with the largest XOR score is `nums[1..4]` with a score of 60.

**Example 2:**

**Input:** nums = [0,7,3,2,8,5,1], queries = [[0,3],[1,5],[2,4],[2,6],[5,6]]

**Output:** [7,14,11,14,5]

**Explanation:**

Index | nums[l_i..r_i] | Maximum XOR Score Subarray | Maximum Subarray XOR Score  
---|---|---|---  
0 | [0, 7, 3, 2] | [7] | 7  
1 | [7, 3, 2, 8, 5] | [7, 3, 2, 8] | 14  
2 | [3, 2, 8] | [3, 2, 8] | 11  
3 | [3, 2, 8, 5, 1] | [2, 8, 5, 1] | 14  
4 | [5, 1] | [5] | 5  
  
**Constraints:**

  * `1 <= n == nums.length <= 2000`
  * `0 <= nums[i] <= 2^31 - 1`
  * `1 <= q == queries.length <= 10^5`
  * `queries[i].length == 2 `
  * `queries[i] = [l_i, r_i]`
  * `0 <= l_i <= r_i <= n - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Prefix Maximum — [`Solution3277_MaximumXorScoreSubarrayQueries.java`](./Solution3277_MaximumXorScoreSubarrayQueries.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires finding maximum XOR scores for subarrays within given ranges. The key insight is that XOR operations form a triangular pattern similar to Pascal's triangle. When we repeatedly XOR adjacent elements, we create layers where each element depends on the previous layer. We can precompute all possible XOR values and then optimize by storing the maximum values at each position.

**Approach**

<!-- Describe your approach to solving the problem. -->
1) **Build XOR Matrix:**
- Create a 2D matrix where matxor[depth][idx] represents the XOR value after depth operations starting from index idx.
- Level 0 contains the original array.
- Each subsequent level is computed by XORing adjacent elements from the previous level
- This forms a triangular structure where level i has n-i elements

2) **Optimize with Prefix Maximum:** ]- Instead of storing just XOR values, update the matrix to store the maximum XOR value seen so far from level 0 to current level at each position.
- This is done by the updatePreMax function which updates each position to be the max of itself and the value directly above it (previous depth).
3) **Answer Queries:** For each query [l, r], we need the maximum XOR score of any subarray in nums[l..r]. After preprocessing, the answer is simply the maximum of matxor[r-idx][idx] for all idx from l to r. This works because:
matxor[r-idx][idx] represents the maximum XOR score for all subarrays starting at idx and ending at or before r
We check all starting positions from l to r

**Complexity**

- Time complexity: O(Querylength*numslength)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(numslength*numslength)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-xor-score-subarray-queries/solutions/7304279/)_

```java
import java.util.*;

public class Solution3277_MaximumXorScoreSubarrayQueries {
    public int[] maximumSubarrayXor(int[] nums, int[][] query) {
        int n=nums.length;
        int matxor[][]=new int[n][];

        matxor[0]=new int[n];
        for(int i=0;i<n;i++){
            matxor[0][i]=nums[i];
        }
        // System.out.println("level=0"+Arrays.toString(matxor[0]));
        int colsize=n-1;
        for(int level=1;level<n;level++){
            matxor[level]=new int[colsize--];

            for(int j=0;j<=colsize;j++){
                matxor[level][j]=matxor[level-1][j]^matxor[level-1][j+1];
            }
            // System.out.println("level="+level+" "+Arrays.toString(matxor[level]));
        }

        updatePreMax(matxor);

        int qlen=query.length;
        int ans[]=new int[qlen];

        int st,end,xor;
        int idx,depth;
        for(int i=0;i<qlen;i++){
            st=query[i][0];
            end=query[i][1];
            xor=0;

            for(idx=st;idx<=end;idx++){
                /*
                for(int depth=0;depth<=end-idx;depth++){
                    xor=Math.max(xor,matxor[depth][idx]);
                }
                */
                depth=end-idx;
                xor=Math.max(xor,matxor[depth][idx]);
            }
            ans[i]=xor;
        }

        return ans;
    }
    public void updatePreMax(int matxor[][]){
        for(int idx=0;idx<matxor.length;idx++){
            for(int depth=1;depth<matxor.length-idx;depth++){
                matxor[depth][idx]=Math.max(matxor[depth-1][idx],matxor[depth][idx]);
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3277_MaximumXorScoreSubarrayQueriesTest.java`](../../../../../../test/java/leetcode/dp/lc_3277_maximum_xor_score_subarray_queries/java/Solution3277_MaximumXorScoreSubarrayQueriesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

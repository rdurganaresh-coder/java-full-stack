<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1537 — Get the Maximum Score

### *Dynamic Programming · Array, Two Pointers, Dynamic Programming, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1537** | 🔴 Hard | Array, Two Pointers, Dynamic Programming, Greedy | [`Solution1537_GetTheMaximumScore_Approach1.java`](./Solution1537_GetTheMaximumScore_Approach1.java) · [`Solution1537_GetTheMaximumScore_Approach2.java`](./Solution1537_GetTheMaximumScore_Approach2.java) · [`Solution1537_GetTheMaximumScore_Approach3.java`](./Solution1537_GetTheMaximumScore_Approach3.java) | [Open Problem](https://leetcode.com/problems/get-the-maximum-score/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **sorted** arrays of distinct integers `nums1` and `nums2`.

A **valid** __** path** is defined as follows:

  * Choose array `nums1` or `nums2` to traverse (from index-0).
  * Traverse the current array from left to right.
  * If you are reading any value that is present in `nums1` and `nums2` you are allowed to change your path to the other array. (Only one repeated value is considered in the valid path).



The **score** is defined as the sum of unique values in a valid path.

Return _the maximum score you can obtain of all possible**valid paths**_. Since the answer may be too large, return it modulo `10^9 + 7`.

**Example 1:**

![](./images/lc_1537_get_the_maximum_score_img1.png)
    
    
    **Input:** nums1 = [2,4,5,8,10], nums2 = [4,6,8,9]
    **Output:** 30
    **Explanation:** Valid paths:
    [2,4,5,8,10], [2,4,5,8,9], [2,4,6,8,9], [2,4,6,8,10],  (starting from nums1)
    [4,6,8,9], [4,5,8,10], [4,5,8,9], [4,6,8,10]    (starting from nums2)
    The maximum is obtained with the path in green **[2,4,6,8,10]**.
    

**Example 2:**
    
    
    **Input:** nums1 = [1,3,5,7,9], nums2 = [3,5,100]
    **Output:** 109
    **Explanation:** Maximum sum is obtained with the path **[1,3,5,100]**.
    

**Example 3:**
    
    
    **Input:** nums1 = [1,2,3,4,5], nums2 = [6,7,8,9,10]
    **Output:** 40
    **Explanation:** There are no common elements between nums1 and nums2.
    Maximum sum is obtained with the path [6,7,8,9,10].
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 10^5`
  * `1 <= nums1[i], nums2[i] <= 10^7`
  * `nums1` and `nums2` are strictly increasing.

---

## ☕ Java Solutions

### 💡 Approach 1: Greedy | O(n) | Easy & Intuitive Solution — [`Solution1537_GetTheMaximumScore_Approach1.java`](./Solution1537_GetTheMaximumScore_Approach1.java)

#### 📝 Explanation

**# Intuition**
The arrays are sorted, so we can traverse both arrays using two pointers.

Whenever the current elements are different, we add the smaller element to its respective running sum. When both elements are equal, we have reached a common point where we can switch from one array to the other.

At every common element, we add the larger of the two accumulated sums and then add the common element itself.

After one array is completely traversed, we add the remaining elements of both arrays and take the larger remaining sum.

**# Approach**
1. Use two pointers `i` and `j` to traverse `nums1` and `nums2`.
2. Maintain `sum1` and `sum2` for the values collected since the previous common element.
3. If `nums1[i] < nums2[j]`, add `nums1[i]` to `sum1`.
4. If `nums1[i] > nums2[j]`, add `nums2[j]` to `sum2`.
5. When `nums1[i] == nums2[j]`:
   - Add `max(sum1, sum2)` to the answer.
   - Add the common element.
   - Reset both sums.
6. After the main traversal, calculate the remaining sums of both arrays and add the larger one.
7. Return the result modulo `10^9 + 7`.

**# Complexity**
- Time complexity: `O(n + m)`
- Space complexity: `O(1)`

**Companies**

|  **Google** |  **Microsoft** |  **Amazon** |
|---|---|---|

**# Code**

_Explanation source: [original post](https://leetcode.com/problems/get-the-maximum-score/solutions/8555317/)_

```java
import java.util.*;

public class Solution1537_GetTheMaximumScore_Approach1 {
    public int maxSum(int[] nums1, int[] nums2) {
        long tot = 0;
        long mod = 1000000007;

        int i = 0;
        int j = 0;

        int n = nums1.length;
        int m = nums2.length;

        long sum1 = 0;
        long sum2 = 0;

        int maxi = 0;
        int maxj = 0;

        while (i < n && j < m) {

            if (nums1[i] < nums2[j]) {
                sum1 += nums1[i++];
            }
            else if (nums1[i] > nums2[j]) {
                sum2 += nums2[j++];
            }
            else {
                tot = (tot + Math.max(sum1, sum2)) % mod;
                tot = (tot + nums1[i]) % mod;

                i++;
                j++;

                sum1 = 0;
                sum2 = 0;

                maxi = i;
                maxj = j;
            }
        }

        sum1 = 0;
        sum2 = 0;

        while (maxi < n) {
            sum1 += nums1[maxi++];
        }

        while (maxj < m) {
            sum2 += nums2[maxj++];
        }

        return (int) ((tot + Math.max(sum1, sum2)) % mod);
    }
}
```

### 💡 Approach 2: Get the Maximum Score - Simple Solution 🧊 — [`Solution1537_GetTheMaximumScore_Approach2.java`](./Solution1537_GetTheMaximumScore_Approach2.java)

#### 📝 Explanation

**Intuition**

In this we need to find the max sum path going through both arrays (if need) and only able to change the array on equal elements,
we need to find which array has the max sum in between equal elements and need to add only the max of both to th answer

**Approach**

We will traverse both arrays using two pointers, as they are sorted we move the pointer where the value is small, and if the value are same we would calculate the sum of the subarray from start to that eqal eleement index, and would move the start pointer after calculation,

using prefix sum arrays straight forwards the task

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/get-the-maximum-score/solutions/7465062/)_

```java
import java.util.*;

public class Solution1537_GetTheMaximumScore_Approach2 {
    public int maxSum(int[] nums1, int[] nums2) {
        long[] prefixSum1 = new long[nums1.length + 1];
        prefixSum1[0] = 0;

        long[] prefixSum2 = new long[nums2.length + 1];
        prefixSum2[0] = 0;

        Fb(prefixSum1, nums1);
        Fb(prefixSum2, nums2);

        int si1 = 0;
        int si2 = 0;

        int ei1 = 0;
        int ei2 = 0;

        long sum = 0;
        while(ei1 < nums1.length && ei2 < nums2.length) {
            if(nums1[ei1] < nums2[ei2]) {
                ei1++;
            }
            else if(nums1[ei1] > nums2[ei2]) {
                ei2++;
            }
            else {
                long sum1 = prefixSum1[ei1 + 1] - prefixSum1[si1];
                long sum2 = prefixSum2[ei2 + 1] - prefixSum2[si2];

                sum += Math.max(sum1, sum2);
                ei1++;
                ei2++;

                si1 = ei1;
                si2 = ei2;
            }
        }

        long sum1 = prefixSum1[prefixSum1.length - 1] - prefixSum1[si1];
        long sum2 = prefixSum2[prefixSum2.length - 1] - prefixSum2[si2];

        sum += Math.max(sum1, sum2);
        return (int) (sum % 1000_000_007);
    }

    public void Fb(long[] nums, int[] arr) {
        for(int i = 1; i < nums.length; i++) {
            nums[i] = nums[i - 1] + arr[i - 1];
        }   
    }
}
```

### 💡 Approach 3: !00% beats || 4ms Runtime || O(1) Space — [`Solution1537_GetTheMaximumScore_Approach3.java`](./Solution1537_GetTheMaximumScore_Approach3.java)

```java
import java.util.*;

public class Solution1537_GetTheMaximumScore_Approach3 {
    public int maxSum(int[] arr1, int[] arr2) {
        int mod = 1_000_000_007;
        int n1=arr1.length, n2 = arr2.length;
        long sum1 = 0, sum2 = 0;
        long ans = 0;
        int i = 0,j = 0;
        // boolean match = false;
        while(i<n1 && j<n2){
            if(arr1[i] == arr2[j]){
                sum1 += arr1[i];
                sum2 += arr2[j];
                ans += sum1>sum2?sum1:sum2;
                i++;
                j++;
                sum1 = sum2 =0;
            }
            else if(arr1[i] > arr2[j]){
                sum2 += arr2[j];
                j++;
            }
            else{
                sum1 += arr1[i];
                i++;
            }
        }
        while(i<n1){
            sum1 += arr1[i++];
        }
        while(j<n2){
            sum2 += arr2[j++];
        }
        ans+=Math.max(sum1,sum2);
        return (int)(ans%mod);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1537_GetTheMaximumScore_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1537_get_the_maximum_score/java/Solution1537_GetTheMaximumScore_Approach1Test.java)
- [`Solution1537_GetTheMaximumScore_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1537_get_the_maximum_score/java/Solution1537_GetTheMaximumScore_Approach2Test.java)
- [`Solution1537_GetTheMaximumScore_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1537_get_the_maximum_score/java/Solution1537_GetTheMaximumScore_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

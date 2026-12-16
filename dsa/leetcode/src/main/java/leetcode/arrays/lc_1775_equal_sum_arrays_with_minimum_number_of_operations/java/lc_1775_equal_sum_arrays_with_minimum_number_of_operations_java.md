<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1775 — Equal Sum Arrays With Minimum Number of Operations

### *Arrays, Hashing & Greedy · Array, Hash Table, Greedy, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1775** | 🟡 Medium | Array, Hash Table, Greedy, Counting | [`Solution1775_EqualSumArraysWithMinimumNumberOfOperations.java`](./Solution1775_EqualSumArraysWithMinimumNumberOfOperations.java) | [Open Problem](https://leetcode.com/problems/equal-sum-arrays-with-minimum-number-of-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two arrays of integers `nums1` and `nums2`, possibly of different lengths. The values in the arrays are between 1 and 6, inclusive.

In one operation, you can change any integer's value in **any** of the arrays to **any** value between 1 and 6, inclusive.

Return the **minimum** number of operations required to make the sum of values in `nums1` equal to the sum of values in `nums2`. Return -1​​​​​ if it is not possible to make the sum of the two arrays **equal**.

**Example 1:**
    
    
    **Input:** nums1 = [1,2,3,4,5,6], nums2 = [1,1,2,2,2,2]
    **Output:** 3
    **Explanation:** You can make the sums of nums1 and nums2 equal with 3 operations. All indices are 0-indexed.
    - Change nums2[0] to 6. nums1 = [1,2,3,4,5,6], nums2 = [_**6**_ ,1,2,2,2,2].
    - Change nums1[5] to 1. nums1 = [1,2,3,4,5,**_1_**], nums2 = [6,1,2,2,2,2].
    - Change nums1[2] to 2. nums1 = [1,2,**_2_** ,4,5,1], nums2 = [6,1,2,2,2,2].
    

**Example 2:**
    
    
    **Input:** nums1 = [1,1,1,1,1,1,1], nums2 = [6]
    **Output:** -1
    **Explanation:** There is no way to decrease the sum of nums1 or to increase the sum of nums2 to make them equal.
    

**Example 3:**
    
    
    **Input:** nums1 = [6,6], nums2 = [1]
    **Output:** 3
    **Explanation:** You can make the sums of nums1 and nums2 equal with 3 operations. All indices are 0-indexed. 
    - Change nums1[0] to 2. nums1 = [**_2_** ,6], nums2 = [1].
    - Change nums1[1] to 2. nums1 = [2,**_2_**], nums2 = [1].
    - Change nums2[0] to 4. nums1 = [2,2], nums2 = [**_4_**].
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 10^5`
  * `1 <= nums1[i], nums2[i] <= 6`

---

## ☕ Java Solutions

### 💡 Approach 1: Java Sorting and Greedy Approach, Easy Understandable — [`Solution1775_EqualSumArraysWithMinimumNumberOfOperations.java`](./Solution1775_EqualSumArraysWithMinimumNumberOfOperations.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The approach for this problem might be tricky at starting but once you get the point (When to either increase or decrease the sum of an array).

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(nlogn)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$ (No Extra Space)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/equal-sum-arrays-with-minimum-number-of-operations/solutions/7481522/)_

```java
import java.util.*;

public class Solution1775_EqualSumArraysWithMinimumNumberOfOperations {
    public int minOperations(int[] nums1, int[] nums2) {
        int sum1=0,sum2=0;
        for(int i:nums1) sum1+=i;
        for(int j:nums2) sum2+=j;
        if(nums1.length>nums2.length*6 || nums2.length>nums1.length*6){
            return -1;
        }
        if(sum1==sum2) return 0;
        int ope=0;
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        if(sum1<sum2){
            int i=0,j=nums2.length-1;
            while(sum1!=sum2){
                if(j>=0 && nums2[j]-Math.max(1,nums2[j]+sum1-sum2)>=Math.min(6,nums1[i]+sum2-sum1)-nums1[i]){
                    int p=nums2[j];
                    nums2[j]=Math.max(1,nums2[j]+(sum1-sum2));
                    sum2+=nums2[j]-p;
                    j--;
                }
                else{
                    int p=nums1[i];
                    nums1[i]=Math.min(6,nums1[i]+sum2-sum1);
                    sum1+=nums1[i]-p;
                    i++;
                }
                ope++;
            }
        }
        else{
            int i=nums1.length-1,j=0;
            while(sum1!=sum2){
                 if(i>=0 && nums1[i]-Math.max(1,nums1[i]+sum2-sum1)>=Math.min(6,nums2[j]+sum1-sum2)-nums2[j]){
                    int p=nums1[i];
                    nums1[i]=Math.max(1,nums1[i]+sum2-sum1);
                    sum1+=nums1[i]-p;
                    i--;
                }
                else{
                    int p=nums2[j];
                    nums2[j]=Math.min(6,nums2[j]+sum1-sum2);
                    sum2+=nums2[j]-p;
                    j++;
                }
                ope++;
            }
        }
        return ope;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1775_EqualSumArraysWithMinimumNumberOfOperationsTest.java`](../../../../../../test/java/leetcode/arrays/lc_1775_equal_sum_arrays_with_minimum_number_of_operations/java/Solution1775_EqualSumArraysWithMinimumNumberOfOperationsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

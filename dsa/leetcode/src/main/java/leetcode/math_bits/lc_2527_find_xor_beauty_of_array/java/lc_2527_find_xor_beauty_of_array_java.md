<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2527 — Find Xor-Beauty of Array

### *Bit Manipulation & Math · Array, Math, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2527** | 🟡 Medium | Array, Math, Bit Manipulation | [`Solution2527_FindXorBeautyOfArray_Approach1.java`](./Solution2527_FindXorBeautyOfArray_Approach1.java) · [`Solution2527_FindXorBeautyOfArray_Approach2.java`](./Solution2527_FindXorBeautyOfArray_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-xor-beauty-of-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`.

The **effective value** of three indices `i`, `j`, and `k` is defined as `((nums[i] | nums[j]) & nums[k])`.

The **xor-beauty** of the array is the XORing of **the effective values of all the possible triplets** of indices `(i, j, k)` where `0 <= i, j, k < n`.

Return _the xor-beauty of_ `nums`.

**Note** that:

  * `val1 | val2` is bitwise OR of `val1` and `val2`.
  * `val1 & val2` is bitwise AND of `val1` and `val2`.



**Example 1:**
    
    
    **Input:** nums = [1,4]
    **Output:** 5
    **Explanation:** 
    The triplets and their corresponding effective values are listed below:
    - (0,0,0) with effective value ((1 | 1) & 1) = 1
    - (0,0,1) with effective value ((1 | 1) & 4) = 0
    - (0,1,0) with effective value ((1 | 4) & 1) = 1
    - (0,1,1) with effective value ((1 | 4) & 4) = 4
    - (1,0,0) with effective value ((4 | 1) & 1) = 1
    - (1,0,1) with effective value ((4 | 1) & 4) = 4
    - (1,1,0) with effective value ((4 | 4) & 1) = 0
    - (1,1,1) with effective value ((4 | 4) & 4) = 4 
    Xor-beauty of array will be bitwise XOR of all beauties = 1 ^ 0 ^ 1 ^ 4 ^ 1 ^ 4 ^ 0 ^ 4 = 5.

**Example 2:**
    
    
    **Input:** nums = [15,45,20,2,34,35,5,44,32,30]
    **Output:** 34
    **Explanation:** The xor-beauty of the given array is 34.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: LeetCode 2527: Find Xor-Beauty of Array — [`Solution2527_FindXorBeautyOfArray_Approach1.java`](./Solution2527_FindXorBeautyOfArray_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

The XOR Beauty of an array can be simplified to the XOR of all its elements.

The key property of XOR is:

x ^ x = 0

and:

x ^ 0 = x

After simplifying the XOR Beauty expression, every number contributes exactly once to the final result. Therefore, we only need to XOR all elements of nums.

**Approach**

<!-- Describe your approach to solving the problem. -->
Approach
Initialize x = 0.
Traverse through every element of nums.
XOR each element with x.
Return x as the XOR Beauty.
For example, for:

nums = [1, 2, 3]

we calculate:

0 ^ 1 ^ 2 ^ 3 = 0

So the answer is 0.

**Complexity**

Time complexity: O(n)
Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/find-xor-beauty-of-array/solutions/8492624/)_

```java
import java.util.*;

public class Solution2527_FindXorBeautyOfArray_Approach1 {
    public int xorBeauty(int[] nums) {
        int x=0;
        for(int i=0;i<nums.length;i++){
            x^=nums[i];
        }return x;
    }
}
```

### 💡 Approach 2: Amazing solution to the problem — [`Solution2527_FindXorBeautyOfArray_Approach2.java`](./Solution2527_FindXorBeautyOfArray_Approach2.java)

#### 📝 Explanation

**Intuition**

My first intuition to the problem was brute using three pointers and travel one by one untill one pointer reaches the end .
but oberving the everall ans and also trying to understand how bits would work since and operation yeilds the bits that are same (set bits ).

**Approach**

just get xor off all the elements in the array .and that would work as your result.
also calculate the total number of perm that can formed that is nums.lenth to power three.in the required as given the constraint not needed but when constraints would be  more and to store them somewhere we would require that as well.

**Complexity**

- Time complexity:
O(N)

- Space complexity:
O(1) constant space complexcity

_Explanation source: [original post](https://leetcode.com/problems/find-xor-beauty-of-array/solutions/6345039/)_

```java
import java.util.*;

public class Solution2527_FindXorBeautyOfArray_Approach2 {
    public int xorBeauty(int[] nums) {
        // int n = nums.length;
        // int len = pow(n,3);
        // int[] XorBeauty = new int[len];
        // int i = 0;
        // int j = 0;
        // int k = 0;
        // int index = 0;
        
        // while(i < nums.length) {
        //     j = 0;
        //     while(j < nums.length) {
        //         k = 0;
        //         while(k < nums.length) {
        //             XorBeauty[index] = (nums[i] | nums[j]) & nums[k];
        //             index++;
        //             k++;
        //         }
        //         j++;
        //     }
        //     i++;
        // }
        
        // int result = XorBeauty[0];
        // for(int x = 1; x < index; x++) {
        //     result ^= XorBeauty[x];
        // }
        
        // return result;
        
        // when obserbed carefully as well as applying a bit of logic rather thinking 
        // brute force idea the result comes out be the the xor of the array elements 
        // itself. eg [1,4]1&4 will always be 0,the unequal bits anyways to become zero .
        // there fore the final numberscome to be the array elements xor itself.

        int result=0;
        for(int num :nums){
            result^=num;
        }
        return result;
        
    }
    
    private int pow(int x,int n) {
        if (n == 0) return 1;
        
        long N = n; 
        if (N < 0) {
            x = 1 / x;
            N = -N;
        }
        
        double result = 1;
        while (N > 0) {
            if ((N & 1) == 1) { 
                result *= x;
            }
            x *= x; 
            N >>= 1; 
        }
        return (int)result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2527_FindXorBeautyOfArray_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2527_find_xor_beauty_of_array/java/Solution2527_FindXorBeautyOfArray_Approach1Test.java)
- [`Solution2527_FindXorBeautyOfArray_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2527_find_xor_beauty_of_array/java/Solution2527_FindXorBeautyOfArray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

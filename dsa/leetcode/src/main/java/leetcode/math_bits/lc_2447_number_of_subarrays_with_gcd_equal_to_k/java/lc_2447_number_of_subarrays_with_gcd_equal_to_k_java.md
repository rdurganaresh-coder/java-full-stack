<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2447 — Number of Subarrays With GCD Equal to K

### *Bit Manipulation & Math · Array, Math, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2447** | 🟡 Medium | Array, Math, Number Theory | [`Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach1.java`](./Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach1.java) · [`Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach2.java`](./Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach2.java) · [`Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach3.java`](./Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-subarrays-with-gcd-equal-to-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` and an integer `k`, return _the number of**subarrays** of _`nums` _where the greatest common divisor of the subarray's elements is_`k`.

A **subarray** is a contiguous non-empty sequence of elements within an array.

The **greatest common divisor of an array** is the largest integer that evenly divides all the array elements.

**Example 1:**
    
    
    **Input:** nums = [9,3,1,2,6,3], k = 3
    **Output:** 4
    **Explanation:** The subarrays of nums where 3 is the greatest common divisor of all the subarray's elements are:
    - [9,_**3**_ ,1,2,6,3]
    - [9,3,1,2,6,_**3**_]
    - [_**9,3**_ ,1,2,6,3]
    - [9,3,1,2,_**6,3**_]
    

**Example 2:**
    
    
    **Input:** nums = [4], k = 7
    **Output:** 0
    **Explanation:** There are no subarrays of nums where 7 is the greatest common divisor of all the subarray's elements.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i], k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 2447 — [`Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach1.java`](./Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach1.java)

```java
import java.util.*;

public class Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach1 {
    public int subarrayGCD(int[] arr, int k) {
        int count = 0;
        for (int sp = 0; sp < arr.length; sp++) {
            int ans = 0;
            for (int ep = sp; ep < arr.length; ep++) {
                ans = gcd(ans, arr[ep]);
                if (ans < k) {
                    break;
                }
                if (ans == k) {
                    count++;
                }
            }
        }
        return count;
    }

    int gcd(int a, int b) {
        if (a == 0) {
            return b;
        }
        int temp = gcd(b % a, a);
        return temp;
    }
}
```

### 💡 Approach 2: Java — [`Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach2.java`](./Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-subarrays-with-gcd-equal-to-k/solutions/7226564/)_

```java
import java.util.*;

public class Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach2 {
    public static int gcd(int a, int b){
        // int min = Math.min(a, b);
        // for(int i=min; i>=2; i--){
        //     if(a%i==0 & b%i==0) return i;
        // }
        // return 1;
        if(a==0) return b;
        return gcd(b%a, a);
    }
    public int subarrayGCD(int[] nums, int k) {
        int count = 0;
        for(int i=0; i<nums.length; i++){
            int g = nums[i];
            for(int j=i; j<nums.length; j++){
                g = gcd(g, nums[j]);
                if(g == k) count++;
            }
        }
        return count;
    }
}
```

### 💡 Approach 3: Number of Subarrays Where GCD Equals K — [`Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach3.java`](./Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We are given an array and a target GCD k.
The goal is to count all subarrays where the GCD of the subarray elements equals k.

My initial thought was that we could generate all subarrays and compute their GCDs efficiently while traversing. If at any point the GCD becomes less than k, there's no need to continue that subarray further, since GCD can't increase as we extend a subarray.

**Approach**

<!-- Describe your approach to solving the problem. -->
- Iterate through all possible starting points of subarrays.

- For each start index i, initialize a variable ans to 0.

- Extend the subarray to index j and compute the running GCD using a helper gcd() function.

- If at any point the GCD equals k, increment the counter.

- If the GCD drops below k, break out of the inner loop early for efficiency.

- Return the total count.

- The gcd() function uses a recursive version of the Euclidean algorithm.

**Complexity**

- Time complexity: O(n^2*log(max(nums)))

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-subarrays-with-gcd-equal-to-k/solutions/6970223/)_

```java
import java.util.*;

public class Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach3 {
    private static int gcd(int a, int b){
        if(a==0){
            return b;
        }
        int temp = gcd(b%a, a);
    return temp;
    }
    public int subarrayGCD(int[] nums, int k) {
        int n = nums.length;
        int count = 0;
        for(int i=0; i<n; i++){
            int ans = 0;
            for(int j=i; j<n; j++){
                ans = gcd(ans, nums[j]);
                if(ans == k){
                    count++;
                }
                if(ans<k){
                    break;
                }
            }
        }
    return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2447_number_of_subarrays_with_gcd_equal_to_k/java/Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach1Test.java)
- [`Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2447_number_of_subarrays_with_gcd_equal_to_k/java/Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach2Test.java)
- [`Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2447_number_of_subarrays_with_gcd_equal_to_k/java/Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

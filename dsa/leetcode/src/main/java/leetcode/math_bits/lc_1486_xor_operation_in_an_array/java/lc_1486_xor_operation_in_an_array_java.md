<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1486 — XOR Operation in an Array

### *Bit Manipulation & Math · Math, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1486** | 🟢 Easy | Math, Bit Manipulation | [`Solution1486_XorOperationInAnArray_Approach1.java`](./Solution1486_XorOperationInAnArray_Approach1.java) · [`Solution1486_XorOperationInAnArray_Approach2.java`](./Solution1486_XorOperationInAnArray_Approach2.java) | [Open Problem](https://leetcode.com/problems/xor-operation-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` and an integer `start`.

Define an array `nums` where `nums[i] = start + 2 * i` (**0-indexed**) and `n == nums.length`.

Return _the bitwise XOR of all elements of_ `nums`.

**Example 1:**
    
    
    **Input:** n = 5, start = 0
    **Output:** 8
    **Explanation:** Array nums is equal to [0, 2, 4, 6, 8] where (0 ^ 2 ^ 4 ^ 6 ^ 8) = 8.
    Where "^" corresponds to bitwise XOR operator.
    

**Example 2:**
    
    
    **Input:** n = 4, start = 3
    **Output:** 8
    **Explanation:** Array nums is equal to [3, 5, 7, 9] where (3 ^ 5 ^ 7 ^ 9) = 8.
    

**Constraints:**

  * `1 <= n <= 1000`
  * `0 <= start <= 1000`
  * `n == nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: 🧼 Simple & Clean Solution | 📘 Easy Explanation | ⚡ Efficient & Straightforward | 🥇 Beats 100% — [`Solution1486_XorOperationInAnArray_Approach1.java`](./Solution1486_XorOperationInAnArray_Approach1.java)

#### 📝 Explanation

**Intuition**

This problem asks us to create an array where each element follows the pattern `start + 2*i` (forming an arithmetic progression with difference 2), then compute the XOR of all elements. We need to generate the sequence and then apply the XOR operation across all values to get the final result.

**Approach**

We'll use a two-phase approach:
1. **Array generation**: Create an array where `nums[i] = start + 2*i` for i from 0 to n-1
2. **XOR accumulation**: Initialize result with the first element, then XOR with each subsequent element
3. **Sequential processing**: Process elements one by one to build up the final XOR result

The algorithm first builds the arithmetic sequence, then reduces it to a single value using the XOR operation. This approach is straightforward and clearly separates the generation and reduction phases.

**Complexity**

- Time complexity: $$O(n)$$
  We iterate through the array twice: once to generate values and once to compute XOR.

- Space complexity: $$O(n)$$
  We create an auxiliary array to store all n generated values.

_Explanation source: [original post](https://leetcode.com/problems/xor-operation-in-an-array/solutions/7143331/)_

```java
import java.util.*;

public class Solution1486_XorOperationInAnArray_Approach1 {
    public int xorOperation(int n, int start) {
        int result = start;
        for (int i = 1; i < n; i++) {
            result ^= start + 2 * i;
        }
        return result;
    }
}
```

### 💡 Approach 2: Beats 100% with constant time O(1) and constant space O(1). JAVA — [`Solution1486_XorOperationInAnArray_Approach2.java`](./Solution1486_XorOperationInAnArray_Approach2.java)

#### 📝 Explanation

Logic:
Since every 4 consecutive numbers for 1...n repeat a pattern i was trying to find one for every 4 consecutive even numbers starting at 2(2,4,6...n) and 4 consecutive odd starting at 1(1,3,5...n) and found one.
Now using some properties of XOR:
0^x = x
a^a = 0 which can be extended to a^b^c^a^b^c=0

Thus we can represent XOR of any four consecutive even number(lets say 8^10^12^14) as:

2^4^6^8^10^12^14 ^ 2^4^6

Similaly for 4 consecutive odd numbers irrespective of their start(lets say 9^11^13^15) can be written as:
1^3^5^7^9^11^13^15 ^ 1^3^5^7

Thus we end up finding the xor of just two numbers instead of iterating over each value.

For even numbers starting from 2
0^2->2 or [(n/2)%4=1] == **2**
2^4->6 or [(n/2)%4=2] == **n+2**
6^6->0 or [(n/2)%4=3] == **0**
0^8->8 or [(n/2)%4=0] == **n**

Similarly for odd:
1 -> 1 == **n**
1^3->2 == **2**
3^5 -> 7 == **n+2**
7^7 -> 0 == **0**

Now that you have the numbers and pattern you write the code easily in O(1) time and space. My code isnt that clear but you are more than welcome to add yours here.

_Explanation source: [original post](https://leetcode.com/problems/xor-operation-in-an-array/solutions/1119403/)_

```java
import java.util.*;

public class Solution1486_XorOperationInAnArray_Approach2 {
    public int xorOperation(int n, int start) {
        int result= 0;
        if(n==0 || n==1)
            return start;
        int end = start + 2*(n-1);
        int prevEnd = (start-2)<=0?0:(start-2);
        if(start%2==0){
            result = getEvenXor(end) ^ getEvenXor(prevEnd);
        
        }else{
            result = getOddXor(end) ^ getOddXor(prevEnd);
        }
        return result;
    }
    public int getEvenXor(int n){
        if(n==0)
            return 0;
        n=n/2;
        if (n % 4 == 0)
            return 2*n;
        if (n % 4 == 1)
            return 2;
        if (n % 4 == 2)
            return 2*(n + 1);
        return 0;
    
    }
    public int getOddXor(int n){
        int k =n;
        n = (n+1)/2; //Gets which odd number it is. (ith odd number=2*i-1, n=2*i+1 =>i=(n+1)/2)
        if(n%4==1)
            return k;
        if (n % 4 ==2)
            return 2;
        if (n % 4 == 3)
            return k+2;
        return 0;
    }
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1486_XorOperationInAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1486_xor_operation_in_an_array/java/Solution1486_XorOperationInAnArray_Approach1Test.java)
- [`Solution1486_XorOperationInAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1486_xor_operation_in_an_array/java/Solution1486_XorOperationInAnArray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

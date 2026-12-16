<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1073 — Adding Two Negabinary Numbers

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1073** | 🟡 Medium | Array, Math | [`Solution1073_AddingTwoNegabinaryNumbers.java`](./Solution1073_AddingTwoNegabinaryNumbers.java) | [Open Problem](https://leetcode.com/problems/adding-two-negabinary-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two numbers `arr1` and `arr2` in base **-2** , return the result of adding them together.

Each number is given in _array format_ : as an array of 0s and 1s, from most significant bit to least significant bit. For example, `arr = [1,1,0,1]` represents the number `(-2)^3 + (-2)^2 + (-2)^0 = -3`. A number `arr` in _array, format_ is also guaranteed to have no leading zeros: either `arr == [0]` or `arr[0] == 1`.

Return the result of adding `arr1` and `arr2` in the same format: as an array of 0s and 1s with no leading zeros.

**Example 1:**
    
    
    **Input:** arr1 = [1,1,1,1,1], arr2 = [1,0,1]
    **Output:** [1,0,0,0,0]
    **Explanation:** arr1 represents 11, arr2 represents 5, the output represents 16.
    

**Example 2:**
    
    
    **Input:** arr1 = [0], arr2 = [0]
    **Output:** [0]
    

**Example 3:**
    
    
    **Input:** arr1 = [0], arr2 = [1]
    **Output:** [1]
    

**Constraints:**

  * `1 <= arr1.length, arr2.length <= 1000`
  * `arr1[i]` and `arr2[i]` are `0` or `1`
  * `arr1` and `arr2` have no leading zeros

---

## ☕ Java Solutions

### 💡 Approach 1: easy code — [`Solution1073_AddingTwoNegabinaryNumbers.java`](./Solution1073_AddingTwoNegabinaryNumbers.java)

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

_Explanation source: [original post](https://leetcode.com/problems/adding-two-negabinary-numbers/solutions/7210394/)_

```java
import java.util.*;

public class Solution1073_AddingTwoNegabinaryNumbers {
    public int[] addNegabinary(int[] arr1, int[] arr2) {
        LinkedList<Integer> res = new LinkedList<>();
        int i = 1, carry = 0;
        while( i <= arr1.length || i <= arr2.length || carry != 0){
            int a = arr1.length - i > -1 ? arr1[arr1.length - i] : 0;
            int b = arr2.length - i > -1 ? arr2[arr2.length - i] : 0;
            if( a + b - carry >= 0){
                res.addFirst((a  + b - carry) % 2);
                carry = ( a  + b - carry)  / 2;
            }else{
                res.addFirst(1);
                carry = -1;
            }
            i++;
        }
        int[] arr =  res.stream().dropWhile(x->x == 0).mapToInt(x->x).toArray();
        return arr.length > 0 ? arr : new int[]{0};
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1073_AddingTwoNegabinaryNumbersTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1073_adding_two_negabinary_numbers/java/Solution1073_AddingTwoNegabinaryNumbersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

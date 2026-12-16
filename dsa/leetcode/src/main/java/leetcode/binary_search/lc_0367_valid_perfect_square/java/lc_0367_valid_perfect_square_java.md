<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #367 — Valid Perfect Square

### *Binary Search · Math, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#367** | 🟢 Easy | Math, Binary Search | [`Solution0367_ValidPerfectSquare_Approach1.java`](./Solution0367_ValidPerfectSquare_Approach1.java) · [`Solution0367_ValidPerfectSquare_Approach2.java`](./Solution0367_ValidPerfectSquare_Approach2.java) · [`Solution0367_ValidPerfectSquare_Approach3.java`](./Solution0367_ValidPerfectSquare_Approach3.java) | [Open Problem](https://leetcode.com/problems/valid-perfect-square/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a positive integer num, return `true` _if_ `num` _is a perfect square or_ `false` _otherwise_.

A **perfect square** is an integer that is the square of an integer. In other words, it is the product of some integer with itself.

You must not use any built-in library function, such as `sqrt`.

**Example 1:**
    
    
    **Input:** num = 16
    **Output:** true
    **Explanation:** We return true because 4 * 4 = 16 and 4 is an integer.
    

**Example 2:**
    
    
    **Input:** num = 14
    **Output:** false
    **Explanation:** We return false because 3.742 * 3.742 = 14 and 3.742 is not an integer.
    

**Constraints:**

  * `1 <= num <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Valid Perfect Square | [Java] Most Optimal Solution | Beats 100% ✅✅ | Binary Serach — [`Solution0367_ValidPerfectSquare_Approach1.java`](./Solution0367_ValidPerfectSquare_Approach1.java)

#### 📝 Explanation

**Intuition**

This is a binary search problem in disguise - finding a number that when multiplied by itself, will equal **num**. You can imagine a sorted array that starts with 1 and consecutively increases until it reaches num. For problems like these, you need a left and right pointer, initiated at both ends, and keep shrinking the distance between them until either an answer is found or left is to the right of right.

**Approach**

We can use a binary search method, with left and right initialized at our bounds.

Left Bound: 1 (the smallest perfect square)

Right Bound: num (since any number greater than num squared will exceed num)

Now that we have our bounds, we are ready to **binary search**

For any binary search problem, we always want to first check if our target was found using mid (which is midSquare for this problem):

Notice the bounds of the problem, it allows num to be as high as $$2^{31}-1$$. If we deal with this simply using an integer value, this will cause innaccurate results for numbers as high as that due to **integer overflow**. To get around this, we have to convert the int to a **long**, which will allow our result to be as high as $$2^{63}-1$$, which is much higher than the upper bound of num.

Then, the if statement is self explanatory: If we found a number that when squared is num, it means it exists so we return **true**

Rest of the binary serach:

These deal with the case when midSquare isn't num.

If its higher than num, that means we need our range  to deal with smaller values so we set right to be lower and to mid - 1 to divide our search range by half.

Otherwise, we know its too low so we set left to be higher and to mid + 1 to once again divide our search by half.

However, we still have one more case to deal with: If the binary search is concluded and we dont find a perfect square of num.

This deals with the case when we never find a value that when squared is num, meaning num does not have a perfect square, so **false** should be returend
**Complexity**

- Time complexity: O(log n) [Binary Search]

- Space complexity: O(1) [Only extra space used were variables]

_Explanation source: [original post](https://leetcode.com/problems/valid-perfect-square/solutions/6648141/)_

```java
import java.util.*;

public class Solution0367_ValidPerfectSquare_Approach1 {
    public boolean isPerfectSquare(int num) {
        //Pointers for Binary Search
        int left = 1, right = num;
        //Binary Search
        while (left <= right) {
            int mid = (left + right)/2;
            // Necessary to prevent innacurate results for large numbers
            long midSquare = (long) mid * mid;
            //We found our perfect square, return true
            if (midSquare == num) return true;
            //We did not find our target, adjust the pointers
            else if (midSquare > num) right = mid - 1;
            else {
                left = mid + 1;
            }
        }
        //We went through the whole loop and never found a perfect square, so there is none
        return false;
    }
}
```

### 💡 Approach 2: ✅ Fastest Solution | Unique Mathematical Solution | 0 ms runtime | Beat 100% 🚀🌟 — [`Solution0367_ValidPerfectSquare_Approach2.java`](./Solution0367_ValidPerfectSquare_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
As we have to check square root without using sqrt, **Newton-Rapshson Method** is an efficient way to do so.

It is also called as **Babylonian Method**

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: **O(logn)**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:**O(1)**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/valid-perfect-square/solutions/6269100/)_

```java
import java.util.*;

public class Solution0367_ValidPerfectSquare_Approach2 {
    public boolean isPerfectSquare(long long num) {
        long x = num;
        while (x * x > num) {
            x = (x + num / x) / 2;
        }
        return x * x == num;
        
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0367_ValidPerfectSquare_Approach3.java`](./Solution0367_ValidPerfectSquare_Approach3.java)

```java
import java.util.*;

public class Solution0367_ValidPerfectSquare_Approach3 {
    public boolean isPerfectSquare(int num) {

        long left = 1;
        long right = num;
        while (left <= right) {

            long mid = (left + right) / 2;
            if (mid * mid == num) {
                return true;
            } else if (mid * mid > num) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }

        }        

        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0367_ValidPerfectSquare_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0367_valid_perfect_square/java/Solution0367_ValidPerfectSquare_Approach1Test.java)
- [`Solution0367_ValidPerfectSquare_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0367_valid_perfect_square/java/Solution0367_ValidPerfectSquare_Approach2Test.java)
- [`Solution0367_ValidPerfectSquare_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0367_valid_perfect_square/java/Solution0367_ValidPerfectSquare_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

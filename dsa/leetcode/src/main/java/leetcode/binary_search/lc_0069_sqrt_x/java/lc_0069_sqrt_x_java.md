<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #69 — Sqrt(x)

### *Binary Search · Math, Binary Search, Newton's Method*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#69** | 🟢 Easy | Math, Binary Search, Newton's Method | [`Solution0069_SqrtX_Approach1.java`](./Solution0069_SqrtX_Approach1.java) · [`Solution0069_SqrtX_Approach2.java`](./Solution0069_SqrtX_Approach2.java) | [Open Problem](https://leetcode.com/problems/sqrtx/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a non-negative integer `x`, return _the square root of_`x` _rounded down to the nearest integer_. The returned integer should be **non-negative** as well.

You **must not use** any built-in exponent function or operator.

  * For example, do not use `pow(x, 0.5)` in c++ or `x ** 0.5` in python.



**Example 1:**
    
    
    **Input:** x = 4
    **Output:** 2
    **Explanation:** The square root of 4 is 2, so we return 2.
    

**Example 2:**
    
    
    **Input:** x = 8
    **Output:** 2
    **Explanation:** The square root of 8 is 2.82842..., and since we round it down to the nearest integer, 2 is returned.
    

**Constraints:**

  * `0 <= x <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】binary search & bit manipulation solution — [`Solution0069_SqrtX_Approach1.java`](./Solution0069_SqrtX_Approach1.java)

#### 📝 Explanation

**Solution Video Link**

**[⭐️ 69. Sqrt(X) video is available from here](https://youtu.be/NNRbTYhgBjA)**

**You can understand my solution with visualization and I have more +450 including System Design videos for technical interviews. Check it out!!**

Thank you for your support!

---

**Approach**

Brute force solution

---

**Solution1: Understanding the Core of the Problem**

The original problem can be stated as:

“Compute the square root of a non-negative integer x, and return only the integer part (rounded down).”

Examples:

We can reframe this problem as:

This new formulation is crucial—it sets the stage for a **binary search** solution.

---

**Why Not Just Use a Linear Search?**

**The Search Space is Finite**

We know the square root of x must lie between 0 and x.
In fact, for x >= 2, we can safely limit our search to the range 1 to x // 2, because (x // 2)^2 will already exceed x.

So we have a finite, well-bounded range to search.

**The Key Insight: Monotonicity**

Here’s the most important observation:

---

⭐️ Points

As m increases, m^2 also increases(monotonicity).
If m^2 < x, we need to try a larger m.
If m^2 > x, we try a smaller m.

---

This behavior is monotonic, meaning we can eliminate half of the search space at each step—perfect for binary search.

**Complexity**

- Time complexity: $$O(log x)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Solution2**

Look at this.

When I looked at the binary representation, I thought maybe I could solve it by checking only the right half of the bits, so I tried it out just out of curiosity.

Let's think about `8`.

Since this is a square root problem, we want to find the bit position corresponding to half the number of bits — because we’ll be squaring values. The method is simple: count the number of bits from the right up to the leftmost 1 bit.

Next, since the total number of bits might be odd, we start from the (bit length + 1) // 2 position just to be safe. From there, we gradually set each bit to 1, starting from the higher bits down to the lower ones. Each time we set a bit, we square the result — if the square exceeds x, we reset that bit back to 0 and move to the next lower bit. We repeat this process until all relevant bits have been tested.

Since this algorithm checks from the higher bits down, the moment the squared result becomes less than or equal to x, we know we've found the correct answer. This is similar to what we did in Solution 1 — remember how we returned the value when the square was less than or equal to x.

**How it works**

We create `res` with `0`.

Change to 1

We reset 1 to 0

But how can we reset 1 to 0? We use one of **xor properties**.

When both bits are 1 at the same position, the result becomes 0 — this means the XOR operator (^) acts as a toggle. It flips the bit: 1 becomes 0, and 0 becomes 1.

Next

We keep 1 at index 1. Next

We reset 1 at index 0 to 0.

We found the target number.

---

Thank you for reading my post.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

_Explanation source: [original post](https://leetcode.com/problems/sqrtx/solutions/7059130/)_

```java
import java.util.*;

public class Solution0069_SqrtX_Approach1 {
    public int mySqrt(int x) {
        if (x < 2) return x;

        int left = 1, right = x / 2;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            long square = (long) mid * mid;

            if (square == x) {
                return mid;
            } else if (square < x) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return right;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0069_SqrtX_Approach2.java`](./Solution0069_SqrtX_Approach2.java)

```java
import java.util.*;

public class Solution0069_SqrtX_Approach2 {
    public int mySqrt(int x) {
        
        // Linear search way -> loop through for all nums till x
        // then see if their square <= x

        // Binary Search way -> we can optimise our approach by observing
        // that nums till x are sorted

        int left = 0;
        int right = x;
        int mid = 0;
        int probableAns = 0;

        while(left <= right){
            mid = left + (right-left)/2;
            if((long)mid*mid <= (long)x){
                probableAns = mid;
                // let's see if we can find a bigger num
                left = mid+1;
            }
            else if((long)mid*mid > (long)x){
                right = mid-1;
            }
        }

        return probableAns;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0069_SqrtX_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0069_sqrt_x/java/Solution0069_SqrtX_Approach1Test.java)
- [`Solution0069_SqrtX_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0069_sqrt_x/java/Solution0069_SqrtX_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

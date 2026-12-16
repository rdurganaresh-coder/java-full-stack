<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1359 — Count All Valid Pickup and Delivery Options

### *Dynamic Programming · Math, Dynamic Programming, Combinatorics*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1359** | 🔴 Hard | Math, Dynamic Programming, Combinatorics | [`Solution1359_CountAllValidPickupAndDeliveryOptions.java`](./Solution1359_CountAllValidPickupAndDeliveryOptions.java) | [Open Problem](https://leetcode.com/problems/count-all-valid-pickup-and-delivery-options/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given `n` orders, each order consists of a pickup and a delivery service.

Count all valid pickup/delivery possible sequences such that delivery(i) is always after of pickup(i). 

Since the answer may be too large, return it modulo 10^9 + 7.

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** 1
    **Explanation:** Unique order (P1, D1), Delivery 1 always is after of Pickup 1.
    

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** 6
    **Explanation:** All possible orders: 
    (P1,P2,D1,D2), (P1,P2,D2,D1), (P1,D1,P2,D2), (P2,P1,D1,D2), (P2,P1,D2,D1) and (P2,D2,P1,D1).
    This is an invalid order (P1,D2,P2,D1) because Pickup 2 is after of Delivery 2.
    

**Example 3:**
    
    
    **Input:** n = 3
    **Output:** 90
    

**Constraints:**

  * `1 <= n <= 500`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1359_CountAllValidPickupAndDeliveryOptions.java`](./Solution1359_CountAllValidPickupAndDeliveryOptions.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Comprehensive Guide to Solving "Count All Valid Pickup and Delivery Options": Dynamic Programming, Recursion, and Math Approaches**

**Introduction & Problem Statement**

Greetings, aspiring problem solvers! Today we\'ll unravel an intriguing combinatorial problem that revolves around orders, pickups, and deliveries\u2014aptly named **Count All Valid Pickup and Delivery Options**. The problem hands you `n` orders, each consisting of a pickup and delivery service. Your goal is to figure out the number of valid pickup and delivery sequences such that the delivery of each order `i` occurs after its corresponding pickup.

**Key Concepts and Constraints**

**What Makes this Problem Unique?**

1. **Pairing**:
   Each order contains a pair of services: a pickup (P) and a delivery (D). For order `i`, the pickup is denoted as `P_i` and the delivery as `D_i`.

2. **Order Matters**:
   The sequences are sensitive to the order. `(P1, D1, P2, D2)` is considered different from `(P2, D2, P1, D1)`.

3. **Constraints**:
   - `n` ranges between 1 and 500.

---

**Strategies to Tackle the Problem: A Three-Pronged Approach**

**Live Coding 3-in-1 & Explaining**

**Method 1: Dynamic Programming**

**What is Dynamic Programming (DP)?**

Think of Dynamic Programming as a way to build a solution step-by-step, just like building a LEGO tower. You start with one block and then keep adding more to get the final shape. In a similar way, you start with a simple problem, solve it, and use that solution to solve more complex problems.

**Detailed Steps**

**Step 1: Setting a Starting Point (Base Case)**

- **Why do we start with `count = 1`?**
  - Imagine you have just one order. This order has one pickup (P1) and one delivery (D1). The only rule is that the delivery (D1) must come after the pickup (P1). This gives you just one way to arrange this order: (P1, D1). So, you start your count at 1.

**Step 2: Building Up the Solution (Iterative Computation)**

- **Why do we start the loop from 2?**
  - You\'ve already solved the problem for 1 order. Now you start adding more orders into the mix, one at a time, starting from the second order.

- **What\'s the deal with `2i - 1` and `i`?**
  - Let\'s say you\'re at the `i-th` order. You would have `i` pickups and `i` deliveries, making it `2i` positions in total.
  - Now, when you\'re adding the pickup (Pi) for the `i-th` order, you can put it anywhere except at the end. That\'s `2i - 1` choices for Pi.
  - For Di, you only have `i` choices, because it must come after Pi.

- **How do we update `count`?**
  - Multiply your current count by `(2i - 1) * i` to get the new count. This gives you the total number of sequences for `i` orders.

**Step 3: The Final Answer**

- **How do you get the final answer?**
  - After you\'ve gone through all the orders, the value in `count` will be the total number of valid sequences. Return this value.

**Time and Space Complexity**

- **Time Complexity**: The solution is speedy; it only takes linear time (`O(n)`).

- **Space Complexity**: We don\'t use much extra space; just one variable (`count`). So the space complexity is `O(1)` or constant.

**Clarification for the Formula `(2i - 1) * i`**

- **Why `(2i - 1) * i`?**
  - Think of it this way: for each new order, you have a "slot" for pickup and a "slot" for delivery. The pickup can go in `2i - 1` places, and the delivery in `i` places. You can think of these as dimensions: `2i - 1` for the width and `i` for the height. The total area or number of possibilities is the width multiplied by the height, which is `(2i - 1) * i`.

**Code Dynamic Programming**

---

**Method 2: Recursion with Memoization**

**The Sophistication of Memoization**

Memoization is an elegant technique that enhances the efficiency of recursive algorithms by storing the results of costly function calls. Imagine having a smart notebook that instantly provides answers to questions you\'ve already solved; that\'s what memoization does for your code.

**A Comprehensive Step-by-Step Guide**

**Step 1: Create a Memoization Dictionary**

- **Why Use a Dictionary Called `memo`?**
  - The `memo` dictionary serves as a caching mechanism. It stores the number of valid sequences for a given `n` to avoid recalculating them repeatedly.

**Step 2: Base Case**

- **Why Is the Base Case `n = 1`?**
  - When `n = 1`, there is only a single pair of pickup and delivery. There\'s just one way to sequence this pair\u2014by picking up first and then delivering. Hence, for `n = 1`, there is only one valid sequence.

**Step 3: Recursive Calls Augmented with Memoization**

- **What Happens During the Recursive Calls?**
  - The function calls itself with `n - 1` as the argument.
  - Before diving deeper into recursion, it checks if the result for this `n` is already in `memo`. If so, it returns the stored result.
  - If not, it calculates the number of valid sequences for this `n` using the formula `count = countOrders(n - 1) * (2 * n - 1) * n` and then stores this result in `memo`.

**Step 4: Return the Final Answer**

- **How Do We Get to the Final Answer?**
  - The `memo` dictionary will contain the number of valid sequences for the initial `n`. You simply return this value as the final result.

**Time and Space Complexity Analysis**

- **Time Complexity**: `O(n)`
  Each unique value of `n` is calculated only once, and each calculation is done in constant time.

- **Space Complexity**: `O(n)`
  The memoization dictionary stores up to `n` unique entries, making the space complexity linear.

**Code Recursion with Memoization**

---

**Method 3: The Mathematical Approach**

**The Majesty of Mathematics**

Mathematics is like a teleportation device in the world of algorithms. It can directly take you to the solution, bypassing the need for iterative calculations or recursion.

**A Thorough Step-by-Step Guide**

**Step 1: Calculating Factorial and Power**

- **Why Calculate `(2n)!` and `2^n`?**
  - The number of valid sequences can be directly derived using combinatorial mathematics. The formula involves `(2n)!` as well as `2^n`.

**Step 2: Final Calculation and Return**

- **How Is the Final Result Calculated?**
  - The number of valid sequences is given by the formula `(2n)! / 2^n`. This can be calculated using modulo arithmetic to keep the numbers manageable.

**Time and Space Complexity Analysis**

- **Time Complexity**: `O(n)`
  Calculating `(2n)!` involves `O(n)` operations.

- **Space Complexity**: `O(1)`
  The space complexity is constant as we only use a few variables to store intermediate and final results.

**Code Mathematical**

**Performance**

| Language  | Time (ms) | Space (MB)  | Method      |
|-----------|-----------|-------------|-------------|
| Rust      | 0 ms      | 2.2 MB      | DP         |
| Java      | 0 ms      | 39.5 MB     | DP          |
| C++       | 0 ms      | 6.1 MB      | DP          |
| Go        | 1 ms      | 1.9 MB      | DP          |
| PHP       | 6 ms      | 18.8 MB     | DP          |
| Python    | 26 ms     | 16.1 MB     | DP          |
| C#        | 26 ms     | 26.8 MB     | DP          |
| Python    | 33 ms     | 16.4 MB     | Recursion   |
| Python    | 34 ms     | 16.3 MB     | Math        |
| JavaScript| 50 ms     | 42.2 MB     | DP          |

**Live Coding DP & Memo in Go**

**Code Highlights and Best Practices**

- All three methods\u2014Dynamic Programming, Recursion with Memoization, and the Mathematical Approach\u2014provide different lenses through which to examine the problem, enhancing your understanding and skills.
- Dynamic Programming is straightforward, building upon an initial base case.
- Recursion with Memoization avoids redundant calculations by storing past results.
- The Mathematical Approach directly computes the answer using combinatorics, reducing the algorithmic complexity.

By mastering these techniques, you\'ll be well-equipped to tackle similar combinatorial problems that require counting the number of possible sequences or combinations.

_Explanation source: [original post](https://leetcode.com/problems/count-all-valid-pickup-and-delivery-options/solutions/4024280/)_

```java
import java.util.*;

public class Solution1359_CountAllValidPickupAndDeliveryOptions {
    public int countOrders(int n) {
        int MOD = (int) 1e9 + 7;
        int slots = 2*n;
        long res = 1;

        while(slots > 0){
            int valid_choices = slots*(slots - 1)/2;
            res = (res * valid_choices) % MOD;
            slots -= 2;
        }
        return (int)res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1359_CountAllValidPickupAndDeliveryOptionsTest.java`](../../../../../../test/java/leetcode/dp/lc_1359_count_all_valid_pickup_and_delivery_options/java/Solution1359_CountAllValidPickupAndDeliveryOptionsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1475 — Final Prices With a Special Discount in a Shop

### *Stacks & Queues · Array, Stack, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1475** | 🟢 Easy | Array, Stack, Monotonic Stack | [`Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach1.java`](./Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach1.java) · [`Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach2.java`](./Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach2.java) · [`Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach3.java`](./Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach3.java) | [Open Problem](https://leetcode.com/problems/final-prices-with-a-special-discount-in-a-shop/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `prices` where `prices[i]` is the price of the `i^th` item in a shop.

There is a special discount for items in the shop. If you buy the `i^th` item, then you will receive a discount equivalent to `prices[j]` where `j` is the minimum index such that `j > i` and `prices[j] <= prices[i]`. Otherwise, you will not receive any discount at all.

Return an integer array `answer` where `answer[i]` is the final price you will pay for the `i^th` item of the shop, considering the special discount.

**Example 1:**
    
    
    **Input:** prices = [8,4,6,2,3]
    **Output:** [4,2,4,2,3]
    **Explanation:** 
    For item 0 with price[0]=8 you will receive a discount equivalent to prices[1]=4, therefore, the final price you will pay is 8 - 4 = 4.
    For item 1 with price[1]=4 you will receive a discount equivalent to prices[3]=2, therefore, the final price you will pay is 4 - 2 = 2.
    For item 2 with price[2]=6 you will receive a discount equivalent to prices[3]=2, therefore, the final price you will pay is 6 - 2 = 4.
    For items 3 and 4 you will not receive any discount at all.
    

**Example 2:**
    
    
    **Input:** prices = [1,2,3,4,5]
    **Output:** [1,2,3,4,5]
    **Explanation:** In this case, for all items, you will not receive any discount at all.
    

**Example 3:**
    
    
    **Input:** prices = [10,1,1,6]
    **Output:** [9,0,1,6]
    

**Constraints:**

  * `1 <= prices.length <= 500`
  * `1 <= prices[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach1.java`](./Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach1.java)

```java
import java.util.*;

public class Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach1 {

    public int[] finalPrices(int[] prices) {
        int n = prices.length;
        // Create a copy of original prices array to store discounted prices
        int[] result = prices.clone();

        for (int i = 0; i < n; i++) {
            // Look for first smaller or equal price that comes after current item
            for (int j = i + 1; j < n; j++) {
                if (prices[j] <= prices[i]) {
                    // Apply discount by subtracting prices[j] from current price
                    result[i] = prices[i] - prices[j];
                    break;
                }
            }
        }

        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach2.java`](./Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach2.java)

```java
import java.util.*;

public class Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach2 {

    public int[] finalPrices(int[] prices) {
        // Create a copy of prices array to store discounted prices
        int[] result = prices.clone();

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < prices.length; i++) {
            // Process items that can be discounted by current price
            while (!stack.isEmpty() && prices[stack.peek()] >= prices[i]) {
                // Apply discount to previous item using current price
                result[stack.pop()] -= prices[i];
            }
            // Add current index to stack
            stack.add(i);
        }

        return result;
    }
}
```

### 💡 Approach 3: 😼 O(n) Monotonic Stack; 4 APPROACHES; Beats 💯%; Java | Python | JavaScript | C++ — [`Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach3.java`](./Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach3.java)

#### 📝 Explanation

**Contents**

- [#1 Brute Force](#1-brute-force)
    - [Idea 1](#idea-1)
- [#2 Monotonic Stack (Built-in Stack)](#2-monotonic-stack-built-in-stack)
    - [Idea 2](#idea-2)
- [#3 Monotonic Stack (Array Stack)](#3-monotonic-stack-array-stack)
    - [Idea 3](#idea-3)
- [#4 Monotonic Stack + Clone](#4-monotonic-stack--clone)

**1 Brute Force**

For each index `i`, scan forward until a price `prices[j] <= prices[i]` is found and subtract it. If no such price exists, the item stays at its original price.

- **Time Complexity:** O(n²)
- **Space Complexity:** O(n)

Beginning from the brute force approach, we can make improvements based on the following ideas:

**Idea 1**

Brute force works for the constraints, but grows worse and worse the larger the constraints. For each index we're looking for the first price to the right that is smaller or equal to it, this is the classic "next smaller element" pattern. Instead of rescanning from scratch for every index, we can process the array once and keep a stack of indices whose discount hasn't been resolved yet. When a smaller or equal price shows up, it resolves the discount for every larger price still sitting on top of the stack.

_If you're unfamiliar with monotonic stacks, these problems are good practice for the same pattern:_
 - [496. Next Greater Element I](https://leetcode.com/problems/next-greater-element-i/description/)
 - [503. Next Greater Element II](https://leetcode.com/problems/next-greater-element-ii/description/)
 - [739. Daily Temperatures](https://leetcode.com/problems/daily-temperatures/description/)

I recommend the Geeks4Geeks article (I can't link it because of the Leetcode rules...)

**2 Monotonic Stack (Built-in Stack)**

We push indices onto a stack. Whenever the current price is less than or equal to the price at the index on top of the stack, that index has found its discount, so we pop it and apply it. Anything left on the stack after the loop never found a discount.

- **Time Complexity:** O(n)
- **Space Complexity:** O(n)

**Idea 2**

`Stack<Integer>` boxes every index into an `Integer` object on push and unboxes it on every comparison and pop. Since indices are just primitive ints and the maximum size is known upfront (`prices.length`), we can replace it with a plain `int[]` and a pointer `sp` tracking the top of the stack. Same logic, no boxing overhead.

**3 Monotonic Stack (Array Stack)**

- **Time Complexity:** O(n)
- **Space Complexity:** O(n)

**Idea 3**

Whatever is left on the stack at the end never found a discount, so its final price is just its original price, which is exactly what the trailing while loop copies over. Instead of correcting `r` afterwards, we can start `r` as a clone of `prices` upfront. Indices that get resolved get overwritten with the discounted price, and indices that stay on the stack already hold the correct, untouched value, no trailing loop needed.

**4 Monotonic Stack + Clone**

- **Time Complexity:** O(n)
- **Space Complexity:** O(n)

**IF YOU'VE READ SO FAR PLEASE UPVOTE**

_Please, it looks good on my resumé_

_Explanation source: [original post](https://leetcode.com/problems/final-prices-with-a-special-discount-in-a-shop/solutions/8463443/)_

```java
import java.util.*;

public class Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach3 {
    public int[] finalPrices(int[] prices) {
        int[] r = new int[prices.length];
        for(int i = 0; i < prices.length; i++) {
            int newPrice = prices[i];
            for(int j = i+1; j < prices.length; j++) {
                if(prices[j] <= prices[i]) {
                    newPrice -= prices[j];
                    break;
                }
            }
            r[i] = newPrice;
        }
        return r;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1475_final_prices_with_a_special_discount_in_a_shop/java/Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach1Test.java)
- [`Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1475_final_prices_with_a_special_discount_in_a_shop/java/Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach2Test.java)
- [`Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1475_final_prices_with_a_special_discount_in_a_shop/java/Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

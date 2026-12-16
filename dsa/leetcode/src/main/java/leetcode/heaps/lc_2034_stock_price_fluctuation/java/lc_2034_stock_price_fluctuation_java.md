<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2034 — Stock Price Fluctuation

### *Heaps & Priority Queues · Hash Table, Design, Heap (Priority Queue), Data Stream, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2034** | 🟡 Medium | Hash Table, Design, Heap (Priority Queue), Data Stream, Ordered Set | [`Solution2034_StockPriceFluctuation.java`](./Solution2034_StockPriceFluctuation.java) | [Open Problem](https://leetcode.com/problems/stock-price-fluctuation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a stream of **records** about a particular stock. Each record contains a **timestamp** and the corresponding **price** of the stock at that timestamp.

Unfortunately due to the volatile nature of the stock market, the records do not come in order. Even worse, some records may be incorrect. Another record with the same timestamp may appear later in the stream **correcting** the price of the previous wrong record.

Design an algorithm that:

  * **Updates** the price of the stock at a particular timestamp, **correcting** the price from any previous records at the timestamp.
  * Finds the **latest price** of the stock based on the current records. The **latest price** is the price at the latest timestamp recorded.
  * Finds the **maximum price** the stock has been based on the current records.
  * Finds the **minimum price** the stock has been based on the current records.



Implement the `StockPrice` class:

  * `StockPrice()` Initializes the object with no price records.
  * `void update(int timestamp, int price)` Updates the `price` of the stock at the given `timestamp`.
  * `int current()` Returns the **latest price** of the stock.
  * `int maximum()` Returns the **maximum price** of the stock.
  * `int minimum()` Returns the **minimum price** of the stock.



**Example 1:**
    
    
    **Input**
    ["StockPrice", "update", "update", "current", "maximum", "update", "maximum", "update", "minimum"]
    [[], [1, 10], [2, 5], [], [], [1, 3], [], [4, 2], []]
    **Output**
    [null, null, null, 5, 10, null, 5, null, 2]
    
    **Explanation**
    StockPrice stockPrice = new StockPrice();
    stockPrice.update(1, 10); // Timestamps are [1] with corresponding prices [10].
    stockPrice.update(2, 5);  // Timestamps are [1,2] with corresponding prices [10,5].
    stockPrice.current();     // return 5, the latest timestamp is 2 with the price being 5.
    stockPrice.maximum();     // return 10, the maximum price is 10 at timestamp 1.
    stockPrice.update(1, 3);  // The previous timestamp 1 had the wrong price, so it is updated to 3.
                              // Timestamps are [1,2] with corresponding prices [3,5].
    stockPrice.maximum();     // return 5, the maximum price is 5 after the correction.
    stockPrice.update(4, 2);  // Timestamps are [1,2,4] with corresponding prices [3,5,2].
    stockPrice.minimum();     // return 2, the minimum price is 2 at timestamp 4.
    

**Constraints:**

  * `1 <= timestamp, price <= 10^9`
  * At most `10^5` calls will be made **in total** to `update`, `current`, `maximum`, and `minimum`.
  * `current`, `maximum`, and `minimum` will be called **only after** `update` has been called **at least once**.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2034_StockPriceFluctuation.java`](./Solution2034_StockPriceFluctuation.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Interview process**

This problem is not so complicated for a leetcode perspective, so that\'s why it is considered as medium. For an interview, it may be a hard problem, because of many traps we can fall in.

**The easy trap to fall in**

Go directly to code the solution. There is actually two optimal solutions, and it all depends on ... clarifying questions.
For this problem, don\'t miss them.

One very important question to ask : "*How frequently may update be called compare to the max and min methods?*"

If the answer is (very unlikely) : update may be called billions of times while max and min may be called only once. Consider that we log all the stock price, but want to get the statistics only once a month, then the first solution will be the best approach.

If the answer is (very likely) : they will be all called approximately the same amount of time, then the second approach is the best.

In an interview, you will always be in the second scenario, because the first one is not interesting for an interview purpose (as we will see, it\'s just about sorting a list). But the fact that you ask will clearly show that you consider all possible cases.

**Get the current price**

This is the common part of the code, we just keep the last timestamp, and if a record is made with a timestamp which is equal or greater than the last timestamp, we update the value:

**List or PriorityQueue vs Map or Set**

This is a general thought about the best solution. Now we will need to store all the stock prices. We could store it as a list, or as a Map with occurrences.
Of course, when it comes to duplicate values for stock price, the Map will be better than the list in terms of space used, even if this does not improve the space complexity.

**If max and min are called a lot less than update**

In that case, we want to have the best time complexity for update(), and according to that, the best possible complexity for maximum and minimum.
So all we have to do here is to store all the stock prices, and sort them when max or min is called.

**ATTENTION: This solution will end to a Time Limit Exceeded in Leetcode**

In this case, the time complexity of the `update()` method is `O(1)` while `minimum()` and `maximum()` methods have a time complexity of `O(nlogn)` as we are sorting the values.

**If all methods are called approximately the same amount of time.**

Then the problem is not the same, we want to optimize the time complexity of each method, and not only the `update()` method. For example, using a TreeSet in Java will have a time complexity of `O(logn)` for each operation (search, add, remove, ...).
This could end up to a `O(logn)` time complexity for `update` and `O(1)` for minimum and maximum.

**Thought : Why isn\'t it an optimal solution in first scenario**

So to clarify, in the first scenario, we ended up with an `O(nlogn)` solution for min and max, and `O(1)` for update. Now considering that the `update` method will be called `n` times, why is this worst than the current approach which has a complexity of `logn`.
It\'s an other trap of time complexity calculation : calling with the same word (here `n`) things which are not the same. When we say max and min have a complexity of `O(nlogn)` we consider `n` as the number of distinct prices in the list, not the number of times you called the `update` method.
If we consider a scenario with a lot of duplicate, and a lot of updates for the same timestamp, then the number of times we call the `update` method will be significantly higher than what we call `n`.

The the solution for the second scenario is:

Here, the `update` method has a time complexity of : `O(1)` for the current price + `O(logn)` for removal + `O(logn)` for addition, which simplifies to `O(logn)`.
The `maximum` and `minimum` methods just look for the first and last element, so they have a time complexity of `O(1)`, same as `current`.

If anything is unclear, feel free to ask by commenting this post.

**Follow-up question**

Actually, an other clarifying question may come to an other solution, and the question is *How often will the maximum value be updated to a lower value, or the minimum value be updated to a higher value*.

If the answer is never, then I let you find the `O(1)` solution for each method. If the answer is almost never, then it may be a good idea to calculate the min and the max each time it is updated in the `update()` method. As the answer *never* or *almost never* will never be answered, then I will not share this solution here.

To be honest, you don\'t have to ask this question, think about time first, so no need to ask too much questions. But when the interviewer will ask you *Is there any way you could improve this algorithm*, then you can share about this scenario, and that in this case, you would calculate the min and max in `update()` directly, without the use of a `TreeSet`.

_Explanation source: [original post](https://leetcode.com/problems/stock-price-fluctuation/solutions/1905632/)_

```java
import java.util.*;

public class Solution2034_StockPriceFluctuation {
    class StockPrice {
    
        public StockPrice() {
            
        }
        
        public void update(int timestamp, int price) {
            
        }
        
        public int current() {
            
        }
        
        public int maximum() {
            
        }
        
        public int minimum() {
            
        }
    }
    
    /**
     * Your StockPrice object will be instantiated and called as such:
     * StockPrice obj = new StockPrice();
     * obj.update(timestamp,price);
     * int param_2 = obj.current();
     * int param_3 = obj.maximum();
     * int param_4 = obj.minimum();
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2034_StockPriceFluctuationTest.java`](../../../../../../test/java/leetcode/heaps/lc_2034_stock_price_fluctuation/java/Solution2034_StockPriceFluctuationTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

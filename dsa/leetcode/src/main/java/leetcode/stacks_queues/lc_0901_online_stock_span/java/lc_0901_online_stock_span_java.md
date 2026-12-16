<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #901 — Online Stock Span

### *Stacks & Queues · Stack, Design, Monotonic Stack, Data Stream*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#901** | 🟡 Medium | Stack, Design, Monotonic Stack, Data Stream | [`Solution0901_OnlineStockSpan_Approach1.java`](./Solution0901_OnlineStockSpan_Approach1.java) · [`Solution0901_OnlineStockSpan_Approach2.java`](./Solution0901_OnlineStockSpan_Approach2.java) · [`Solution0901_OnlineStockSpan_Approach3.java`](./Solution0901_OnlineStockSpan_Approach3.java) | [Open Problem](https://leetcode.com/problems/online-stock-span/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design an algorithm that collects daily price quotes for some stock and returns **the span** of that stock's price for the current day.

The **span** of the stock's price in one day is the maximum number of consecutive days (starting from that day and going backward) for which the stock price was less than or equal to the price of that day.

  * For example, if the prices of the stock in the last four days are `[7,2,1,2]` and the price of the stock today is 2, then the span of today is 4 because starting from today, the price of the stock was less than or equal to 2 for 4 consecutive days.
  * Also, if the prices of the stock in the last four days is `[7,34,1,2]` and the price of the stock today is `8`, then the span of today is `3` because starting from today, the price of the stock was less than or equal `8` for `3` consecutive days.



Implement the `StockSpanner` class:

  * `StockSpanner()` Initializes the object of the class.
  * `int next(int price)` Returns the **span** of the stock's price given that today's price is `price`.



**Example 1:**
    
    
    **Input**
    ["StockSpanner", "next", "next", "next", "next", "next", "next", "next"]
    [[], [100], [80], [60], [70], [60], [75], [85]]
    **Output**
    [null, 1, 1, 1, 2, 1, 4, 6]
    
    **Explanation**
    StockSpanner stockSpanner = new StockSpanner();
    stockSpanner.next(100); // return 1
    stockSpanner.next(80);  // return 1
    stockSpanner.next(60);  // return 1
    stockSpanner.next(70);  // return 2
    stockSpanner.next(60);  // return 1
    stockSpanner.next(75);  // return 4, because the last 4 prices (including today's price of 75) were less than or equal to today's price.
    stockSpanner.next(85);  // return 6
    

**Constraints:**

  * `1 <= price <= 10^5`
  * At most `10^4` calls will be made to `next`.

---

## ☕ Java Solutions

### 💡 Approach 1: [Beats 100%] 🧠 Monotonic Stack 🎯 | Java, Python, Javascript, C++ 🔥 — [`Solution0901_OnlineStockSpan_Approach1.java`](./Solution0901_OnlineStockSpan_Approach1.java)

#### 📝 Explanation

**Intuition**

For each price, we need to find how many consecutive days (including today) the stock price was **less than or equal to today's price**.
A **monotonic decreasing stack** can store previous prices along with their spans to efficiently compute the result.

**Approach**

1️⃣ Maintain a stack where each element is `[price, span]`.
2️⃣ For each new `price`:
   - Start with `span = 1`.
   - While the stack's top price ≤ current price, pop it and add its span to the current span.
3️⃣ Push `[price, span]` into the stack.
4️⃣ Return `span`.

**Complexity**

- **Time complexity:** $$O(1)$$ amortized per call – Each price is pushed and popped at most once.
- **Space complexity:** $$O(n)$$ – Stack stores pairs of price and span.

**Upvote**

_Explanation source: [original post](https://leetcode.com/problems/online-stock-span/solutions/7038918/)_

```java
import java.util.*;

public class Solution0901_OnlineStockSpan_Approach1 {
    // Java
    import java.util.Stack;
    
    class StockSpanner {
        private Stack<int[]> stack;
    
        public StockSpanner() {
            stack = new Stack<>();
        }
    
        public int next(int price) {
            int span = 1;
            while (!stack.isEmpty() && stack.peek()[0] <= price) {
                span += stack.pop()[1]; // Add popped span
            }
            stack.push(new int[]{price, span}); // Store price and span
            return span;
        }
    }
}
```

### 💡 Approach 2: Beats 100% ✅ O(1) Amortized - Optimal approach 🚀 — [`Solution0901_OnlineStockSpan_Approach2.java`](./Solution0901_OnlineStockSpan_Approach2.java)

#### 📝 Explanation

**StockSpanner Solution**

**Problem Statement**

The **StockSpanner** class calculates the stock span, which is the number of consecutive days (including today) the stock price has been less than or equal to the current day's price.

**Approach**

- We use a **monotonic decreasing stack** to keep track of stock prices and their respective spans.
- Each entry in the stack is an `int[]` array where:
  - `int[0]` represents the stock price.
  - `int[1]` represents the number of consecutive days the price has been equal to or greater than the previous days.
- When a new price is encountered:
  - We pop elements from the stack as long as they are smaller than or equal to the current price.
  - The span of the current price is the sum of the popped elements' spans plus one.
  - The current price and its span are then pushed onto the stack.

**Code Implementation**

**Complexity Analysis**

**Time Complexity**

- **O(1) on average**, since each element is pushed and popped at most once.

**Space Complexity**

- **O(n) in the worst case**, where `n` is the number of stock prices processed.

**Explanation of Example**

| Price | Stock Span |
|--------|------------|
| 100    | 1          |
| 80     | 1          |
| 60     | 1          |
| 70     | 2          |
| 60     | 1          |
| 75     | 4          |
| 85     | 6          |

**Summary**

This solution efficiently calculates the stock span using a stack-based approach with amortized **O(1)** time complexity.

Your support keeps me motivated to share more solutions! 😊

_Explanation source: [original post](https://leetcode.com/problems/online-stock-span/solutions/6390995/)_

```java
import java.util.*;

public class Solution0901_OnlineStockSpan_Approach2 {
    class StockSpanner {
        Stack<int[]> st;
        
        public StockSpanner() {
            st = new Stack<>();
        }
        
        public int next(int price) {
            int days = 1;
            while (!st.isEmpty() && st.peek()[0] <= price) {
                days += st.pop()[1];
            }
            st.push(new int[]{price, days});
            return days;    
        }
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0901_OnlineStockSpan_Approach3.java`](./Solution0901_OnlineStockSpan_Approach3.java)

```java
import java.util.*;

public class Solution0901_OnlineStockSpan_Approach3 {
    class StockSpanner {
        Stack<int[]> s = new Stack<>();
    
        public StockSpanner() {
            
        }
        
        public int next(int price) {
            int span=1;
            while(!s.isEmpty() && s.peek()[0]<=price)
                span+=s.pop()[1];
            s.push(new int[]{price,span});
            return span;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0901_OnlineStockSpan_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0901_online_stock_span/java/Solution0901_OnlineStockSpan_Approach1Test.java)
- [`Solution0901_OnlineStockSpan_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0901_online_stock_span/java/Solution0901_OnlineStockSpan_Approach2Test.java)
- [`Solution0901_OnlineStockSpan_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0901_online_stock_span/java/Solution0901_OnlineStockSpan_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

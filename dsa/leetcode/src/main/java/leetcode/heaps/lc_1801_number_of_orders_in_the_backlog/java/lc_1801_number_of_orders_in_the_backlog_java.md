<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1801 — Number of Orders in the Backlog

### *Heaps & Priority Queues · Array, Heap (Priority Queue), Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1801** | 🟡 Medium | Array, Heap (Priority Queue), Simulation | [`Solution1801_NumberOfOrdersInTheBacklog.java`](./Solution1801_NumberOfOrdersInTheBacklog.java) | [Open Problem](https://leetcode.com/problems/number-of-orders-in-the-backlog/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer array `orders`, where each `orders[i] = [price_i, amount_i, orderType_i]` denotes that `amount_i`_ orders have been placed of type `orderType_i` at the price `price_i`. The `orderType_i` is:

  * `0` if it is a batch of `buy` orders, or
  * `1` if it is a batch of `sell` orders.



Note that `orders[i]` represents a batch of `amount_i` independent orders with the same price and order type. All orders represented by `orders[i]` will be placed before all orders represented by `orders[i+1]` for all valid `i`.

There is a **backlog** that consists of orders that have not been executed. The backlog is initially empty. When an order is placed, the following happens:

  * If the order is a `buy` order, you look at the `sell` order with the **smallest** price in the backlog. If that `sell` order's price is **smaller than or equal to** the current `buy` order's price, they will match and be executed, and that `sell` order will be removed from the backlog. Else, the `buy` order is added to the backlog.
  * Vice versa, if the order is a `sell` order, you look at the `buy` order with the **largest** price in the backlog. If that `buy` order's price is **larger than or equal to** the current `sell` order's price, they will match and be executed, and that `buy` order will be removed from the backlog. Else, the `sell` order is added to the backlog.



Return _the total**amount** of orders in the backlog after placing all the orders from the input_. Since this number can be large, return it **modulo** `10^9 + 7`.

**Example 1:**

![](./images/lc_1801_number_of_orders_in_the_backlog_img1.png)
    
    
    **Input:** orders = [[10,5,0],[15,2,1],[25,1,1],[30,4,0]]
    **Output:** 6
    **Explanation:** Here is what happens with the orders:
    - 5 orders of type buy with price 10 are placed. There are no sell orders, so the 5 orders are added to the backlog.
    - 2 orders of type sell with price 15 are placed. There are no buy orders with prices larger than or equal to 15, so the 2 orders are added to the backlog.
    - 1 order of type sell with price 25 is placed. There are no buy orders with prices larger than or equal to 25 in the backlog, so this order is added to the backlog.
    - 4 orders of type buy with price 30 are placed. The first 2 orders are matched with the 2 sell orders of the least price, which is 15 and these 2 sell orders are removed from the backlog. The 3^rd order is matched with the sell order of the least price, which is 25 and this sell order is removed from the backlog. Then, there are no more sell orders in the backlog, so the 4^th order is added to the backlog.
    Finally, the backlog has 5 buy orders with price 10, and 1 buy order with price 30. So the total number of orders in the backlog is 6.
    

**Example 2:**

![](./images/lc_1801_number_of_orders_in_the_backlog_img2.png)
    
    
    **Input:** orders = [[7,1000000000,1],[15,3,0],[5,999999995,0],[5,1,1]]
    **Output:** 999999984
    **Explanation:** Here is what happens with the orders:
    - 10^9 orders of type sell with price 7 are placed. There are no buy orders, so the 10^9 orders are added to the backlog.
    - 3 orders of type buy with price 15 are placed. They are matched with the 3 sell orders with the least price which is 7, and those 3 sell orders are removed from the backlog.
    - 999999995 orders of type buy with price 5 are placed. The least price of a sell order is 7, so the 999999995 orders are added to the backlog.
    - 1 order of type sell with price 5 is placed. It is matched with the buy order of the highest price, which is 5, and that buy order is removed from the backlog.
    Finally, the backlog has (1000000000-3) sell orders with price 7, and (999999995-1) buy orders with price 5. So the total number of orders = 1999999991, which is equal to 999999984 % (10^9 + 7).
    

**Constraints:**

  * `1 <= orders.length <= 10^5`
  * `orders[i].length == 3`
  * `1 <= price_i, amount_i <= 10^9`
  * `orderType_i` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Beautiful Java Solution — [`Solution1801_NumberOfOrdersInTheBacklog.java`](./Solution1801_NumberOfOrdersInTheBacklog.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

minHeap for sell.
maxHeap for buy.
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
- O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
- O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-orders-in-the-backlog/solutions/2978840/)_

```java
import java.util.*;

public class Solution1801_NumberOfOrdersInTheBacklog {

    private static final int MODULO = 1_000_000_007;

    private enum Side {
        BUY,
        SELL;

        static Side of(int orderType) {
            return orderType == 0 ? BUY : SELL;
        }
    }

    /** Only the unfilled quantity matters to matching, so that is the only quantity tracked. */
    private static final class Order {
        private final Side side;
        private final int price;
        private int remaining;

        private Order(Side side, int price, int remaining) {
            this.side = side;
            this.price = price;
            this.remaining = remaining;
        }
    }

    private final NavigableMap<Integer, Deque<Order>> bids = new TreeMap<>(Comparator.reverseOrder());
    private final NavigableMap<Integer, Deque<Order>> asks = new TreeMap<>();

    public int getNumberOfBacklogOrders(int[][] orders) {
        for (int[] order : orders) {
            placeLimitOrder(Side.of(order[2]), order[0], order[1]);
        }

        long backlog = restingQuantity(bids) + restingQuantity(asks);
        return (int) (backlog % MODULO);
    }

    private void placeLimitOrder(Side side, int price, int quantity) {
        Order order = new Order(side, price, quantity);

        matchAggressor(order, restingPrice -> crosses(order, restingPrice));
        if (order.remaining > 0) {
            bookFor(side).computeIfAbsent(price, level -> new ArrayDeque<>()).addLast(order);
        }
    }

    private NavigableMap<Integer, Deque<Order>> bookFor(Side side) {
        return side == Side.BUY ? bids : asks;
    }

    /**
     * Consumes the opposite side best-price-first, then earliest-arrival-first within a level,
     * until the aggressor is filled or the best remaining level no longer crosses.
     */
    private void matchAggressor(Order aggressor, IntPredicate acceptablePrice) {
        NavigableMap<Integer, Deque<Order>> opposite = bookFor(opposite(aggressor.side));

        while (aggressor.remaining > 0 && !opposite.isEmpty() && acceptablePrice.test(opposite.firstKey())) {
            fillAgainstBestLevel(aggressor, opposite.firstKey(), opposite.firstEntry().getValue());
        }
    }

    private void fillAgainstBestLevel(Order aggressor, int price, Deque<Order> level) {
        Order resting = level.peekFirst();
        int quantity = Math.min(aggressor.remaining, resting.remaining);

        aggressor.remaining -= quantity;
        resting.remaining -= quantity;

        if (resting.remaining == 0) {
            level.pollFirst();
            dropIfEmpty(resting.side, price, level);
        }
    }

    /** A buy crosses asks at or below its limit; a sell crosses bids at or above its limit. */
    private boolean crosses(Order aggressor, int restingPrice) {
        return aggressor.side == Side.BUY
                ? restingPrice <= aggressor.price
                : restingPrice >= aggressor.price;
    }

    private Side opposite(Side side) {
        return side == Side.BUY ? Side.SELL : Side.BUY;
    }

    private void dropIfEmpty(Side side, int price, Deque<Order> level) {
        if (level.isEmpty()) {
            bookFor(side).remove(price);
        }
    }

    private long restingQuantity(NavigableMap<Integer, Deque<Order>> book) {
        return book.values().stream()
                .flatMap(Deque::stream)
                .mapToLong(order -> order.remaining)
                .sum();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1801_NumberOfOrdersInTheBacklogTest.java`](../../../../../../test/java/leetcode/heaps/lc_1801_number_of_orders_in_the_backlog/java/Solution1801_NumberOfOrdersInTheBacklogTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

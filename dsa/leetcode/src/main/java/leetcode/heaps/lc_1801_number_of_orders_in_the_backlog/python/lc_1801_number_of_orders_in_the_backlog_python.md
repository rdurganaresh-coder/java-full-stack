[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1801 — Number of Orders in the Backlog (Python)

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

![](../java/images/lc_1801_number_of_orders_in_the_backlog_img1.png)
    
    

    **Input:** orders = [[10,5,0],[15,2,1],[25,1,1],[30,4,0]]

    **Output:** 6

    **Explanation:** Here is what happens with the orders:

    - 5 orders of type buy with price 10 are placed. There are no sell orders, so the 5 orders are added to the backlog.

    - 2 orders of type sell with price 15 are placed. There are no buy orders with prices larger than or equal to 15, so the 2 orders are added to the backlog.

    - 1 order of type sell with price 25 is placed. There are no buy orders with prices larger than or equal to 25 in the backlog, so this order is added to the backlog.

    - 4 orders of type buy with price 30 are placed. The first 2 orders are matched with the 2 sell orders of the least price, which is 15 and these 2 sell orders are removed from the backlog. The 3^rd order is matched with the sell order of the least price, which is 25 and this sell order is removed from the backlog. Then, there are no more sell orders in the backlog, so the 4^th order is added to the backlog.

    Finally, the backlog has 5 buy orders with price 10, and 1 buy order with price 30. So the total number of orders in the backlog is 6.

    

**Example 2:**

![](../java/images/lc_1801_number_of_orders_in_the_backlog_img2.png)
    
    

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

## 🐍 Python Solutions

**Python tests:** [`Solution1801_NumberOfOrdersInTheBacklog_Approach1_test.py`](../../../../../../test/python/heaps/lc_1801_number_of_orders_in_the_backlog/Solution1801_NumberOfOrdersInTheBacklog_Approach1_test.py) · [`Solution1801_NumberOfOrdersInTheBacklog_Approach2_test.py`](../../../../../../test/python/heaps/lc_1801_number_of_orders_in_the_backlog/Solution1801_NumberOfOrdersInTheBacklog_Approach2_test.py)

### 🐍 Python 1: Python3 | Optimal Two Heap Approach🔥🔥🔥 — [`Solution1801_NumberOfOrdersInTheBacklog_Approach1.py`](./Solution1801_NumberOfOrdersInTheBacklog_Approach1.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I used two heaps to solve this problem.

We simply need to build two heaps, one for `buy` which is a max heap and one for `sell` which is a min heap.

As we iterate through `orders`, we the current action is buying, then while the `sell` heap isn't empty and the top value is less or greater than our price, we can buy this. Depending on the amount we have, we will have to update `amount`, or we push the unsold amount back into `sell`.

The same goes for if the action is selling, we would pop out of `buy` if the top value is greater than the selling price, and depending on the case, we would either update `amount` or push values back into `buy` because we have amount we didn't cancel.

Regardless of what we do, if `amount` is not 0 in the end, we have to push the additional amount into their own heap accordingly.

Then in the end, we just add up all the amount that are left in the heap, and return them. Because we only need to accumulate and order isn't necessary, we can just use very simple iteration to get all of our values and sum them up.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(nlogn)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
**PLEASE UPVOTE IF THIS WAS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/number-of-orders-in-the-backlog/solutions/8180975/)_

```python
class Solution1801_NumberOfOrdersInTheBacklog_Approach1:
    def getNumberOfBacklogOrders(self, orders: list[list[int]]) -> int:
        buy = []
        sell = []
        for price, amount, order_type in orders:
            if not order_type:
                while sell and sell[0][0] <= price:
                    sell_price, sell_amount = heapq.heappop(sell)
                    if amount >= sell_amount:
                        amount -= sell_amount
                    else:
                        heapq.heappush(sell, (sell_price, sell_amount - amount))
                        amount = 0
                        break
            else:
                while buy and -buy[0][0] >= price:
                    buy_price, buy_amount = heapq.heappop(buy)
                    if amount >= buy_amount:
                        amount -= buy_amount
                    else:
                        heapq.heappush(buy, (buy_price, buy_amount - amount))
                        amount = 0
                        break
            if amount > 0:
                if not order_type:
                    heapq.heappush(buy, (-price, amount))
                else:
                    heapq.heappush(sell, (price, amount))

        res = sum(x[1] for x in buy) + sum(x[1] for x in sell)
        return res % (10**9 + 7)
```

### 🐍 Python 2: Coordinate 2 queues simultaneously with heapq  — [`Solution1801_NumberOfOrdersInTheBacklog_Approach2.py`](./Solution1801_NumberOfOrdersInTheBacklog_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We will use heapq to store buy orders and sell orders in different queues.
Since we need to get maximum price from buy orders, we will store negated price in the buy orders to use min-heapque structure.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initiate sell_queue, buy_queue
2. For each element from orders list perform necessary manipulation

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(NlogN)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(N)

_Explanation source: [original post](https://leetcode.com/problems/number-of-orders-in-the-backlog/solutions/7589139/)_

```python
import heapq
from typing import List 

class Solution1801_NumberOfOrdersInTheBacklog_Approach2:
  def getNumberOfBacklogOrders(self, orders: List[List[int]]) -> int:

      sell_queue = []
      buy_queue = []

      for el in orders:
          # print('sell', sell_queue)
          # print('bue', buy_queue)
          ### buy order 
          if el[2] == 0:
              buy_price = el[0]
              buy_amount = el[1]

              if len(sell_queue) > 0:
                  ### get possible sell orders 
                  while buy_amount > 0:
                      sell_price, sell_amount = heapq.heappop(sell_queue)
                      if sell_price <= el[0]:
                          if sell_amount <= buy_amount:
                              buy_amount = buy_amount - sell_amount
                          else:
                              heapq.heappush(sell_queue, (sell_price, sell_amount-buy_amount))
                              buy_amount = 0  
                      else:
                          heapq.heappush(sell_queue, (sell_price, sell_amount))
                          break 

                      if len(sell_queue) == 0:
                          break 

              if buy_amount > 0:
                  heapq.heappush(buy_queue,(-buy_price, buy_amount))

          ### sell order 
          if el[2] == 1:
              sell_price = el[0]
              sell_amount = el[1]

              if len(buy_queue) > 0:
                  ### get possible buy orders
                  while sell_amount > 0:
                      buy_price, buy_amount = heapq.heappop(buy_queue)
                      buy_price = -buy_price
                      if buy_price >= el[0]:
                          if buy_amount <= sell_amount :
                              sell_amount = sell_amount - buy_amount
                          else:
                              heapq.heappush(buy_queue, (-buy_price, buy_amount-sell_amount))
                              sell_amount = 0  
                      else:
                          heapq.heappush(buy_queue, (-buy_price, buy_amount))
                          break 

                      if len(buy_queue) == 0:
                          break 
              if sell_amount > 0:
                  heapq.heappush(sell_queue,(sell_price, sell_amount))

      MOD = 10**9 + 7 
      res = (sum([el[1] for el in sell_queue]) + sum([el[1] for el in buy_queue]))%MOD

      return res
```

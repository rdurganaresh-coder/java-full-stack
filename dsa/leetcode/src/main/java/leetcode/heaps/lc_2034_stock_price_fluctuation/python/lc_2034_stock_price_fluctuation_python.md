[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2034 — Stock Price Fluctuation (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution2034_StockPriceFluctuation_Approach1_test.py`](../../../../../../test/python/heaps/lc_2034_stock_price_fluctuation/Solution2034_StockPriceFluctuation_Approach1_test.py) · [`Solution2034_StockPriceFluctuation_Approach2_test.py`](../../../../../../test/python/heaps/lc_2034_stock_price_fluctuation/Solution2034_StockPriceFluctuation_Approach2_test.py)

### 🐍 Python 1: Easy to understand solution using just two SortedDicts — [`Solution2034_StockPriceFluctuation_Approach1.py`](./Solution2034_StockPriceFluctuation_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/stock-price-fluctuation/solutions/7572516/)_

```python
from sortedcontainers import SortedDict
class StockPrice:

    def __init__(self):
        #For each price map to a list of timestamps
        #We need to map to a list because the same price can exist at different timestamps
        self.price_to_t=SortedDict()
        #For each timestamp map to a price
        self.t_to_price=SortedDict()

    def update(self, timestamp: int, price: int) -> None:
        if timestamp in self.t_to_price:
            oldprice = self.t_to_price[timestamp]
            self.price_to_t[oldprice].pop(self.price_to_t[oldprice].index(timestamp))
            if not len(self.price_to_t[oldprice]):
                self.price_to_t.pop(oldprice)
        self.t_to_price[timestamp]=price
        if price not in self.price_to_t:
            self.price_to_t[price]=[timestamp]
        else:
            self.price_to_t[price].append(timestamp)

    def current(self) -> int:
        t,p =self.t_to_price.peekitem(-1)
        return p

    def maximum(self) -> int:
        p,t= self.price_to_t.peekitem(-1)
        return p

    def minimum(self) -> int:
        p,t= self.price_to_t.peekitem(0)
        return p


# Your StockPrice object will be instantiated and called as such:
# obj = StockPrice()
# obj.update(timestamp,price)
# param_2 = obj.current()
# param_3 = obj.maximum()
# param_4 = obj.minimum()
```

### 🐍 Python 2: Using SortedList and dictionary(HashMap) || Simple for Beginners to Understand || 😁✌️ — [`Solution2034_StockPriceFluctuation_Approach2.py`](./Solution2034_StockPriceFluctuation_Approach2.py)

```python
from sortedcontainers import SortedList
class StockPrice:

    def __init__(self):
        self.res = defaultdict(int)
        self.prev = float("-inf")
        self.ans = SortedList()

    def update(self, timestamp: int, price: int) -> None:
        if timestamp in self.res:
            temp = self.res[timestamp]
            self.ans.remove(temp)

        self.res[timestamp] = price
        self.prev = max(timestamp, self.prev)
        self.ans.add(price)

    def current(self) -> int:
        return self.res[self.prev]

    def maximum(self) -> int:
        return self.ans[-1]

    def minimum(self) -> int:
        return self.ans[0]



# Your StockPrice object will be instantiated and called as such:
# obj = StockPrice()
# obj.update(timestamp,price)
# param_2 = obj.current()
# param_3 = obj.maximum()
# param_4 = obj.minimum()
```

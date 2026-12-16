[← Back to Design & Data Structures](../../README.md)

# 🧩 #1357 — Apply Discount Every n Orders (Python)

## 📖 Problem Statement

There is a supermarket that is frequented by many customers. The products sold at the supermarket are represented as two parallel integer arrays `products` and `prices`, where the `i^th` product has an ID of `products[i]` and a price of `prices[i]`.

When a customer is paying, their bill is represented as two parallel integer arrays `product` and `amount`, where the `j^th` product they purchased has an ID of `product[j]`, and `amount[j]` is how much of the product they bought. Their subtotal is calculated as the sum of each `amount[j] * (price of the j^th product)`.

The supermarket decided to have a sale. Every `n^th` customer paying for their groceries will be given a **percentage discount**. The discount amount is given by `discount`, where they will be given `discount` percent off their subtotal. More formally, if their subtotal is `bill`, then they would actually pay `bill * ((100 - discount) / 100)`.

Implement the `Cashier` class:

  * `Cashier(int n, int discount, int[] products, int[] prices)` Initializes the object with `n`, the `discount`, and the `products` and their `prices`.
  * `double getBill(int[] product, int[] amount)` Returns the final total of the bill with the discount applied (if any). Answers within `10^-5` of the actual value will be accepted.



**Example 1:**
    
    
    **Input**
    ["Cashier","getBill","getBill","getBill","getBill","getBill","getBill","getBill"]
    [[3,50,[1,2,3,4,5,6,7],[100,200,300,400,300,200,100]],[[1,2],[1,2]],[[3,7],[10,10]],[[1,2,3,4,5,6,7],[1,1,1,1,1,1,1]],[[4],[10]],[[7,3],[10,10]],[[7,5,3,1,6,4,2],[10,10,10,9,9,9,7]],[[2,3,5],[5,3,2]]]
    **Output**
    [null,500.0,4000.0,800.0,4000.0,4000.0,7350.0,2500.0]
    **Explanation**
    Cashier cashier = new Cashier(3,50,[1,2,3,4,5,6,7],[100,200,300,400,300,200,100]);
    
    cashier.getBill([1,2],[1,2]);
    // return 500.0. 1^st customer, no discount.
    // bill = 1 * 100 + 2 * 200 = 500.
    
    cashier.getBill([3,7],[10,10]);
    // return 4000.0. 2^nd customer, no discount.
    // bill = 10 * 300 + 10 * 100 = 4000.
    
    cashier.getBill([1,2,3,4,5,6,7],[1,1,1,1,1,1,1]);
    // return 800.0. 3^rd customer, 50% discount.
    // Original bill = 1600
    // Actual bill = 1600 * ((100 - 50) / 100) = 800.
    
    cashier.getBill([4],[10]);
    // return 4000.0. 4^th customer, no discount.
    
    cashier.getBill([7,3],[10,10]);
    // return 4000.0. 5^th customer, no discount.
    
    cashier.getBill([7,5,3,1,6,4,2],[10,10,10,9,9,9,7]);
    // return 7350.0. 6^th customer, 50% discount.
    // Original bill = 14700
    // Actual bill = 14700 * ((100 - 50) / 100) = 7350.
    
    cashier.getBill([2,3,5],[5,3,2]);
    // return 2500.0.  7^th customer, no discount.
    

**Constraints:**

  * `1 <= n <= 10^4`
  * `0 <= discount <= 100`
  * `1 <= products.length <= 200`
  * `prices.length == products.length`
  * `1 <= products[i] <= 200`
  * `1 <= prices[i] <= 1000`
  * The elements in `products` are **unique**.
  * `1 <= product.length <= products.length`
  * `amount.length == product.length`
  * `product[j]` exists in `products`.
  * `1 <= amount[j] <= 1000`
  * The elements of `product` are **unique**.
  * At most `1000` calls will be made to `getBill`.
  * Answers within `10^-5` of the actual value will be accepted.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1357_ApplyDiscountEveryNOrders_Approach1_test.py`](../../../../../../test/python/design/lc_1357_apply_discount_every_n_orders/Solution1357_ApplyDiscountEveryNOrders_Approach1_test.py) · [`Solution1357_ApplyDiscountEveryNOrders_Approach2_test.py`](../../../../../../test/python/design/lc_1357_apply_discount_every_n_orders/Solution1357_ApplyDiscountEveryNOrders_Approach2_test.py) · [`Solution1357_ApplyDiscountEveryNOrders_Approach3_test.py`](../../../../../../test/python/design/lc_1357_apply_discount_every_n_orders/Solution1357_ApplyDiscountEveryNOrders_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1357_ApplyDiscountEveryNOrders_Approach1.py`](./Solution1357_ApplyDiscountEveryNOrders_Approach1.py)

```python
class Cashier:
    def __init__(
        self, n: int, discount: int, products: List[int], prices: List[int]
    ):
        self.price = dict()
        for product, price in zip(products, prices):
            self.price[product] = price
        self.n = n
        self.discount = discount
        self.custom_id = 0

    def getBill(self, product: List[int], amount: List[int]) -> float:
        self.custom_id += 1
        payment = 0.0
        for k, v in zip(product, amount):
            payment += self.price[k] * v
        if self.custom_id % self.n == 0:
            payment -= payment * self.discount / 100
        return payment
```

### 🐍 Python 2: ✅ Cashier Remembers Two Things | Price Table + Counter — [`Solution1357_ApplyDiscountEveryNOrders_Approach2.py`](./Solution1357_ApplyDiscountEveryNOrders_Approach2.py)

#### 📝 Explanation

**A Price Table and a Counter**

The cashier has to remember two things: what every product costs and how many customers have paid.

**The price table.**
A dictionary gives the price of a product by its id. The bill is the sum of price times amount over the bought products.

**Every n-th customer.**
Count the customers. When the count is divisible by , the customer pays  percent of the bill.

**Divide last.**
The bill is an integer, and  is an integer too. The division by 100 is the only step that can round, so the answer is as exact as a float can be.

**Complexity**

Let $$P$$ be the number of products and $$m$$ the number of products in one bill.

**Time** $$O(P)$$ for the constructor, $$O(m)$$ for
**Space** $$O(P)$$

--------

**Bonus: No Counter, No Loop**

The same idea in two library calls.

**1. The bill is one .**
It multiplies two sequences pair by pair and adds everything up. The first sequence is the prices of the bought products, the second one is .

**2. A cycle hands out the percents.**
The list holds what each of  customers in a row pays: 100 percent for the first  and  for the last one. The cycle repeats this list forever, and every customer takes the next percent.

The whole bill is now computed in C, so this version is faster.

_Explanation source: [original post](https://leetcode.com/problems/apply-discount-every-n-orders/solutions/8629076/)_

```python
class Cashier:
    def __init__(self, n: int, discount: int, products: list[int], prices: list[int]):
        self.n, self.discount = n, discount
        self.price = dict(zip(products, prices))
        self.customers = 0

    def getBill(self, product: list[int], amount: list[int]) -> float:
        self.customers += 1
        bill = sum(self.price[p] * a for p, a in zip(product, amount))
        if self.customers % self.n == 0:
            bill = bill * (100 - self.discount) / 100
        return bill
```

### 🐍 Python 3: Design | Hash Map for Prices | Count Customers, Discount Every nth | Beats 100% | 0ms — [`Solution1357_ApplyDiscountEveryNOrders_Approach3.py`](./Solution1357_ApplyDiscountEveryNOrders_Approach3.py)

#### 📝 Explanation

**Approach 1: Linear Search for Each Price**

**Approach 2: Hash Map for Prices**

**Approach 3: Plain Array Indexed by Product ID**

**Intuition**

Nothing tricky is hiding in this problem. There are only two small jobs, and once you see them the code writes itself.

The first job is pricing a basket. A customer hands us product IDs and amounts, and we need the subtotal. That is a lookup per item, so the real question is how fast we can look up a price from a product ID.

The second job is remembering who gets the discount. It depends only on how many customers we have already served, not on what is in the basket. So one counter is enough.

Writing the subtotal as $S$, the amount paid by the $c$-th customer is

$$
\text{pay}(c) \;=\;
\begin{cases}
S \cdot \dfrac{100 - d}{100} & \text{if } c \bmod n = 0 \\[10pt]
S & \text{otherwise}
\end{cases}
\qquad\text{where}\qquad
S \;=\; \sum_{j} \text{amount}_j \cdot \text{price}\big(\text{product}_j\big)
$$

**Details That Matter**

**Count first, then check.** The counter goes up at the very start of `getBill`, and only then do we test `customers % n == 0`. If you test before incrementing, you end up discounting the wrong customers. With $n = 3$ the discounted customers are the 3rd, 6th, 9th and so on.

**Integer division trap.** The discount factor must not be computed as `(100 - discount) / 100` with ints, because that rounds down to $0$ for any discount below $100$. Multiply first and divide by `100.0` at the end:

$$
\text{bill} \cdot (100 - d) \,/\, 100.0
$$

**Overflow.** The biggest possible subtotal is

$$
200 \cdot 1000 \cdot 1000 = 2 \cdot 10^{8} < 2^{31} - 1
$$

so `int` would survive, but `long long` costs nothing and removes the doubt.

**Which lookup to pick.** All three approaches compute the same bill. They only differ in how a price is found.

- Approach 1 scans the `products` array for every purchased item. Simple, but it pays up to $P$ steps per item.
- Approach 2 builds a map from ID to price once, so each lookup is $O(1)$ on average.
- Approach 3 notices that IDs are at most $200$, so the ID itself can be the index into a small array. No hashing at all. This trick depends on the constraint $1 \le \text{products}[i] \le 200$, so it would not survive if IDs could be huge.

**Visual**

The trace below is Example 1 with $n = 3$, $d = 50$. A customer is discounted exactly when the running count hits a multiple of $3$.

$$
\begin{array}{|c|c|c|c|c|c|}
\hline
\textbf{customer } c & \textbf{subtotal } S & c \bmod 3 & \textbf{discount?} & \textbf{factor} & \textbf{pays} \\
\hline
1 & 500 & 1 & \text{no} & 1 & 500.0 \\
\hline
2 & 4000 & 2 & \text{no} & 1 & 4000.0 \\
\hline
\mathbf{3} & 1600 & \mathbf{0} & \textbf{yes} & \tfrac{50}{100} & \mathbf{800.0} \\
\hline
4 & 4000 & 1 & \text{no} & 1 & 4000.0 \\
\hline
5 & 4000 & 2 & \text{no} & 1 & 4000.0 \\
\hline
\mathbf{6} & 14700 & \mathbf{0} & \textbf{yes} & \tfrac{50}{100} & \mathbf{7350.0} \\
\hline
7 & 2500 & 1 & \text{no} & 1 & 2500.0 \\
\hline
\end{array}
$$

Here is how the 3rd customer's subtotal comes together. Prices are $1 \to 100,\ 2 \to 200,\ 3 \to 300,\ 4 \to 400,\ 5 \to 300,\ 6 \to 200,\ 7 \to 100$ and every amount is $1$:

$$
S \;=\; 100 + 200 + 300 + 400 + 300 + 200 + 100 \;=\; 1600
$$

$$
\boxed{\;1600 \times \frac{100 - 50}{100} \;=\; 1600 \times 0.5 \;=\; 800\;}
$$

The array lookup in Approach 3 looks like this, where the product ID is the position:

$$
\text{price} \;=\;
\begin{array}{c|c|c|c|c|c|c|c|c|c}
\text{index} & 0 & 1 & 2 & 3 & 4 & 5 & 6 & 7 & \cdots \\
\hline
\text{value} & 0 & 100 & 200 & 300 & 400 & 300 & 200 & 100 & \cdots
\end{array}
\qquad\Longrightarrow\qquad
\text{price}[3] = 300
$$

The three lookups side by side, for a basket of $k$ items and $P$ products in the store:

$$
\underbrace{O(k \cdot P)}_{\text{scan the list}}
\;\longrightarrow\;
\underbrace{O(k)}_{\text{hash map}}
\;\longrightarrow\;
\underbrace{O(k)}_{\text{array, no hashing}}
$$

**How I Solve It**

1. In the constructor, save `n` and `discount`, and store each product's price in whichever lookup structure you chose.
2. In `getBill`, add $1$ to the customer counter first.
3. Add up `price * amount` over the basket into a `long long` subtotal.
4. If the counter is divisible by `n`, return `subtotal * (100 - discount) / 100.0`. Otherwise return the subtotal as it is.

**Complexity**

$$
\boxed{\text{Approach 1:}\quad \texttt{getBill}\ \text{in}\ O(k \cdot P), \quad O(P)\ \text{space}}
$$

$$
\boxed{\text{Approach 2:}\quad \texttt{getBill}\ \text{in}\ O(k), \quad O(P)\ \text{space}}
$$

$$
\boxed{\text{Approach 3:}\quad \texttt{getBill}\ \text{in}\ O(k), \quad O(1)\ \text{space (a fixed array of 201)}}
$$

Here $k$ is the number of items in one bill and $P \le 200$ is the number of products in the store.

---

<div align="center">

</div>

_Explanation source: [original post](https://leetcode.com/problems/apply-discount-every-n-orders/solutions/8629372/)_

```python
class Cashier:
    def __init__(self, n: int, discount: int, products: List[int], prices: List[int]):
        self.n = n
        self.discount = discount
        self.products = products
        self.prices = prices
        self.customers = 0

    def getBill(self, product: List[int], amount: List[int]) -> float:
        self.customers += 1
        bill = 0

        for i in range(len(product)):
            j = self.products.index(product[i])
            bill += self.prices[j] * amount[i]

        if self.customers % self.n == 0:
            return bill * (100 - self.discount) / 100
        return float(bill)
```

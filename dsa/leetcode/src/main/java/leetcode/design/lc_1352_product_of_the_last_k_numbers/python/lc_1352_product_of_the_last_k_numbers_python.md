[← Back to Design & Data Structures](../../README.md)

# 🧩 #1352 — Product of the Last K Numbers (Python)

## 📖 Problem Statement

Design an algorithm that accepts a stream of integers and retrieves the product of the last `k` integers of the stream.

Implement the `ProductOfNumbers` class:

  * `ProductOfNumbers()` Initializes the object with an empty stream.
  * `void add(int num)` Appends the integer `num` to the stream.
  * `int getProduct(int k)` Returns the product of the last `k` numbers in the current list. You can assume that always the current list has at least `k` numbers.



The test cases are generated so that, at any time, the product of any contiguous sequence of numbers will fit into a single 32-bit integer without overflowing.

**Example:**
    
    
    **Input**
    ["ProductOfNumbers","add","add","add","add","add","getProduct","getProduct","getProduct","add","getProduct"]
    [[],[3],[0],[2],[5],[4],[2],[3],[4],[8],[2]]
    
    **Output**
    [null,null,null,null,null,null,20,40,0,null,32]
    
    **Explanation**
    ProductOfNumbers productOfNumbers = new ProductOfNumbers();
    productOfNumbers.add(3);        // [3]
    productOfNumbers.add(0);        // [3,0]
    productOfNumbers.add(2);        // [3,0,2]
    productOfNumbers.add(5);        // [3,0,2,5]
    productOfNumbers.add(4);        // [3,0,2,5,4]
    productOfNumbers.getProduct(2); // return 20. The product of the last 2 numbers is 5 * 4 = 20
    productOfNumbers.getProduct(3); // return 40. The product of the last 3 numbers is 2 * 5 * 4 = 40
    productOfNumbers.getProduct(4); // return 0. The product of the last 4 numbers is 0 * 2 * 5 * 4 = 0
    productOfNumbers.add(8);        // [3,0,2,5,4,8]
    productOfNumbers.getProduct(2); // return 32. The product of the last 2 numbers is 4 * 8 = 32 
    

**Constraints:**

  * `0 <= num <= 100`
  * `1 <= k <= 4 * 10^4`
  * At most `4 * 10^4` calls will be made to `add` and `getProduct`.
  * The product of the stream at any point in time will fit in a **32-bit** integer.



**Follow-up:** Can you implement **both** `GetProduct` and `Add` to work in `O(1)` time complexity instead of `O(k)` time complexity?

---

## 🐍 Python Solutions

**Python tests:** [`Solution1352_ProductOfTheLastKNumbers_Approach1_test.py`](../../../../../../test/python/design/lc_1352_product_of_the_last_k_numbers/Solution1352_ProductOfTheLastKNumbers_Approach1_test.py) · [`Solution1352_ProductOfTheLastKNumbers_Approach2_test.py`](../../../../../../test/python/design/lc_1352_product_of_the_last_k_numbers/Solution1352_ProductOfTheLastKNumbers_Approach2_test.py) · [`Solution1352_ProductOfTheLastKNumbers_Approach3_test.py`](../../../../../../test/python/design/lc_1352_product_of_the_last_k_numbers/Solution1352_ProductOfTheLastKNumbers_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1352_ProductOfTheLastKNumbers_Approach1.py`](./Solution1352_ProductOfTheLastKNumbers_Approach1.py)

```python
class ProductOfNumbers:
    # Stores cumulative product of the stream
    def __init__(self):
        # Initialize the product list with 1 to handle multiplication logic
        self.prefix_product = [1]
        self.size = 0

    def add(self, num: int):
        if num == 0:
            # If num is 0, reset the cumulative products since multiplication
            # with 0 invalidates previous products
            self.prefix_product = [1]
            self.size = 0
        else:
            # Append the cumulative product of the current number with the last
            # product
            self.prefix_product.append(self.prefix_product[self.size] * num)
            self.size += 1

    def getProduct(self, k: int) -> int:
        # Check if the requested product length exceeds the size of the valid
        # product list
        if k > self.size:
            return 0
        # Compute the product of the last k elements using division
        return (
            self.prefix_product[self.size] // self.prefix_product[self.size - k]
        )
```

### 🐍 Python 2: Beats 100% | 🔥 Efficient Product Tracker Approach 💡 | Easiest Solution Ever | Algorithm Explained — [`Solution1352_ProductOfTheLastKNumbers_Approach2.py`](./Solution1352_ProductOfTheLastKNumbers_Approach2.py)

#### 📝 Explanation

**Youtube**

---

**🚀 **Beats 100% | 🔥 Efficient Prefix Product Approach 💡 | Algorithm Explained**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**💡 Problem Breakdown**

Design a class `ProductOfNumbers` that supports two operations:
1. `add(num)`: Appends `num` to the list.
2. `getProduct(k)`: Returns the product of the last `k` numbers.

Handling zeros efficiently is crucial because multiplying by zero invalidates all previous products.

---

**Example**

**Input**

**Output**

**Explanation**

- Add `3`: List becomes `[3]`.
- Add `0`: Resets all products to handle zeros.
- Add `2`: List becomes `[2]`.
- Add `5`: List becomes `[2, 10]`.
- Add `4`: List becomes `[2, 10, 40]`.
- `getProduct(2)`: Returns `20` (product of last 2 elements `[5, 4]`).
- `getProduct(3)`: Returns `40`.
- `getProduct(4)`: Returns `0` due to zero.
- Add `8`: List becomes `[8]`.
- `getProduct(2)`: Returns `32`.

---

**📝 Game Plan**

1️⃣ **Prefix Product:** Maintain cumulative product to efficiently get products of last `k` elements.
2️⃣ **Handling Zeros:** Clear the list and reset product when zero is added.
3️⃣ **Efficient Querying:** Avoid recalculating products by using prefix division.

---

**🚀 Code Implementations**

**🟢 Java Solution**

---

**🔵 C++ Solution**

---

**🟣 Python 3 Solution**

---

**🟡 JavaScript Solution**

---

**📊 Complexity Analysis**

- **Time Complexity:** **O(1)** for both `add` and `getProduct`.
- **Space Complexity:** **O(n)** due to storing cumulative products in the list.

---

**💡 Why This Approach Is Optimal?**

✔️ **Constant-Time Queries:** No need to iterate through the list for each product calculation.
✔️ **Zero Handling:** Efficiently handles zeros by resetting the list and cumulative product.
✔️ **Minimal Memory Overhead:** Only stores cumulative products instead of all individual elements.

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/product-of-the-last-k-numbers/solutions/6420402/)_

```python
class ProductOfNumbers:
    def __init__(self):
        self.list = []
        self.prod = 1

    def add(self, num: int) -> None:
        if num == 0:
            self.list = []
            self.prod = 1
        else:
            self.prod *= num
            self.list.append(self.prod)

    def getProduct(self, k: int) -> int:
        if len(self.list) < k:
            return 0
        if len(self.list) == k:
            return self.list[-1]
        return self.list[-1] // self.list[-k - 1]
```

### 🐍 Python 3: ✅ Divide, Don't Multiply | Restart at Zero | Bonus: O(1) Memory — [`Solution1352_ProductOfTheLastKNumbers_Approach3.py`](./Solution1352_ProductOfTheLastKNumbers_Approach3.py)

#### 📝 Explanation

**Prefix Sums, but Multiply**

**The slow way.**
Numbers arrive one by one, and a query asks for the product of the last . Keeping them all and multiplying on every query works:

But that's $$O(k)$$ per query, and the follow-up asks for $$O(1)$$.

**Divide two running products.**
After each number, store the product of everything so far, starting from  for "nothing yet":

The last  numbers are the newest product divided by the one from  numbers ago:

**A Zero Starts Over**

**Zero breaks the division.**
After a zero every running product is , and  tells us nothing.

**But zero also makes the answer easy.**
A window that contains a zero is , and a window that doesn't only needs the numbers after it. So start the list over at every zero:

**A window longer than the list reaches the zero.**
The list holds  plus one product for every number since the last zero:

**Complexity**

**Time** $$O(1)$$ for both calls.
**Space** $$O(n)$$: one product for every number since the last zero.

**Bonus: Only 30 Numbers Matter | O(1) Memory**

**A 1 changes nothing.**
Only the numbers above  change a product, and a zero starts over.

**At most 30 numbers are above 1.**
Every product fits in 32 bits, and thirty-one numbers of  or more already give at least $$2^{31}$$, which doesn't fit. So after the last zero there are at most 30 of them, however long the stream gets.

**Store only those, with their positions.**
A query multiplies the stored numbers inside its window. A zero empties both lists, and its position tells whether a window reaches it.

**Complexity**

**Time** $$O(1)$$: a query multiplies at most 30 numbers.
**Space** $$O(1)$$: at most 30 numbers are stored.

_Explanation source: [original post](https://leetcode.com/problems/product-of-the-last-k-numbers/solutions/8621724/)_

```python
class ProductOfNumbers:

    def __init__(self):
        self.prefix = [1]  # prefix[i]: the product of the first i numbers after the last zero

    def add(self, num: int) -> None:
        if num == 0:
            self.prefix = [1]  # a window that reaches this zero is 0, so forget everything before it
        else:
            self.prefix.append(self.prefix[-1] * num)

    def getProduct(self, k: int) -> int:
        if k >= len(self.prefix):  # the window reaches back to a zero
            return 0
        return self.prefix[-1] // self.prefix[-1 - k]
```

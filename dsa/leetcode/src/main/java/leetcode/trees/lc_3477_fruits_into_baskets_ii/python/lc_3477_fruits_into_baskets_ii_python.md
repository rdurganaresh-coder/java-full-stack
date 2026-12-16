[← Back to Trees & Tries](../../README.md)

# 🧩 #3477 — Fruits Into Baskets II (Python)

## 📖 Problem Statement

You are given two arrays of integers, `fruits` and `baskets`, each of length `n`, where `fruits[i]` represents the **quantity** of the `i^th` type of fruit, and `baskets[j]` represents the **capacity** of the `j^th` basket.

From left to right, place the fruits according to these rules:

  * Each fruit type must be placed in the **leftmost available basket** with a capacity **greater than or equal** to the quantity of that fruit type.
  * Each basket can hold **only one** type of fruit.
  * If a fruit type **cannot be placed** in any basket, it remains **unplaced**.



Return the number of fruit types that remain unplaced after all possible allocations are made.

**Example 1:**

**Input:** fruits = [4,2,5], baskets = [3,5,4]

**Output:** 1

**Explanation:**

  * `fruits[0] = 4` is placed in `baskets[1] = 5`.
  * `fruits[1] = 2` is placed in `baskets[0] = 3`.
  * `fruits[2] = 5` cannot be placed in `baskets[2] = 4`.



Since one fruit type remains unplaced, we return 1.

**Example 2:**

**Input:** fruits = [3,6,1], baskets = [6,4,7]

**Output:** 0

**Explanation:**

  * `fruits[0] = 3` is placed in `baskets[0] = 6`.
  * `fruits[1] = 6` cannot be placed in `baskets[1] = 4` (insufficient capacity) but can be placed in the next available basket, `baskets[2] = 7`.
  * `fruits[2] = 1` is placed in `baskets[1] = 4`.



Since all fruits are successfully placed, we return 0.

**Constraints:**

  * `n == fruits.length == baskets.length`
  * `1 <= n <= 100`
  * `1 <= fruits[i], baskets[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3477_FruitsIntoBasketsIi_Approach1_test.py`](../../../../../../test/python/trees/lc_3477_fruits_into_baskets_ii/Solution3477_FruitsIntoBasketsIi_Approach1_test.py) · [`Solution3477_FruitsIntoBasketsIi_Approach2_test.py`](../../../../../../test/python/trees/lc_3477_fruits_into_baskets_ii/Solution3477_FruitsIntoBasketsIi_Approach2_test.py) · [`Solution3477_FruitsIntoBasketsIi_Approach3_test.py`](../../../../../../test/python/trees/lc_3477_fruits_into_baskets_ii/Solution3477_FruitsIntoBasketsIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3477_FruitsIntoBasketsIi_Approach1.py`](./Solution3477_FruitsIntoBasketsIi_Approach1.py)

```python
class Solution3477_FruitsIntoBasketsIi_Approach1:
    def numOfUnplacedFruits(self, fruits: List[int], baskets: List[int]) -> int:
        count = 0
        n = len(baskets)
        for fruit in fruits:
            unset = 1
            for i in range(n):
                if fruit <= baskets[i]:
                    baskets[i] = 0
                    unset = 0
                    break
            count += unset
        return count
```

### 🐍 Python 2: 💡🏅100% Runtime Beat 🚀 | 🧩🚀 Greedy Basket Fill | 🧠 Beginner-Friendly | Fruits Into Baskets I✅✅✅ — [`Solution3477_FruitsIntoBasketsIi_Approach2.py`](./Solution3477_FruitsIntoBasketsIi_Approach2.py)

#### 📝 Explanation

**🍓 3477. Fruits Into Baskets II**

**🔍 Intuition**

Imagine you’re placing fruits into baskets one by one. Each fruit has a size (quantity), and each basket has a fixed capacity.

The rule is simple:
- Place the fruit in the **first basket (from left to right)** that can hold it.
- Each basket can only be used **once**.
- If no basket can fit the fruit, it remains **unplaced**.

This naturally leads us to a **greedy** approach — always try to place each fruit in the earliest basket that fits.

---

**🧠 Approach**

1. Loop through each fruit in the given order.
2. For every fruit, scan from left to right through all baskets.
3. If you find a basket that hasn't been used and its capacity is **greater than or equal to** the fruit:
   - Place the fruit there.
   - Mark the basket as used (set its capacity to `-1`).
   - Move to the next fruit.
4. Keep a count of how many fruits got placed.
5. Finally, return `total fruits - placed fruits` → this gives the number of **unplaced** fruits.

---

**📦 Example**

**🍇 Example 1**

fruits  = [4, 2, 5]
baskets = [3, 5, 4]

Step 1: fruit 4 → basket 5 ✅
Step 2: fruit 2 → basket 3 ✅
Step 3: fruit 5 → basket 4 ❌ (not enough)

Result: 1 fruit unplaced

fruits  = [3, 6, 1]
baskets = [6, 4, 7]

Step 1: fruit 3 → basket 6 ✅
Step 2: fruit 6 → basket 4 ❌ → basket 7 ✅
Step 3: fruit 1 → basket 4 ✅

Result: 0 fruits unplaced

**⏱️ Complexity**

- **Time Complexity:**
  $$O(n^2)$$
  We use a nested loop: for each of the `n` fruits, we potentially scan up to `n` baskets to find a suitable one. Since `n ≤ 100`, this is acceptable and fast in practice.

- **Space Complexity:**
  $$O(1)$$
  We do not use any extra data structures. We modify the `baskets` array in-place to mark used baskets, so the space usage stays constant regardless of input size.

_Explanation source: [original post](https://leetcode.com/problems/fruits-into-baskets-ii/solutions/7045170/)_

```python
class Solution3477_FruitsIntoBasketsIi_Approach2:
    def numOfUnplacedFruits(self, fruits: list[int], baskets: list[int]) -> int:
        n = len(fruits)
        alloted = 0
        for i in range(n):
            for j in range(n):
                if fruits[i] <= baskets[j]:
                    baskets[j] = -1  # mark as used
                    alloted += 1
                    break
        return n - alloted
```

### 🐍 Python 3: Python3 ||  7 lines, for-else      || T/S: 96% / 88% — [`Solution3477_FruitsIntoBasketsIi_Approach3.py`](./Solution3477_FruitsIntoBasketsIi_Approach3.py)

#### 📝 Explanation

Here's the plan:

For each fruit, we iterate through the baskets.

- If we find a basket that can accommodate that fruit, we set the basket value to zero, (which effectively removes that basket from further consideration by subsequent fruits), and we break the basket-loop.

- If we do not find a basket that can accommodate that fruit, we increment the count of un-basketed fruit.

- After all fruits are considered, we return the the count of un-basketed fruits.

[https://leetcode.com/problems/fruits-into-baskets-ii/submissions/1567700933/](https://leetcode.com/problems/fruits-into-baskets-ii/submissions/1567700933/)

I could be wrong, but I think that time complexity is *O*(*FB*) and space complexity is *O*(1), in which *F* ~ `len(fruits)` and *B* ~ `len(baskets)`.

_Explanation source: [original post](https://leetcode.com/problems/fruits-into-baskets-ii/solutions/6515625/)_

```python
class Solution3477_FruitsIntoBasketsIi_Approach3:
    def numOfUnplacedFruits(self, fruits: List[int], baskets: List[int]) -> int:

        n, ans = len(baskets), 0

        for fruit in fruits:
            for i in range(n):
                if fruit <= baskets[i]:
                    baskets[i] = 0
                    break

            else: ans += 1

        return ans
```

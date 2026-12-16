[← Back to Trees & Tries](../../README.md)

# 🧩 #3479 — Fruits Into Baskets III (Python)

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
  * `1 <= n <= 10^5`
  * `1 <= fruits[i], baskets[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3479_FruitsIntoBasketsIii_Approach1_test.py`](../../../../../../test/python/trees/lc_3479_fruits_into_baskets_iii/Solution3479_FruitsIntoBasketsIii_Approach1_test.py) · [`Solution3479_FruitsIntoBasketsIii_Approach2_test.py`](../../../../../../test/python/trees/lc_3479_fruits_into_baskets_iii/Solution3479_FruitsIntoBasketsIii_Approach2_test.py) · [`Solution3479_FruitsIntoBasketsIii_Approach3_test.py`](../../../../../../test/python/trees/lc_3479_fruits_into_baskets_iii/Solution3479_FruitsIntoBasketsIii_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3479_FruitsIntoBasketsIii_Approach1.py`](./Solution3479_FruitsIntoBasketsIii_Approach1.py)

```python
class Solution3479_FruitsIntoBasketsIii_Approach1:
    def numOfUnplacedFruits(self, fruits: List[int], baskets: List[int]) -> int:
        n = len(baskets)
        m = int(math.sqrt(n))
        section = (n + m - 1) // m
        count = 0
        maxV = [0] * section

        for i in range(n):
            maxV[i // m] = max(maxV[i // m], baskets[i])

        for fruit in fruits:
            unset = 1
            for sec in range(section):
                if maxV[sec] < fruit:
                    continue
                choose = 0
                maxV[sec] = 0
                for i in range(m):
                    pos = sec * m + i
                    if pos < n and baskets[pos] >= fruit and not choose:
                        baskets[pos] = 0
                        choose = 1
                    if pos < n:
                        maxV[sec] = max(maxV[sec], baskets[pos])
                unset = 0
                break
            count += unset
        return count
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3479_FruitsIntoBasketsIii_Approach2.py`](./Solution3479_FruitsIntoBasketsIii_Approach2.py)

```python
class SegTree:
    def __init__(self, baskets):
        self.n = len(baskets)
        size = 2 << (self.n - 1).bit_length()
        self.seg = [0] * size
        self._build(baskets, 1, 0, self.n - 1)

    def _maintain(self, o):
        self.seg[o] = max(self.seg[o * 2], self.seg[o * 2 + 1])

    def _build(self, a, o, l, r):
        if l == r:
            self.seg[o] = a[l]
            return
        m = (l + r) // 2
        self._build(a, o * 2, l, m)
        self._build(a, o * 2 + 1, m + 1, r)
        self._maintain(o)

    def find_first_and_update(self, o, l, r, x):
        if self.seg[o] < x:
            return -1
        if l == r:
            self.seg[o] = -1
            return l
        m = (l + r) // 2
        i = self.find_first_and_update(o * 2, l, m, x)
        if i == -1:
            i = self.find_first_and_update(o * 2 + 1, m + 1, r, x)
        self._maintain(o)
        return i


class Solution3479_FruitsIntoBasketsIii_Approach2:
    def numOfUnplacedFruits(self, fruits: List[int], baskets: List[int]) -> int:
        m = len(baskets)
        if m == 0:
            return len(fruits)

        tree = SegTree(baskets)
        count = 0

        for fruit in fruits:
            if tree.find_first_and_update(1, 0, m - 1, fruit) == -1:
                count += 1

        return count
```

### 🐍 Python 3: Most Easily Explained,  NO GPT || Visual Dry Runs to Understand Better || Sqrt Decomposition — [`Solution3479_FruitsIntoBasketsIii_Approach3.py`](./Solution3479_FruitsIntoBasketsIii_Approach3.py)

#### 📝 Explanation

**Video Explanation**

[ Video Language is Hindi, But English Audio Available in setting ]

**Lecture Notes & Thinking Analogy**

> This notes are hand prepared, They are long but ensures you grasp the concept and approach to solve this problem
This Might have illustration, dry run, concept approaches, etc...

>
<details>
<summary><b>Question Explanation + Brute </b> (click)</summary>

</details>

>

> `Time complexity:` $O(N^2)$  `Space complexity:` $O(1)$

<details>
<summary><b>Optimal Approach [ Square Root Decomposition ]</b> (click)</summary>

</details>

>

> `Time complexity:` $O(N * sqrt(N))$  `Space complexity:` $O(sqrt(N))$

_Explanation source: [original post](https://leetcode.com/problems/fruits-into-baskets-iii/solutions/7046672/)_

```python
class Solution3479_FruitsIntoBasketsIii_Approach3:
    def numOfUnplacedFruits(self, fruits: List[int], baskets: List[int]) -> int:
        rem = 0
        n = len(baskets)

        for fruit in fruits:
            placed = False

            for i in range(n):
                if fruit <= baskets[i]:
                    baskets[i] = 0
                    placed = True
                    break

            if not placed:
                rem += 1

        return rem
```

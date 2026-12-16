<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3479 — Fruits Into Baskets III

### *Trees & Tries · Array, Binary Search, Segment Tree, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3479** | 🟡 Medium | Array, Binary Search, Segment Tree, Ordered Set | [`Solution3479_FruitsIntoBasketsIii_Approach1.java`](./Solution3479_FruitsIntoBasketsIii_Approach1.java) · [`Solution3479_FruitsIntoBasketsIii_Approach2.java`](./Solution3479_FruitsIntoBasketsIii_Approach2.java) · [`Solution3479_FruitsIntoBasketsIii_Approach3.java`](./Solution3479_FruitsIntoBasketsIii_Approach3.java) | [Open Problem](https://leetcode.com/problems/fruits-into-baskets-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3479_FruitsIntoBasketsIii_Approach1.java`](./Solution3479_FruitsIntoBasketsIii_Approach1.java)

```java
import java.util.*;

public class Solution3479_FruitsIntoBasketsIii_Approach1 {

    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        int n = baskets.length;
        int m = (int) Math.sqrt(n);
        int section = (n + m - 1) / m;
        int count = 0;
        int[] maxV = new int[section];
        Arrays.fill(maxV, 0);

        for (int i = 0; i < n; i++) {
            maxV[i / m] = Math.max(maxV[i / m], baskets[i]);
        }

        for (int fruit : fruits) {
            int sec;
            int unset = 1;
            for (sec = 0; sec < section; sec++) {
                if (maxV[sec] < fruit) {
                    continue;
                }
                int choose = 0;
                maxV[sec] = 0;
                for (int i = 0; i < m; i++) {
                    int pos = sec * m + i;
                    if (pos < n && baskets[pos] >= fruit && choose == 0) {
                        baskets[pos] = 0;
                        choose = 1;
                    }
                    if (pos < n) {
                        maxV[sec] = Math.max(maxV[sec], baskets[pos]);
                    }
                }
                unset = 0;
                break;
            }
            count += unset;
        }
        return count;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3479_FruitsIntoBasketsIii_Approach2.java`](./Solution3479_FruitsIntoBasketsIii_Approach2.java)

```java
import java.util.*;

public class Solution3479_FruitsIntoBasketsIii_Approach2 {

    private int[] segTree = new int[400007];
    private int[] baskets;

    private void build(int p, int l, int r) {
        if (l == r) {
            segTree[p] = baskets[l];
            return;
        }
        int mid = (l + r) >> 1;
        build(p << 1, l, mid);
        build((p << 1) | 1, mid + 1, r);
        segTree[p] = Math.max(segTree[p << 1], segTree[(p << 1) | 1]);
    }

    private int query(int p, int l, int r, int ql, int qr) {
        if (ql > r || qr < l) {
            return Integer.MIN_VALUE;
        }
        if (ql <= l && r <= qr) {
            return segTree[p];
        }
        int mid = (l + r) >> 1;
        return Math.max(
            query(p << 1, l, mid, ql, qr),
            query((p << 1) | 1, mid + 1, r, ql, qr)
        );
    }

    private void update(int p, int l, int r, int pos, int val) {
        if (l == r) {
            segTree[p] = val;
            return;
        }
        int mid = (l + r) >> 1;
        if (pos <= mid) {
            update(p << 1, l, mid, pos, val);
        } else {
            update((p << 1) | 1, mid + 1, r, pos, val);
        }
        segTree[p] = Math.max(segTree[p << 1], segTree[(p << 1) | 1]);
    }

    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        this.baskets = baskets;
        int m = baskets.length;
        int count = 0;
        if (m == 0) {
            return fruits.length;
        }
        Arrays.fill(segTree, Integer.MIN_VALUE);
        build(1, 0, m - 1);
        for (int i = 0; i < fruits.length; i++) {
            int l = 0;
            int r = m - 1;
            int res = -1;
            while (l <= r) {
                int mid = (l + r) >> 1;
                if (query(1, 0, m - 1, 0, mid) >= fruits[i]) {
                    res = mid;
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            }
            if (res != -1 && baskets[res] >= fruits[i]) {
                update(1, 0, m - 1, res, Integer.MIN_VALUE);
            } else {
                count++;
            }
        }
        return count;
    }
}
```

### 💡 Approach 3: Using Max Segment Tree |✅With Images | [C++/Python/Java] — [`Solution3479_FruitsIntoBasketsIii_Approach3.java`](./Solution3479_FruitsIntoBasketsIii_Approach3.java)

#### 📝 Explanation

**📝 Pre - Requisite To This Solution**

- You must know about what segment trees are and how they work.
- Incase you do not, kindly go through this : [Segment Trees](https://cp-algorithms.com/data_structures/segment_tree.html), its a 15 minute read.
---
**🚀 Using Max Segment Tree**

- The segment tree approach that we're using here is **used to find the maximum element** in a range `[l, r]`.
- For every unique fruit, we find the **earliest basket** where the `basket size >= unique fruit quantity`.
- This can be determined in $$O(log \ n)$$ time per query.
- The two possibilities of finding baskets are :

- Marking the used baskets as `0`, helps us avoid reusing them in the future.
- We can then simply return the value of `unplaced` at the end, which tracks of the number of unique fruits which stay unplaced.
---

**💻 Implementation**

---

---

_Explanation source: [original post](https://leetcode.com/problems/fruits-into-baskets-iii/solutions/7049476/)_

```java
import java.util.*;

public class Solution3479_FruitsIntoBasketsIii_Approach3 {
    int n;
    int[] seg;
    void Update(int p) { 
        seg[p] = Math.max(seg[p << 1], seg[p << 1 | 1]); 
    }
    void Build(int p, int l, int r, int[] baskets) {
        if (l == r) {
            seg[p] = baskets[l];
            return;
        }
        int mid = (l + r) >> 1;
        Build(p << 1, l, mid, baskets);
        Build(p << 1 | 1, mid + 1, r, baskets);
        Update(p);
    }
    void Assign(int x, int v, int p, int l, int r) {
        if (x < l || x > r) {
            return;
        }
        if (l == r) {
            seg[p] = v;
            return;
        }
        int mid = (l + r) >> 1;
        Assign(x, v, p << 1, l, mid);
        Assign(x, v, p << 1 | 1, mid + 1, r);
        Update(p);
    }
    int FirstLarger(int v, int p, int l, int r) {
        if (seg[p] < v) {
            return r + 1;
        }
        if (l == r) {
            return r;
        }
        int mid = (l + r) >> 1;
        int lf = FirstLarger(v, p << 1, l, mid);
        if (lf <= mid) {
            return lf;
        }
        return FirstLarger(v, p << 1 | 1, mid + 1, r);
    }
    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        n = fruits.length;
        seg = new int[4 * n + 1];
        Build(1, 0, n - 1, baskets);
        int res = 0;
        for (int x : fruits) {
            int pos = FirstLarger(x, 1, 0, n - 1);
            if (pos == n) {
                res++;
            } else {
                Assign(pos, 0, 1, 0, n - 1);
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3479_FruitsIntoBasketsIii_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3479_fruits_into_baskets_iii/java/Solution3479_FruitsIntoBasketsIii_Approach1Test.java)
- [`Solution3479_FruitsIntoBasketsIii_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3479_fruits_into_baskets_iii/java/Solution3479_FruitsIntoBasketsIii_Approach2Test.java)
- [`Solution3479_FruitsIntoBasketsIii_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3479_fruits_into_baskets_iii/java/Solution3479_FruitsIntoBasketsIii_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

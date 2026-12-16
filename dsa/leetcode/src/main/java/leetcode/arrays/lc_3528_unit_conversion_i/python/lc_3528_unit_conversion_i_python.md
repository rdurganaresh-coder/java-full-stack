[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3528 — Unit Conversion I (Python)

## 📖 Problem Statement

There are `n` types of units indexed from `0` to `n - 1`. You are given a 2D integer array `conversions` of length `n - 1`, where `conversions[i] = [sourceUnit_i, targetUnit_i, conversionFactor_i]`. This indicates that a single unit of type `sourceUnit_i` is equivalent to `conversionFactor_i` units of type `targetUnit_i`.

Return an array `baseUnitConversion` of length `n`, where `baseUnitConversion[i]` is the number of units of type `i` equivalent to a single unit of type 0. Since the answer may be large, return each `baseUnitConversion[i]` **modulo** `10^9 + 7`.

**Example 1:**

**Input:** conversions = [[0,1,2],[1,2,3]]

**Output:** [1,2,6]

**Explanation:**

  * Convert a single unit of type 0 into 2 units of type 1 using `conversions[0]`.
  * Convert a single unit of type 0 into 6 units of type 2 using `conversions[0]`, then `conversions[1]`.

![](../java/images/lc_3528_unit_conversion_i_img1.png)

**Example 2:**

**Input:** conversions = [[0,1,2],[0,2,3],[1,3,4],[1,4,5],[2,5,2],[4,6,3],[5,7,4]]

**Output:** [1,2,3,8,10,6,30,24]

**Explanation:**

  * Convert a single unit of type 0 into 2 units of type 1 using `conversions[0]`.
  * Convert a single unit of type 0 into 3 units of type 2 using `conversions[1]`.
  * Convert a single unit of type 0 into 8 units of type 3 using `conversions[0]`, then `conversions[2]`.
  * Convert a single unit of type 0 into 10 units of type 4 using `conversions[0]`, then `conversions[3]`.
  * Convert a single unit of type 0 into 6 units of type 5 using `conversions[1]`, then `conversions[4]`.
  * Convert a single unit of type 0 into 30 units of type 6 using `conversions[0]`, `conversions[3]`, then `conversions[5]`.
  * Convert a single unit of type 0 into 24 units of type 7 using `conversions[1]`, `conversions[4]`, then `conversions[6]`.



**Constraints:**

  * `2 <= n <= 10^5`
  * `conversions.length == n - 1`
  * `0 <= sourceUnit_i, targetUnit_i < n`
  * `1 <= conversionFactor_i <= 10^9`
  * It is guaranteed that unit 0 can be converted into any other unit through a **unique** combination of conversions without using any conversions in the opposite direction.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3528_UnitConversionI_Approach1_test.py`](../../../../../../test/python/arrays/lc_3528_unit_conversion_i/Solution3528_UnitConversionI_Approach1_test.py) · [`Solution3528_UnitConversionI_Approach2_test.py`](../../../../../../test/python/arrays/lc_3528_unit_conversion_i/Solution3528_UnitConversionI_Approach2_test.py) · [`Solution3528_UnitConversionI_Approach3_test.py`](../../../../../../test/python/arrays/lc_3528_unit_conversion_i/Solution3528_UnitConversionI_Approach3_test.py)

### 🐍 Python 1: With and Without DFS | C++, Python — [`Solution3528_UnitConversionI_Approach1.py`](./Solution3528_UnitConversionI_Approach1.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
If you notice, this problem can be represented as a graph. More specifically, a tree rooted at `unit 0`, where the conversion from `unit 0` to `unit i` would be the the product of all the factors along that path. The tree will use directed edges as there are no conversions in the opposite direction. We multiply since if we already know (for example) if you need 2 of `unit 1` to make 1 `unit 0` and you need 3 of `unit 2` to make 1 `unit 1` then you need 6 of `unit 2` to make 1 `unit 0`.

Since the graph is represented as a directed tree, we can simply do a dfs starting from 0 to get the amounts for each unit.
**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Without a graph**

Since multiplication is commutative and the graph we're given is a connected tree, we don't actually need to build a graph and do a DFS.

**Edit:** This only works because for some reason all the test cases are topologically sorted.

_Explanation source: [original post](https://leetcode.com/problems/unit-conversion-i/solutions/6689336/)_

```python
class Solution3528_UnitConversionI_Approach1:
    def baseUnitConversions(self, conversions: List[List[int]]) -> List[int]:
        graph = defaultdict(list)

        for src, trg, fac in conversions:
            graph[src].append((trg, fac))

        res = [1] * (len(conversions) + 1)

        def dfs(source, prev):
            for target, factor in graph[source]:
                res[target] = (res[target] * prev * factor) % 1000000007
                dfs(target, res[target])
        dfs(0, 1)

        return res
```

### 🐍 Python 2: Easy Python Solution | Faster than 100% | O(n) — [`Solution3528_UnitConversionI_Approach2.py`](./Solution3528_UnitConversionI_Approach2.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(n)$$

**Note**

At the time of me solving this problem all the `conversions` are in a particular order of flow as shown in example 1.
But if in future they introduce a test case where the order is not maintained then before running the loop on `conversations`, they need to be sorted from 0 to n in ascending order.

_Explanation source: [original post](https://leetcode.com/problems/unit-conversion-i/solutions/6693059/)_

```python
class Solution3528_UnitConversionI_Approach2:
    def baseUnitConversions(self, conversions: List[List[int]]) -> List[int]:
        ret = [1] * (len(conversions)+1)

        for c in conversions:
            ret[c[1]] = (ret[c[0]]*c[2]) % 1000000007

        return ret
```

### 🐍 Python 3: Beats 100% 3 line Code , No Graph — [`Solution3528_UnitConversionI_Approach3.py`](./Solution3528_UnitConversionI_Approach3.py)

#### 📝 Explanation

**Complexity**

- Time complexity:
 O(N)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/unit-conversion-i/solutions/6689400/)_

```python
class Solution3528_UnitConversionI_Approach3:
    def baseUnitConversions(self, conversions: List[List[int]]) -> List[int]:
        ans = [1]*(len(conversions)+1)
        for start,end,cost in conversions:
            ans[end] =  (ans[start]*cost)%(10**9+7)

        return ans
```

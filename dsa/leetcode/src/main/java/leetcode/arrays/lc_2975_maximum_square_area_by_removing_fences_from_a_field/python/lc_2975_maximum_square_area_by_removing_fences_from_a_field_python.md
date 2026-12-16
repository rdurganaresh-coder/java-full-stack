[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2975 — Maximum Square Area by Removing Fences From a Field (Python)

## 📖 Problem Statement

There is a large `(m - 1) x (n - 1)` rectangular field with corners at `(1, 1)` and `(m, n)` containing some horizontal and vertical fences given in arrays `hFences` and `vFences` respectively.

Horizontal fences are from the coordinates `(hFences[i], 1)` to `(hFences[i], n)` and vertical fences are from the coordinates `(1, vFences[i])` to `(m, vFences[i])`.

Return _the**maximum** area of a **square** field that can be formed by **removing** some fences (**possibly none**) or _`-1` _if it is impossible to make a square field_.

Since the answer may be large, return it **modulo** `10^9 + 7`.

**Note:** The field is surrounded by two horizontal fences from the coordinates `(1, 1)` to `(1, n)` and `(m, 1)` to `(m, n)` and two vertical fences from the coordinates `(1, 1)` to `(m, 1)` and `(1, n)` to `(m, n)`. These fences **cannot** be removed.

**Example 1:**

![](../java/images/lc_2975_maximum_square_area_by_removing_fences_from_a_field_img1.png)
    
    
    **Input:** m = 4, n = 3, hFences = [2,3], vFences = [2]
    **Output:** 4
    **Explanation:** Removing the horizontal fence at 2 and the vertical fence at 2 will give a square field of area 4.
    

**Example 2:**

![](../java/images/lc_2975_maximum_square_area_by_removing_fences_from_a_field_img2.png)
    
    
    **Input:** m = 6, n = 7, hFences = [2], vFences = [4]
    **Output:** -1
    **Explanation:** It can be proved that there is no way to create a square field by removing fences.
    

**Constraints:**

  * `3 <= m, n <= 10^9`
  * `1 <= hFences.length, vFences.length <= 600`
  * `1 < hFences[i] < m`
  * `1 < vFences[i] < n`
  * `hFences` and `vFences` are unique.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach1_test.py`](../../../../../../test/python/arrays/lc_2975_maximum_square_area_by_removing_fences_from_a_field/Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach1_test.py) · [`Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach2_test.py`](../../../../../../test/python/arrays/lc_2975_maximum_square_area_by_removing_fences_from_a_field/Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach2_test.py) · [`Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach3_test.py`](../../../../../../test/python/arrays/lc_2975_maximum_square_area_by_removing_fences_from_a_field/Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach1.py`](./Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach1.py)

```python
class Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach1:
    def get_edges(self, fences: List[int], border: int) -> set:
        points = sorted([1] + fences + [border])
        return {
            points[j] - points[i]
            for i in range(len(points))
            for j in range(i + 1, len(points))
        }

    def maximizeSquareArea(
        self, m: int, n: int, hFences: List[int], vFences: List[int]
    ) -> int:
        MOD = 10**9 + 7
        h_edges = self.get_edges(hFences, m)
        v_edges = self.get_edges(vFences, n)

        max_edge = max(h_edges & v_edges, default=0)
        return (max_edge * max_edge) % MOD if max_edge else -1
```

### 🐍 Python 2: ✅ Beats100% | Set Intersection | Simple Approach — [`Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach2.py`](./Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach2.py)

#### 📝 Explanation

**Intuition**

The core problem asks for the largest square area. A square is defined by having equal width and height. Since we can remove any internal fences, any two horizontal fences can serve as the top and bottom of our square, and any two vertical fences can serve as the left and right sides. Therefore, a square of side length $k$ is possible if and only if There exists a pair of horizontal fences with a distance of $k$ between them. There exists a pair of vertical fences with a distance of $k$ between them.The problem effectively simplifies to - Find the largest number that appears in both the set of all possible horizontal distances and the set of all possible vertical distances.

**Approach**

1. **Include Boundaries:** The edges of the field `1` and `m` (for height) and `1` and `n` (for width) act as fences. We append these to our `hFences` and `vFences` lists respectively.
2. **Generate Horizontal Gaps:** We iterate through every possible pair of horizontal fences. We calculate the absolute difference between them and store these differences in a Hash Set `(stt)`. This allows for $O(1)$ average time complexity when checking for existence later.
3. **Check Vertical Gaps:** We iterate through every possible pair of vertical fences. For each pair, we calculate the difference (width).
4. **Find Intersection:** We immediately check if this vertical width exists in our horizontal `stt`. If it does, it means we can form a square of this size. We update our `ans` variable to keep track of the maximum valid size found.
5. **Result:** If `ans` remains 0, no common side length was found (return -1). Otherwise, we return the area `(ans * ans)` modulo $10^9 + 7$.

**Complexity**

- Time complexity: $$O(H^2 + V^2)$$
Let $H$ be the number of horizontal fences and $V$ be the number of vertical fences. We iterate through all pairs of horizontal fences ($O(H^2)$) to populate the set, and all pairs of vertical fences ($O(V^2)$) to check for matches.

- Space complexity: $$O(H^2)$$
We store the differences of all horizontal pairs in a HashSet. In the worst case, all differences are unique, requiring space proportional to the square of the number of horizontal fences.

_Explanation source: [original post](https://leetcode.com/problems/maximum-square-area-by-removing-fences-from-a-field/solutions/7498517/)_

```python
class Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach2:
    def maximizeSquareArea(self, m: int, n: int, hFences: List[int], vFences: List[int]) -> int:
        hFences.extend([1, m])
        vFences.extend([1, n])

        stt = set()
        ans = 0

        for i in range(len(hFences)):
            for j in range(i+1, len(hFences)):
                stt.add(abs(hFences[j]-hFences[i]))

        for i in range(len(vFences)):
            for j in range(i+1, len(vFences)):
                val = abs(vFences[j]-vFences[i])
                if val in stt:
                    ans = max(ans, val)

        if ans == 0:
            return -1
        return (ans*ans)%(10**9+7)
```

### 🐍 Python 3: Python3 ||  Find greatest match 1st  || T/S: 99% / 80% — [`Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach3.py`](./Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach3.py)

#### 📝 Explanation

Similar to other posts, but in this post we iterate greater to smaller in the vertical second iteration of the vertical fences. Thus, the first match we find for *rgt - lft* is the optimal match for that value of *lft*. (see the `<-- *` in the code.)

[https://leetcode.com/problems/maximum-square-area-by-removing-fences-from-a-field/submissions/1886376237/](https://leetcode.com/problems/maximum-square-area-by-removing-fences-from-a-field/submissions/1886376237/)

I could be wrong, but I think that time complexity is *O*(*M* ^2 + *N* ^2) and space complexity is *O*(*M* ^2 + *N*), in which *M, N* ~ `len(hFences), len(vFences)`.

_Explanation source: [original post](https://leetcode.com/problems/maximum-square-area-by-removing-fences-from-a-field/solutions/7498336/)_

```python
class Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach3:
    def maximizeSquareArea(self, m: int, n: int, hFences: List[int],
                                 vFences: List[int]) -> int:

        deltas, mxDelta = set(), 0
        hFences = sorted(chain(hFences, [1, m]))
        vFences = sorted(chain(vFences, [1, n]))

        for i, top in enumerate(hFences):
            for bot in hFences[i+1:]:
                deltas.add(bot - top)

        for i, lft in enumerate(vFences):
            for rgt in vFences[i+1:][::-1]:   #  <-- * 
                delta = rgt - lft
                if delta <= mxDelta or delta not in deltas: continue
                mxDelta = delta
                break

        if mxDelta == 0: return -1
        return pow(mxDelta, 2, 1_000_000_007)
```

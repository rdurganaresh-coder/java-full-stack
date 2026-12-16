<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2975 — Maximum Square Area by Removing Fences From a Field

### *Arrays, Hashing & Greedy · Array, Hash Table, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2975** | 🟡 Medium | Array, Hash Table, Enumeration | [`Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach1.java`](./Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach1.java) · [`Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach2.java`](./Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach2.java) · [`Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach3.java`](./Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-square-area-by-removing-fences-from-a-field/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a large `(m - 1) x (n - 1)` rectangular field with corners at `(1, 1)` and `(m, n)` containing some horizontal and vertical fences given in arrays `hFences` and `vFences` respectively.

Horizontal fences are from the coordinates `(hFences[i], 1)` to `(hFences[i], n)` and vertical fences are from the coordinates `(1, vFences[i])` to `(m, vFences[i])`.

Return _the**maximum** area of a **square** field that can be formed by **removing** some fences (**possibly none**) or _`-1` _if it is impossible to make a square field_.

Since the answer may be large, return it **modulo** `10^9 + 7`.

**Note:** The field is surrounded by two horizontal fences from the coordinates `(1, 1)` to `(1, n)` and `(m, 1)` to `(m, n)` and two vertical fences from the coordinates `(1, 1)` to `(m, 1)` and `(1, n)` to `(m, n)`. These fences **cannot** be removed.

**Example 1:**

![](./images/lc_2975_maximum_square_area_by_removing_fences_from_a_field_img1.png)
    
    
    **Input:** m = 4, n = 3, hFences = [2,3], vFences = [2]
    **Output:** 4
    **Explanation:** Removing the horizontal fence at 2 and the vertical fence at 2 will give a square field of area 4.
    

**Example 2:**

![](./images/lc_2975_maximum_square_area_by_removing_fences_from_a_field_img2.png)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach1.java`](./Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach1.java)

```java
import java.util.*;

public class Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach1 {

    public int maximizeSquareArea(int m, int n, int[] hFences, int[] vFences) {
        Set<Integer> hEdges = getEdges(hFences, m);
        Set<Integer> vEdges = getEdges(vFences, n);

        long res = 0;
        for (int e : hEdges) {
            if (vEdges.contains(e)) {
                res = Math.max(res, e);
            }
        }

        if (res == 0) {
            return -1;
        } else {
            return (int) ((res * res) % 1000000007);
        }
    }

    private Set<Integer> getEdges(int[] fences, int border) {
        Set<Integer> set = new HashSet<>();
        List<Integer> list = new ArrayList<>();

        for (int fence : fences) {
            list.add(fence);
        }

        list.add(1);
        list.add(border);
        Collections.sort(list);

        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                set.add(list.get(j) - list.get(i));
            }
        }

        return set;
    }
}
```

### 💡 Approach 2: ✅ Beats100% | Set Intersection | Simple Approach — [`Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach2.java`](./Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach2.java)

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

```java
import java.util.*;

public class Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach2 {
    public int maximizeSquareArea(int m, int n, int[] hFences, int[] vFences) {
        List<Integer> hList = new ArrayList<>();
        for (int h : hFences) hList.add(h);
        hList.add(1);
        hList.add(m);

        List<Integer> vList = new ArrayList<>();
        for (int v : vFences) vList.add(v);
        vList.add(1);
        vList.add(n);

        Set<Integer> stt = new HashSet<>();
        long ans = 0;

        for (int i = 0; i < hList.size(); i++) {
            for (int j = i + 1; j < hList.size(); j++) {
                stt.add(Math.abs(hList.get(j) - hList.get(i)));
            }
        }

        for (int i = 0; i < vList.size(); i++) {
            for (int j = i + 1; j < vList.size(); j++) {
                int val = Math.abs(vList.get(j) - vList.get(i));
                if (stt.contains(val)) {
                    ans = Math.max(ans, val);
                }
            }
        }

        if (ans == 0) {
            return -1;
        }

        long MOD = 1_000_000_007;
        return (int) ((ans * ans) % MOD);
    }
}
```

### 💡 Approach 3: ✅Beats 93% || Simple solution with explanation, Find maximum common gap || C++, Java — [`Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach3.java`](./Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- The problem asks for the largest square. A square is formed by choosing `two horizontal fences and two vertical fences` such that the distance between the horizontal lines `equals` the distance between the vertical lines.

**Key Realization**: We shouldn't compare the absolute positions of the fences (e.g., "is there a fence at index 5 in both?"). Instead, `we must compare the Gaps (distances) between every pair of fences`.
- If we have horizontal fences at `y=1 and y=4`, we have a strip of height `3`.
- If we have vertical fences at `x=2 and x=5`, we have a strip of width `3`.
- Since `height == width`, these four fences form a valid square of side `3`.
- Because the number of fences is small (`N≤600`), we can brute-force all possible gaps (`N^2`) efficiently.
**Approach**

<!-- Describe your approach to solving the problem. -->
- **Add Boundaries:** The edges of the field (`1` and `m` for horizontal, `1` and `n` for vertical) count as fences. Add them to the input lists.
- **Sort:** `Sort` both fence lists to process them in order.
- **Collect Horizontal Gaps:** Iterate through every pair of horizontal fences `(i, j)`, calculate the gap `hFences[j] - hFences[i]`, and store these gaps in a `HashSet`.
- **Check Vertical Gaps:** Iterate through every pair of vertical fences. Calculate the gap. If this gap exists in our Horizontal Gap `HashSet`, it means we can form a square!
- **Track Maximum:** Keep track of the largest matching gap found.
- **Modulo Arithmetic:** Calculate `(maxGap * maxGap) % 10^9 + 7`. Note that we calculate the area using long long to prevent overflow before applying the modulo.
**Complexity**

- Time complexity: **`O(H^2 + V^2)`**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: **`O(H^2)`**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-square-area-by-removing-fences-from-a-field/solutions/7498271/)_

```java
import java.util.*;

public class Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach3 {
    public int maximizeSquareArea(int m, int n, int[] hFences, int[] vFences) {
        // 1. Add implicit boundary fences to new lists
        // We use Arrays to facilitate sorting and resizing
        int[] h = Arrays.copyOf(hFences, hFences.length + 2);
        h[hFences.length] = 1;
        h[hFences.length + 1] = m;
        
        int[] v = Arrays.copyOf(vFences, vFences.length + 2);
        v[vFences.length] = 1;
        v[vFences.length + 1] = n;

        // 2. Sort arrays
        Arrays.sort(h);
        Arrays.sort(v);

        // 3. Store all possible horizontal gaps
        Set<Integer> hGaps = new HashSet<>();
        for (int i = 0; i < h.length; i++) {
            for (int j = i + 1; j < h.length; j++) {
                hGaps.add(h[j] - h[i]);
            }
        }

        // 4. Check vertical gaps
        long maxSide = -1;
        for (int i = 0; i < v.length; i++) {
            for (int j = i + 1; j < v.length; j++) {
                int currentGap = v[j] - v[i];
                if (hGaps.contains(currentGap)) {
                    maxSide = Math.max(maxSide, currentGap);
                }
            }
        }

        if (maxSide == -1) return -1;

        // 5. Return result modulo 10^9 + 7
        long MOD = 1_000_000_007;
        return (int) ((maxSide * maxSide) % MOD);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2975_maximum_square_area_by_removing_fences_from_a_field/java/Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach1Test.java)
- [`Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2975_maximum_square_area_by_removing_fences_from_a_field/java/Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach2Test.java)
- [`Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2975_maximum_square_area_by_removing_fences_from_a_field/java/Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

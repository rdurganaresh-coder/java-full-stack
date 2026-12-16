<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1840 — Maximum Building Height

### *Bit Manipulation & Math · Array, Math, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1840** | 🔴 Hard | Array, Math, Sorting | [`Solution1840_MaximumBuildingHeight_Approach1.java`](./Solution1840_MaximumBuildingHeight_Approach1.java) · [`Solution1840_MaximumBuildingHeight_Approach2.java`](./Solution1840_MaximumBuildingHeight_Approach2.java) · [`Solution1840_MaximumBuildingHeight_Approach3.java`](./Solution1840_MaximumBuildingHeight_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-building-height/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You want to build `n` new buildings in a city. The new buildings will be built in a line and are labeled from `1` to `n`.

However, there are city restrictions on the heights of the new buildings:

  * The height of each building must be a non-negative integer.
  * The height of the first building **must** be `0`.
  * The height difference between any two adjacent buildings **cannot exceed** `1`.



Additionally, there are city restrictions on the maximum height of specific buildings. These restrictions are given as a 2D integer array `restrictions` where `restrictions[i] = [id_i, maxHeight_i]` indicates that building `id_i` must have a height **less than or equal to** `maxHeight_i`.

It is guaranteed that each building will appear **at most once** in `restrictions`, and building `1` will **not** be in `restrictions`.

Return _the**maximum possible height** of the **tallest** building_.

**Example 1:**

![](./images/lc_1840_maximum_building_height_img1.png)
    
    
    **Input:** n = 5, restrictions = [[2,1],[4,1]]
    **Output:** 2
    **Explanation:** The green area in the image indicates the maximum allowed height for each building.
    We can build the buildings with heights [0,1,2,1,2], and the tallest building has a height of 2.

**Example 2:**

![](./images/lc_1840_maximum_building_height_img2.png)
    
    
    **Input:** n = 6, restrictions = []
    **Output:** 5
    **Explanation:** The green area in the image indicates the maximum allowed height for each building.
    We can build the buildings with heights [0,1,2,3,4,5], and the tallest building has a height of 5.
    

**Example 3:**

![](./images/lc_1840_maximum_building_height_img3.png)
    
    
    **Input:** n = 10, restrictions = [[5,3],[2,5],[7,4],[10,3]]
    **Output:** 5
    **Explanation:** The green area in the image indicates the maximum allowed height for each building.
    We can build the buildings with heights [0,1,2,3,3,4,4,5,4,3], and the tallest building has a height of 5.
    

**Constraints:**

  * `2 <= n <= 10^9`
  * `0 <= restrictions.length <= min(n - 1, 10^5)`
  * `2 <= id_i <= n`
  * `id_i` is **unique**.
  * `0 <= maxHeight_i <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1840_MaximumBuildingHeight_Approach1.java`](./Solution1840_MaximumBuildingHeight_Approach1.java)

```java
import java.util.*;

public class Solution1840_MaximumBuildingHeight_Approach1 {

    public int maxBuilding(int n, int[][] restrictions) {
        // Convert the constraints to a list for manipulation
        List<int[]> r = new ArrayList<>();
        for (int[] res : restrictions) {
            r.add(new int[] { res[0], res[1] });
        }

        // Add restriction (1, 0)
        r.add(new int[] { 1, 0 });
        // Sort by position
        r.sort((a, b) -> Integer.compare(a[0], b[0]));
        // Add restriction (n, n-1)
        if (r.get(r.size() - 1)[0] != n) {
            r.add(new int[] { n, n - 1 });
        }

        int m = r.size();

        // Pass restrictions from left to right
        for (int i = 1; i < m; ++i) {
            int dist = r.get(i)[0] - r.get(i - 1)[0];
            r.get(i)[1] = Math.min(r.get(i)[1], r.get(i - 1)[1] + dist);
        }

        // Pass restrictions from right to left
        for (int i = m - 2; i >= 0; --i) {
            int dist = r.get(i + 1)[0] - r.get(i)[0];
            r.get(i)[1] = Math.min(r.get(i)[1], r.get(i + 1)[1] + dist);
        }

        int ans = 0;
        for (int i = 0; i < m - 1; ++i) {
            // Calculate the maximum height of the buildings between r[i][0] and r[i][1]
            int dist = r.get(i + 1)[0] - r.get(i)[0];
            int best = (dist + r.get(i)[1] + r.get(i + 1)[1]) / 2;
            ans = Math.max(ans, best);
        }

        return ans;
    }
}
```

### 💡 Approach 2: Maximum Building Height | Greedy | Linear Algebra | Math Explanation — [`Solution1840_MaximumBuildingHeight_Approach2.java`](./Solution1840_MaximumBuildingHeight_Approach2.java)

#### 📝 Explanation

---

**Peak Between Two Buildings**

Let's consider two restricted buildings whose $heights$ are known (with an arbitrary distance between them):

- How do we find the maximum possible $peak$ without creating the elements in between?
<div align=center>

</div>

---
Since we know the $difference$ between two neighbors must be $\le 1$.
Also, we have the given $x=id$ and $y=height$ values.

Then, we can model a set of $linear~equations$:

<div align=center>

</div>

- $Eq. 1$: Moving from $left$ to $right$, the slope is increasing with $m = 1$.
- $Eq. 2$: In reverse, the slope is decreasing with $m = -1$.

---

**Linear Algebra**

Using the $point-slope$ form of linear equation:

$$
\begin{aligned}
y - y_0 = m(x - x_0)

\end{aligned}
$$

We can derive the two linear equations as:

$$
\begin{aligned}
y - y_1 &= 1(x - x_1)&&&y - y_2 &= -1(x - x_2)\\
y &= x - x_1 + y_1&&&  y &= -x + x_2 + y_2
\end{aligned}
$$

We can find the $y_{peak}$ by computing the $intersection$ of the two linear equations:

$$
\begin{aligned}
x - x_1 + y_1 &= -x + x_2 + y_2\\
x &= \frac{x_1 + x_2 - y_1 + y_2}{2}
\end{aligned}
$$

Solve for $y$:

$$
\begin{aligned}
y &= x - x_1 + y_1\\
&= \left(\frac{x_1 + x_2 - y_1 + y_2}{2}\right) - x_1 + y_1\\
&= \frac{x_1 + x_2 - y_1 + y_2 - 2x_1 + 2y_1}{2}\\
y &= \frac{y_1 + y_2 + x_2 - x_1}{2}\\
y_{peak} &= \boxed{\left\lfloor\frac{y_1 + y_2 + x_2 - x_1}{2}\right\rfloor}
\end{aligned}
$$

---

Note that if there are no $restrictions$, we can build the buildings with linearly increasing heights with $m=1$, and the maximum peak is simply $n - 1$.

<div align=center>

</div>

> For any given id $x$, the height cannot exceed more than $x-1$.

---

**Restriction Array**

In this problem, we are given an array of $restrictions$, which limit the height of a building.

After $sorting$ and $preprocessing$, the objective becomes very simple:
- We only need to find the $peak$ between each pair of adjacent elements.

<div align=center>

</div>

To make the boundaries easier to process, we add $sentinel$ elements to both ends:

$$
\begin{aligned}
front &= [0,1]\\
back &= [n,n-1]\\
\end{aligned}
$$

> The $back$ comparison can be implemented in the $return$ statement.

---

**Shaving Off Extra Height Restrictions**

<div align=center>

</div>

We must ensure the baseline height restrictions $y_1$ and $y_2$ are physically reachable.

- If a $height~restriction$ is too high to be reached from its neighbor using the maximum slope of $1$,
- then it is mathematically impossible and will cause the $peak$ formula to return an unrealistic, inflated value.

---

**Using the same slope formula**

- The maximum height difference between two buildings is strictly bounded by their horizontal distance:

$$
\begin{aligned}
\Delta y &\le\Delta x\\

\end{aligned}
$$

Solving for the current building's height $y_2$:

$$
\begin{aligned}
y_2 - y_1 &\le \Delta x\\
y_2 &\le y_1 + \Delta x\\
y_{cap} &\le \boxed{y_1 + |x_2 - x_1|}
\end{aligned}
$$

Apply this in both the $forward$ and $backward$ passes.

---
**Given**

<div align=center>

</div>

As mentioned earlier, after processing the restrictions:
- We compute the $peak$ between each pair of adjacent elements.
- Finally, determine the $global~maximum$.

---

>The code is intended to fit the explanation, so it might not be as fast.

**Time Complexity:** $O(r\log r)$
**Space Complexity:** $O(1)~or~O(r)$

_Explanation source: [original post](https://leetcode.com/problems/maximum-building-height/solutions/8346225/)_

```java
import java.util.*;

public class Solution1840_MaximumBuildingHeight_Approach2 {
    public int maxBuilding(int num, int[][] restrictions) {
        List<int[]> r = new ArrayList<>(Arrays.asList(restrictions));
        r.add(new int[]{1, 0});
        r.sort((a, b) -> Integer.compare(a[0], b[0]));
        int n = r.size();

        for (int i = 1; i < n; i++)
            r.get(i)[1] = yCap(r.get(i - 1), r.get(i));

        for (int i = n - 2; i >= 0; i--)
            r.get(i)[1] = yCap(r.get(i + 1), r.get(i));

        int res = 0;
        for (int i = 1; i < n; i++)
            res = Math.max(res, yPeak(r.get(i - 1), r.get(i)));

        return Math.max(res, r.get(n - 1)[1] + num - r.get(n - 1)[0]);
    }

    int yCap(int[] l, int[] b) {
        return Math.min(b[1], l[1] + Math.abs(b[0] - l[0]));
    }

    int yPeak(int[] l, int[] b) {
        return (l[1] + b[1] + b[0] - l[0]) >> 1;
    }
}
```

### 💡 Approach 3: Constraint Propagation + Peak Calculation | video solution available — [`Solution1840_MaximumBuildingHeight_Approach3.java`](./Solution1840_MaximumBuildingHeight_Approach3.java)

#### 📝 Explanation

**Intuition**

**Approach**

1. as it is given that adjacent buildings should have a height difference of 1. so if a building has height h, then a building d positions away can have at most height h + d.
2.

- example:
(2,1) and (5,5)
d = 3
Starting from height 1, the tallest possible height at building 5 is:
1 => 2 => 3 => 4
Therefore (5,5) must be reduced to (5,4)
- so to update the restriction as per the rules, we do the left to right pass.
3.

- similarly to tighten the restriction from the right side, we do a right to left pass.
4. after doing both right to left and left to right pass, now every builidng store the heigth that it can achieve following restrictions from both the sides.
5. now we will find the tallest building:
- suppose we have two building (i,hi) and (j,hj). now we need to find the tallest builiding between them.
- let that builiding be x, at a t distance away from ith building.

- so now between every restriction, we find the tallest building using the formual.
**6. overall steps**

- add the boundary restriction:
(1,0) and if there is no restriction for nth building then (n,n-1)
- sort the restrictions
- do the left to right pass
- do the right to left pass
- find the peaks or tallest building between the restriction
- return the max height of the building

**Complexity**

- Time complexity:
Sorting: O(k log k)
Left-to-right pass: O(k)
Right-to-left pass: O(k)
Peak computation: O(k)

Total: O(k log k)
where k is the size of restrictions array

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/maximum-building-height/solutions/8346088/)_

```java
import java.util.*;

public class Solution1840_MaximumBuildingHeight_Approach3 {
    public int maxBuilding(int n, int[][] restrictions) {
        List<int[]> list = new ArrayList<>();

        for (int[] r : restrictions) {
            list.add(new int[]{r[0], r[1]});
        }

        list.add(new int[]{1, 0});
        list.sort((a, b) -> Integer.compare(a[0], b[0]));

        if (list.get(list.size() - 1)[0] != n) {
            list.add(new int[]{n, n - 1});
        }

        int m = list.size();

        // Left -> Right
        for (int i = 1; i < m; i++) {
            int dist = list.get(i)[0] - list.get(i - 1)[0];
            list.get(i)[1] =Math.min(list.get(i)[1],list.get(i - 1)[1] + dist);
        }

        // Right -> Left
        for (int i = m - 2; i >= 0; i--) {
            int dist = list.get(i + 1)[0] - list.get(i)[0];
            list.get(i)[1] =Math.min(list.get(i)[1],list.get(i + 1)[1] + dist);
        }

        long ans = 0;

        for (int i = 1; i < m; i++) {
            long x1 = list.get(i - 1)[0];
            long h1 = list.get(i - 1)[1];

            long x2 = list.get(i)[0];
            long h2 = list.get(i)[1];

            long d = x2 - x1;
            ans = Math.max(ans, (h1 + h2 + d) / 2);
        }

        return (int) ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1840_MaximumBuildingHeight_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1840_maximum_building_height/java/Solution1840_MaximumBuildingHeight_Approach1Test.java)
- [`Solution1840_MaximumBuildingHeight_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1840_maximum_building_height/java/Solution1840_MaximumBuildingHeight_Approach2Test.java)
- [`Solution1840_MaximumBuildingHeight_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1840_maximum_building_height/java/Solution1840_MaximumBuildingHeight_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

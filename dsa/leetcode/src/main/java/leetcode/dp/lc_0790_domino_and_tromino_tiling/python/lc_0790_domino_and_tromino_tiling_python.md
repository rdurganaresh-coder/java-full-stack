[← Back to Dynamic Programming](../../README.md)

# 🧩 #790 — Domino and Tromino Tiling (Python)

## 📖 Problem Statement

You have two types of tiles: a `2 x 1` domino shape and a tromino shape. You may rotate these shapes.

![](../java/images/lc_0790_domino_and_tromino_tiling_img1.jpg)

Given an integer n, return _the number of ways to tile an_ `2 x n` _board_. Since the answer may be very large, return it **modulo** `10^9 + 7`.

In a tiling, every square must be covered by a tile. Two tilings are different if and only if there are two 4-directionally adjacent cells on the board such that exactly one of the tilings has both squares occupied by a tile.

**Example 1:**

![](../java/images/lc_0790_domino_and_tromino_tiling_img2.jpg)
    
    
    **Input:** n = 3
    **Output:** 5
    **Explanation:** The five different ways are shown above.
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** 1
    

**Constraints:**

  * `1 <= n <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0790_DominoAndTrominoTiling_Approach1_test.py`](../../../../../../test/python/dp/lc_0790_domino_and_tromino_tiling/Solution0790_DominoAndTrominoTiling_Approach1_test.py) · [`Solution0790_DominoAndTrominoTiling_Approach2_test.py`](../../../../../../test/python/dp/lc_0790_domino_and_tromino_tiling/Solution0790_DominoAndTrominoTiling_Approach2_test.py) · [`Solution0790_DominoAndTrominoTiling_Approach3_test.py`](../../../../../../test/python/dp/lc_0790_domino_and_tromino_tiling/Solution0790_DominoAndTrominoTiling_Approach3_test.py)

### 🐍 Python 1: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution0790_DominoAndTrominoTiling_Approach1.py`](./Solution0790_DominoAndTrominoTiling_Approach1.py)

#### 📝 Explanation

----

---

---

**💡 Intuition**

We need to count how many ways to tile a 2×n board using:

* Dominoes (1×2 or 2×1),
* Trominoes (L-shaped tiles covering 3 squares).

This is a **Dynamic Programming** problem where the state depends on the previous 3 states.

---

**✅ Approach (Bottom-Up DP)**

Let `dp[i]` = number of ways to tile a 2×i board.

**Base cases:**

* `dp[0] = 1`: empty board
* `dp[1] = 1`: one vertical domino
* `dp[2] = 2`: two vertical or two horizontal dominoes
* `dp[3] = 5`: manually count (3 domino-only options + 2 with trominoes)

**Transition formula:**

$$
dp[n] = 2 \cdot dp[n-1] + dp[n-3]
$$

Why?

* Extend `dp[n-1]` by a vertical domino in 2 ways (to cover extra tromino formations).
* Add new combinations from `dp[n-3]` due to L-shaped tromino patterns.

Take modulo `1e9 + 7` to handle large values.

---

**🧮 Complexity**

* **Time complexity**: O(n)
* **Space complexity**: O(n)
----

----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/domino-and-tromino-tiling/solutions/6716200/)_

```python
class Solution0790_DominoAndTrominoTiling_Approach1:
    def numTilings(self, n: int) -> int:
        MOD = 10**9 + 7
        if n <= 1:
            return 1
        if n == 2:
            return 2
        if n == 3:
            return 5

        dp = [0] * (n + 1)
        dp[0], dp[1], dp[2], dp[3] = 1, 1, 2, 5

        for i in range(4, n + 1):
            dp[i] = (2 * dp[i - 1] + dp[i - 3]) % MOD

        return dp[n]
```

### 🐍 Python 2: Intuitive approach using 3 DP arrays — [`Solution0790_DominoAndTrominoTiling_Approach2.py`](./Solution0790_DominoAndTrominoTiling_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Since this problem asks for the number of different ways to tile a grid, we can come to the conclusion that dynamic programming should be used.
**Approach**

<!-- Describe your approach to solving the problem. -->
First, let's find the different possible orientations of a domino / tromino:

We can use dynamic programming to help solve Full[n] = # of different tilings to form a 2xn grid. Note that full means that the grid is a full rectange, where every tile in the grid is filled.

Like any dynamic programming problem, we can assume we know what Full[n-x] is, where x <= n. Our goal is to fill the nth space completely to form a full 2xn grid. To achieve this, there are 4 possible pieces that can be placed so that the nth space in the grid is compeltely full:

1. We can place a vertical piece right at the nth spot. This means we can use whatever Full[n-1] was, and put a vertical piece to get the number of possible tilings in a 2xn grid using a vertical piece at the end.

2. We can place 2 horizontal pieces stacked on top of each other ending on the nth spot. Since these horizontal tiles take up 2 spaces, we can use Full[n-2] to get the number of possible tilings in a 2xn grid using 2 horizontal pieces at the end.

3. We can place a tromino in this specific orientation such that the nth spot is filled, but notice how we can’t use Full because the green portion has a **top space missing**. This is an indication that we need an additional dp array to store grids that have a top space missing.

4. We can place a tromino in this specific orientation such that the nth spot is filled, but notice how we can’t use Full because the green portion has a **bottom space missing**. This is an indication that we need an additional dp array to store grids that have a bottom space missing.

**TopMissing dp array**

Let’s call this dp array ‘TopMissing’, where TopMissing[n] = all possible tilings such that a 2xn grid has the top right spot missing. In other words, the nth space has a top spot missing.

So going back to (3) where we placed a tromino at the end of a TopMissing grid:

We can use TopMissing[n-1] to get the number of possible tilings in a 2xn grid using this specific tromino as the end piece.

**BottomMissing dp array**

This dp array is similar to the TopMissing except this time, the grid has a bottom right spot missing.

So going back to (4) where we placed a tromino at the end of a BottomMissing grid:

We can use BottomMissing[n-1] to get the number of possible tilings in a 2xn grid using this specific tromino as the end piece.

**Putting it all together**

Now that we accounted for all possible tile placements at the nth spot, we can come up with this recurrence relation:

Notice how we are able to update Full[i] at every iteration, but not TopMissing[i] or BottomMissing[i]

TopMissing[n]:
For this, we need to think about what pieces we can place at the end of the grid such that the top is missing. We can do this 2 ways:
1. Using Full[n-2] with a tromino at the end

2. Using BottomMissing[n-1] with a horizontal domino at the bottom

So we can build a recurrence relation for TopMissing[i]:

BottomMissing[n]:
For this, we need to think about what pieces we can place at the end of the grid such that the bottom is missing. We can do this 2 ways:
1. Using Full[n-2] with a tromino at the end

2. Using TopMissing[n-1] with a horizontal domino at the top

So we can build a recurrence relation for BottomMissing[i]:

**Base Case**

Finally, we need to consider base cases for Full, TopMissing, and BottomMissing.
Since our recurrence relation uses Full[n-2], this is an indication that we need base cases for n = 0 and n = 1.

**Full[0] = 1** --> With a grid size of 2x0, there is only 1 possible tiling (using none of the dominos)

**Full[1] = 1** --> With a grid size of 2x1, there is only 1 possible tiling (1 vertical domino)

We use TopMissing[n-1] in our recurrence relation, so we need a base case for when n = 1.
**TopMissing[1] = 0** --> With a grid size of 2x1, there are 0 possible tilings such that the top spot is missing

We use BottomMissing[n-1] in our recurrence relation, so we need a base case for when n = 1.
**BottomMissing[1] = 0** --> With a grid size of 2x1, there are 0 possible tilings such that the bottom spot is missing

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$: but can be turned into $$O(1)$$ by replacing the dictionaries with int variables since we only care about the last 2 Full values and the last TopMissing and BottomMissing values.

_Explanation source: [original post](https://leetcode.com/problems/domino-and-tromino-tiling/solutions/6172161/)_

```python
class Solution0790_DominoAndTrominoTiling_Approach2:
    def numTilings(self, n: int) -> int:
        # dynamic programming 
        # note: F = Full, T = TopMissing, B = BottomMissing

        F = {0: 1, 1: 1}
        T = {1: 0}
        B = {1: 0}

        for i in range(2, n + 1): 
            F[i] = F[i - 1] + F[i - 2] + T[i - 1] + B[i - 1]
            T[i] = F[i - 2] + B[i - 1]
            B[i] = F[i - 2] + T[i - 1]

        return F[n] % (10 ** 9 + 7)
```

### 🐍 Python 3: easy dp with Math manuscript vs Matrix power|beats 100% — [`Solution0790_DominoAndTrominoTiling_Approach3.py`](./Solution0790_DominoAndTrominoTiling_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Good. The last one question on dominoes  is solved. Solve it by using dp. 2nd approach uses Matrix power which has TC $O(\log n)$. The derivation is as following figure

**Approach**

<!-- Describe your approach to solving the problem. -->
Use the recursive  formula $a[n ]=2a [n-1]+a[n-3]$ for n>=3
a single loop can do the job.

it's to note $a[0]=1$ when n=0
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n )$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|0ms**

**Recursion with memo|C++ 0ms**

**To use DP, first to have the recurrence**

The programming for this question is so easy like Fibonacci sequence, but the hard part is to derive the recursive formula.
[Leetcode 70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/solutions/6687528/fibonacci-dp-recursive-iterative-o-1-space-vs-1-line-math-beats-100/) is a well worked out LC question
[Please turn on the English subtitles]
**Matrix Power Approach**

All Fibonacci sequence like problems can be solved by their matrix power represenation.

[spoken in Mandarin, on the Matrix power solution for Fibonacci sequence, turn on English subtitles if necessary]
The recurrsive relation can be rewriiten in a Matrix form as follows
$$
\begin{pmatrix}
a_{n+1}\\
a_{n}\\
a_{n-1}\\
\end{pmatrix}
=
\begin{pmatrix}
2&0 & 1\\
1 & 0 &0\\
0 &1 &0
\end{pmatrix}
\begin{pmatrix}
a_n\\
a_{n-1}\\
a_{n-2} \\
\end{pmatrix}
$$
where $n\geq 2$. For $n\geq 3,$ the matrix solution is to compute
$$
A=f(n) =
\begin{pmatrix}
2&0 & 1\\
1 & 0 &0\\
0 &1 &0
\end{pmatrix}^{n-2}
\begin{pmatrix}
2\\
1 \\
1 \\
\end{pmatrix}
$$
The solution is the `A[0][0]` item.
**TC:O(log n)|0ms**

_Explanation source: [original post](https://leetcode.com/problems/domino-and-tromino-tiling/solutions/6715384/)_

```python
class Solution0790_DominoAndTrominoTiling_Approach3:
    def numTilings(self, n: int) -> int:
        a=(1,1,2)
        @cache
        def f(n):
            if n<3: return a[n]
            return (2*f(n-1)+f(n-3))%(10**9+7)
        return f(n)
```

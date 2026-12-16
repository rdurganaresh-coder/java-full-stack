[← Back to Backtracking](../../README.md)

# 🧩 #756 — Pyramid Transition Matrix (Python)

## 📖 Problem Statement

You are stacking blocks to form a pyramid. Each block has a color, which is represented by a single letter. Each row of blocks contains **one less block** than the row beneath it and is centered on top.

To make the pyramid aesthetically pleasing, there are only specific **triangular patterns** that are allowed. A triangular pattern consists of a **single block** stacked on top of **two blocks**. The patterns are given as a list of three-letter strings `allowed`, where the first two characters of a pattern represent the left and right bottom blocks respectively, and the third character is the top block.

  * For example, `"ABC"` represents a triangular pattern with a `'C'` block stacked on top of an `'A'` (left) and `'B'` (right) block. Note that this is different from `"BAC"` where `'B'` is on the left bottom and `'A'` is on the right bottom.



You start with a bottom row of blocks `bottom`, given as a single string, that you **must** use as the base of the pyramid.

Given `bottom` and `allowed`, return `true` _if you can build the pyramid all the way to the top such that**every triangular pattern** in the pyramid is in _`allowed` _, or_`false` _otherwise_.

**Example 1:**

![](../java/images/lc_0756_pyramid_transition_matrix_img1.jpg)
    
    
    **Input:** bottom = "BCD", allowed = ["BCC","CDE","CEA","FFF"]
    **Output:** true
    **Explanation:** The allowed triangular patterns are shown on the right.
    Starting from the bottom (level 3), we can build "CE" on level 2 and then build "A" on level 1.
    There are three triangular patterns in the pyramid, which are "BCC", "CDE", and "CEA". All are allowed.
    

**Example 2:**

![](../java/images/lc_0756_pyramid_transition_matrix_img2.jpg)
    
    
    **Input:** bottom = "AAAA", allowed = ["AAB","AAC","BCD","BBE","DEF"]
    **Output:** false
    **Explanation:** The allowed triangular patterns are shown on the right.
    Starting from the bottom (level 4), there are multiple ways to build level 3, but trying all the possibilites, you will get always stuck before building level 1.
    

**Constraints:**

  * `2 <= bottom.length <= 6`
  * `0 <= allowed.length <= 216`
  * `allowed[i].length == 3`
  * The letters in all input strings are from the set `{'A', 'B', 'C', 'D', 'E', 'F'}`.
  * All the values of `allowed` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0756_PyramidTransitionMatrix_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0756_pyramid_transition_matrix/Solution0756_PyramidTransitionMatrix_Approach1_test.py) · [`Solution0756_PyramidTransitionMatrix_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0756_pyramid_transition_matrix/Solution0756_PyramidTransitionMatrix_Approach2_test.py) · [`Solution0756_PyramidTransitionMatrix_Approach3_test.py`](../../../../../../test/python/backtracking/lc_0756_pyramid_transition_matrix/Solution0756_PyramidTransitionMatrix_Approach3_test.py)

### 🐍 Python 1: ✅Easy to understand🔥||✅Efficient solution 🔥|| ✅Python & C++🔥 || — [`Solution0756_PyramidTransitionMatrix_Approach1.py`](./Solution0756_PyramidTransitionMatrix_Approach1.py)

#### 📝 Explanation

**Intuition & Approach**

<!-- Describe your approach to solving the problem. -->
Think about this question as a graph problem. Each node represents a row in the possible pyramid. We tried to run graph traversal to find a path to the terminal node which represents string with length 1.

Because there are multiple overlapping nodes in the graph. We can memoize the node that will fail to reach a terminal node.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(A^n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(A^n)$

_Explanation source: [original post](https://leetcode.com/problems/pyramid-transition-matrix/solutions/7447066/)_

```python
class Solution0756_PyramidTransitionMatrix_Approach1:
    def pyramidTransition(self, bottom: str, allowed: List[str]) -> bool:
        tab = defaultdict(set)
        for u, v, w in allowed:
            tab[u, v].add(w)

        def add_neighbor(node):
            res = ['']
            for i in range(1, len(node)):
                eles = tab[(node[i - 1], node[i])]
                if eles:
                    res = [a + e for e in eles for a in res]
                else:
                    return []
            return res


        visited = set()

        def dfs(node):
            if len(node) == 1:
                return True
            if node in visited:
                return False

            for nxt in add_neighbor(node):
                if dfs(nxt):
                    return True

            visited.add(node)
            return False

        return dfs(bottom)
```

### 🐍 Python 2: 📝 Re-worded for Clarity || DFS + Memoization || Heavy, but constraint-accepted — [`Solution0756_PyramidTransitionMatrix_Approach2.py`](./Solution0756_PyramidTransitionMatrix_Approach2.py)

#### 📝 Explanation

>## REWORDED FOR CLARITY

> **=== GOAL ===**
You are given the bottom row of a pyramid. Your task is to determine if it is possible to build the pyramid all the way to the top (where only 1 block remains).

> **=== INPUTS===**
> 1. bottom: A string representing the sequence of blocks in the base row.
> 2. allowed: A list of strings representing the rules for stacking blocks.

>**=== BUILDING RULES ===**
A pyramid is built layer by layer. If a row has N blocks, the row directly above it must have N-1 blocks.
>To determine which block can go on top, you look at the two blocks directly beneath it:
>- Let's call the left block beneath 'L'.
>- Let's call the right block beneath 'R'.
>- Let's call the new block on top 'T'.
> You can only place block 'T' on top of 'L' and 'R' if the string "LRT" exists in the 'allowed' list.

>**=== EXAMPLE LOGIC ===**
If 'allowed' contains "ABC":
>- You see an 'A' block next to a 'B' block in your current row.
>- You are allowed to place a 'C' block on top of them in the next row.

>**=== NOTE ===**
Sometimes, multiple blocks might be allowed on top of the same pair (e.g., allowed contains "ABC" and "ABD"). In this case, you can choose either 'C' or 'D'. You need to find if there is AT LEAST ONE VALID PATH of choices that allows you to complete the entire pyramid.

>=== RETURN ===
>- Return 'true' if you can successfully build valid rows all the way up to the single top block.
>- Return 'false' if you get stuck at any level (i.e., there is a pair of blocks with no valid block to put on top, or no combination leads to a full pyramid).

**Intuition**

The problem asks if *any* valid pyramid exists, not to count how many variations are possible. This structure suggests a Depth-First Search (DFS). We try to build the pyramid row by row. If we reach a point where the current row cannot support any valid next row, we backtrack.

**Approach**

1.  **State Representation**: A state is defined by the current string `bottom`.
2.  **Transitions**: For a current row `bottom`, we generate all possible `next_row` strings. A `next_row` is valid if every adjacent pair in `bottom` produces the corresponding character in `next_row` based on the `allowed` patterns.
3.  **Memoization**: We store the results of `solve(bottom)` in a map `memo[bottom] -> boolean`. If we encounter the same row configuration again, we return the stored result to avoid redundant computations.
4.  **Base Case**: If `len(bottom) == 1`, we have reached the top; return `true`.

**Complexity**

-   **Time**: $O(A^{N})$, where $N$ is the length of the bottom string and $A$ is the size of the alphabet. In the worst case, we explore a massive state space, but memoization and the "return early" nature of DFS prune the tree significantly.
-   **Space**: $O(N^2)$ for recursion depth and storing intermediate strings.

---

>### Why Bottom-Up (BFS) is Not Optimal here

>A BFS approach (Level Order Traversal) will be where you generate all possible valid rows of length N-1, then N-2, etc. However, BFS is exhaustive.

>State Explosion: BFS forces you to generate and store every possible valid row for the current level before moving to the next. If the input allows many combinations, the number of valid rows can grow exponentially, leading to Memory Limit Exceeded (MLE).

>Opportunistic vs. Exhaustive: The problem asks for a boolean result (does one path exist?). Top-Down DFS is opportunistic; it dives deep into one promising branch. If it finds a solution, it returns True immediately, skipping the computation of thousands of other potential branches that BFS would have processed unnecessarily.

_Explanation source: [original post](https://leetcode.com/problems/pyramid-transition-matrix/solutions/7447085/)_

```python
class Solution0756_PyramidTransitionMatrix_Approach2:
    def pyramidTransition(self, bottom: str, allowed: List[str]) -> bool:
        allowed_map = defaultdict(list)
        for a in allowed:
            allowed_map[a[:2]].append(a[2])
        memo = {}

        def rec(bottom):
            if len(bottom) == 1:
                return True
            if bottom in memo:
                return memo[bottom]

            possible_tops = []
            for i in range(1, len(bottom)):
                pair = bottom[i-1] + bottom[i]
                if pair in allowed_map:
                    possible_tops.append(allowed_map[pair])
                else:
                    # If any pair has no valid top, this row is a dead end
                    memo[bottom] = False
                    return False

            # Cartesian product to generate all possible next rows
            # This is the "transition" step where we branch out
            for next_top_tuple in product(*possible_tops):
                next_top = "".join(next_top_tuple)
                if rec(next_top):
                    memo[bottom] = True
                    return True

            # If no combination works
            memo[bottom] = False
            return False

        return rec(bottom)
```

### 🐍 Python 3: 🌟119ms | Beats 86.49% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0756_PyramidTransitionMatrix_Approach3.py`](./Solution0756_PyramidTransitionMatrix_Approach3.py)

#### 📝 Explanation

**🌟 Daily Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

1. I convert `allowed` into a fast lookup table
   `(left + right) → possible top characters`

2. I use DFS to simulate pyramid building.

3. At each step:

   * I build the **next row character by character**
   * This avoids storing huge intermediate lists

4. If I ever reach a row of length `1`, I return `true`.

5. If a row fails completely:

   * I store it in a **memo / invalid set**
   * Next time, I skip it immediately

---

_Explanation source: [original post](https://leetcode.com/problems/pyramid-transition-matrix/solutions/7447195/)_

```python
class Solution0756_PyramidTransitionMatrix_Approach3:
    def pyramidTransition(self, bottom: str, allowed: List[str]) -> bool:
        from collections import defaultdict

        rules = defaultdict(set)
        for a, b, c in allowed:
            rules[a + b].add(c)

        bad = set()

        def dfs(row, idx, nxt):
            if len(row) == 1:
                return True

            if idx == len(row) - 1:
                if nxt in bad:
                    return False
                ok = dfs(nxt, 0, "")
                if not ok:
                    bad.add(nxt)
                return ok

            key = row[idx:idx + 2]
            for c in rules[key]:
                if dfs(row, idx + 1, nxt + c):
                    return True
            return False

        return dfs(bottom, 0, "")
```

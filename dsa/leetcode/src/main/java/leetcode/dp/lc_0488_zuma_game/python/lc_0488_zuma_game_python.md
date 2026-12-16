[← Back to Dynamic Programming](../../README.md)

# 🧩 #488 — Zuma Game (Python)

## 📖 Problem Statement

You are playing a variation of the game Zuma.

In this variation of Zuma, there is a **single row** of colored balls on a board, where each ball can be colored red `'R'`, yellow `'Y'`, blue `'B'`, green `'G'`, or white `'W'`. You also have several colored balls in your hand.

Your goal is to **clear all** of the balls from the board. On each turn:

  * Pick **any** ball from your hand and insert it in between two balls in the row or on either end of the row.
  * If there is a group of **three or more consecutive balls** of the **same color** , remove the group of balls from the board. 
    * If this removal causes more groups of three or more of the same color to form, then continue removing each group until there are none left.
  * If there are no more balls on the board, then you win the game.
  * Repeat this process until you either win or do not have any more balls in your hand.



Given a string `board`, representing the row of balls on the board, and a string `hand`, representing the balls in your hand, return _the**minimum** number of balls you have to insert to clear all the balls from the board. If you cannot clear all the balls from the board using the balls in your hand, return _`-1`.

**Example 1:**
    
    
    **Input:** board = "WRRBBW", hand = "RB"
    **Output:** -1
    **Explanation:** It is impossible to clear all the balls. The best you can do is:
    - Insert 'R' so the board becomes WRR _R_ BBW. W _RRR_ BBW -> WBBW.
    - Insert 'B' so the board becomes WBB _B_ W. W _BBB_ W -> WW.
    There are still balls remaining on the board, and you are out of balls to insert.

**Example 2:**
    
    
    **Input:** board = "WWRRBBWW", hand = "WRBRW"
    **Output:** 2
    **Explanation:** To make the board empty:
    - Insert 'R' so the board becomes WWRR _R_ BBWW. WW _RRR_ BBWW -> WWBBWW.
    - Insert 'B' so the board becomes WWBB _B_ WW. WW _BBB_ WW -> _WWWW_ -> empty.
    2 balls from your hand were needed to clear the board.
    

**Example 3:**
    
    
    **Input:** board = "G", hand = "GGGGG"
    **Output:** 2
    **Explanation:** To make the board empty:
    - Insert 'G' so the board becomes G _G_.
    - Insert 'G' so the board becomes GG _G_. _GGG_ -> empty.
    2 balls from your hand were needed to clear the board.
    

**Constraints:**

  * `1 <= board.length <= 16`
  * `1 <= hand.length <= 5`
  * `board` and `hand` consist of the characters `'R'`, `'Y'`, `'B'`, `'G'`, and `'W'`.
  * The initial row of balls on the board will **not** have any groups of three or more consecutive balls of the same color.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0488_ZumaGame_Approach1_test.py`](../../../../../../test/python/dp/lc_0488_zuma_game/Solution0488_ZumaGame_Approach1_test.py) · [`Solution0488_ZumaGame_Approach2_test.py`](../../../../../../test/python/dp/lc_0488_zuma_game/Solution0488_ZumaGame_Approach2_test.py)

### 🐍 Python 1: Beats 100% 🚀 | Solved Without Pointer/Recursion Hell | The "Sandwich Split" Heuristic Explained — [`Solution0488_ZumaGame_Approach1.py`](./Solution0488_ZumaGame_Approach1.py)

#### 📝 Explanation

**Intuition**

Zuma Game is fundamentally a **shortest-path state-space search on a dynamic graph**: given an initial state `(board, hand)`, we want to find the minimum number of insertions required to reduce `board` to an empty string `""`.

Because each move consumes exactly one ball, all edges have a uniform weight of $1$. However, a standard Breadth-First Search (BFS) or Depth-First Search (DFS) runs into a severe **combinatorial explosion**:

* At each step, we can pick any remaining ball from `hand` (up to $5$) and insert it into any index of `board` (up to $21$).
* Without pruning, the worst-case branching factor yields $5! \times \prod_{i=0}^{4} (20 + i) \approx 3.7 \times 10^8$ raw paths to explore.

To solve this within the time limit, the search requires targeted branch pruning built on four physical invariants:

1. **Permutation Invariance (Hand Symmetry):** Having hand `["R", "W", "R"]` produces identical outcomes whether we pick the first `"R"` or the second `"R"`. Sorting the hand allows us to skip duplicate branches at the current recursion depth.
2. **Cluster-Targeted Insertion:** Placing a ball randomly in an unrelated part of the board is almost always suboptimal. We only ever need to place a ball where it can either **extend an existing cluster** or **set up a sandwich cascade**.
3. **Cascading Collapse Mechanics:** Inserting a ball may trigger a chain reaction where adjacent matching segments recursively explode until the board reaches a steady state.
4. **Subproblem Overlap:** Different insertion permutations often reach identical remaining `(board, hand)` states. Caching previously computed states in a Hash Map avoids redundant sub-tree traversals.

---

**Approach**

**1. The Cascading Elimination Engine (`collapse`)**

When a ball is inserted, it can trigger recursive chain reactions.

The `collapse` function sweeps the string from left to right:

* Identifies the length of identical consecutive characters $[i, j)$.
* If $j - i \ge 3$, it deletes that segment and restarts the collapse process on the resulting string.
* Continues until no consecutive run of length $\ge 3$ remains.

Because an elimination at position $i$ brings previously disconnected segments into contact, we must recursively re-evaluate the collapsed string until no runs of length $\ge 3$ exist.

---

**2. Surgical Placement Heuristics (`isGoodPlace`)**

A naive search checks all $0 \le pos \le \vert{}board\vert{}$. We restrict placements to two strategic scenarios:

**Why only check `board[pos - 1] == ball` and not `board[pos] == ball`?**

If we have a run of identical balls like `"RR"`, inserting an `'R'` before the first `'R'`, between the two `'R'`s, or after the second `'R'` all produce the identical string: `"RRR"`.

Checking only `board[pos - 1] == ball` breaks symmetry by forcing the insertion to happen **immediately after** the first occurrence, eliminating redundant duplicate permutations.

---

**3. Sandwich Cascades: Why Splitting Pairs is Necessary**

Greedy algorithms often fail Zuma Game because they assume you should never split a matching pair. Consider this classic counterexample:

$$\text{board} = \text{"RRWWRR"}, \quad \text{hand} = \text{"W"}$$

1. Inserting `'W'` between `'W'` and `'W'` gives:

$$\text{"RRWWWRR"} \longrightarrow \text{"RRRR"} \longrightarrow \text{"" (Cleared in 1 step)}$$

Now consider a case where a pair **must be split**:

$$\text{board} = \text{"RR"}, \quad \text{hand} = \text{"YYYR"}$$

* No `'Y'` exists on the board. A greedy strategy would fail immediately.
* By allowing condition 2 (`board[pos - 1] == board[pos]`), we split `"RR"` by inserting `'Y'` in the middle $\rightarrow$ `"RYR"`.
* Subsequent insertions of `'Y'` expand the core to `"RYYYR"`.
* The `"YYY"` explodes, reuniting the outer `"RR"`. Finally, inserting `'R'` clears the board.

---

**4. Branch-and-Bound DFS with Memoization**

* **State Serialization:** Form state keys as `board + '#' + sorted_hand`. Since `hand` is sorted initially and maintained in relative order, identical subsets of hand balls generate identical cache keys.
* **Base Cases:**
    * `board.isEmpty()`: Cleared successfully, returns $0$.
    * `hand.isEmpty()`: Run out of balls without clearing, returns $-1$.

* **Recursive Step:**
    1. Iterate through distinct balls in `hand` (skip identical adjacent characters).
    2. For each ball, test valid positions using `isGoodPlace`.
    3. Generate `newBoard`, stabilize it using `collapse()`, and recurse with the remaining hand.
    4. Keep track of the minimum insertions required across all valid transitions.

---

**Step-by-Step Execution Trace**

**Input:** `board = "WWRRBBWW"`, `hand = "WRB"`

---

**Complexity**

* **Time Complexity:** $\mathcal{O}(H \cdot \vert{}V\vert{} \cdot B)$
    * Let $B$ be the initial board length ($B \le 20$) and $H$ be the initial hand size ($H \le 5$).
    * Max recursion depth is bounded by $H$.
    * Without pruning, branching is $\mathcal{O}(H! \cdot \prod_{i=0}^{H-1} (B + i))$.
    * Hand deduplication and `isGoodPlace` reduce the explored state graph $\vert{}V\vert{}$ from millions of paths to a few thousand reachable states.
    * At each node, string slicing and the `collapse` fixpoint take $\mathcal{O}(B)$ time.

* **Space Complexity:** $\mathcal{O}(\vert{}V\vert{} \cdot (B + H))$
    * The recursion call stack uses at most $\mathcal{O}(H)$ frames.
    * The memoization table retains at most $\vert{}V\vert{}$ state keys, each bounded by string length $\mathcal{O}(B + H)$.

---

_Explanation source: [original post](https://leetcode.com/problems/zuma-game/solutions/8550761/)_

```python
class Solution0488_ZumaGame_Approach1:
    def findMinStep(self, board: str, hand: str) -> int:
        memo = {}

        def collapse(s: str) -> str:
            i = 0
            while i < len(s):
                j = i
                while j < len(s) and s[i] == s[j]:
                    j += 1
                if j - i >= 3:
                    return collapse(s[:i] + s[j:])
                i = j
            return s

        def is_good_place(s: str, pos: int, ball: str) -> bool:
            # Scenario 1: Extend an existing same-color run
            if pos > 0 and s[pos - 1] == ball:
                return True
            # Scenario 2: Split an identical pair to enable nested cascades
            if 0 < pos < len(s) and s[pos - 1] == s[pos]:
                return True
            return False

        def dfs(b: str, h: str) -> int:
            if not b:
                return 0
            if not h:
                return -1

            key = b + '#' + h
            if key in memo:
                return memo[key]

            min_steps = float('inf')

            for i in range(len(h)):
                # Prune duplicate balls in hand at the same recursion depth
                if i > 0 and h[i] == h[i - 1]:
                    continue

                ball = h[i]
                next_hand = h[:i] + h[i + 1:]

                for j in range(len(b) + 1):
                    if not is_good_place(b, j, ball):
                        continue

                    inserted = b[:j] + ball + b[j:]
                    collapsed = collapse(inserted)

                    sub_steps = dfs(collapsed, next_hand)
                    if sub_steps != -1:
                        min_steps = min(min_steps, sub_steps + 1)

            res = -1 if min_steps == float('inf') else min_steps
            memo[key] = res
            return res

        sorted_hand = "".join(sorted(hand))
        return dfs(board, sorted_hand)
```

### 🐍 Python 2: Zuma Game — Backtracking & State Space Optimization for Minimum Step Game Resolution. — [`Solution0488_ZumaGame_Approach2.py`](./Solution0488_ZumaGame_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/zuma-game/solutions/7682479/)_

```python
class Solution0488_ZumaGame_Approach2:
    def findMinStep(self, board: str, hand: str) -> int:

        # start from i and remove continues ball
        def remove_same(s, i):
            if i < 0:
                return s

            left = right = i
            while left > 0 and s[left-1] == s[i]:
                left -= 1
            while right+1 < len(s) and s[right+1] == s[i]:
                right += 1

            length = right - left + 1
            if length >= 3:
                new_s = s[:left] + s[right+1:]
                return remove_same(new_s, left-1)
            else:
                return s



        hand = "".join(sorted(hand))

        # board, hand and step
        q = collections.deque([(board, hand, 0)])
        visited = set([(board, hand)])

        while q:
            curr_board, curr_hand, step = q.popleft()
            for i in range(len(curr_board)+1):
                for j in range(len(curr_hand)):
                    # skip the continue balls in hand
                    if j > 0 and curr_hand[j] == curr_hand[j-1]:
                        continue

                    # only insert at the begin of continue balls in board
                    if i > 0 and curr_board[i-1] == curr_hand[j]: # left side same color
                        continue

                    pick = False
                    # 1. same color with right
                    # 2. left and right are same but pick is different
                    if i < len(curr_board) and curr_board[i] == curr_hand[j]:
                        pick = True
                    if 0<i<len(curr_board) and curr_board[i-1] == curr_board[i] and curr_board[i] != curr_hand[j]:
                        pick = True

                    if pick:
                        new_board = remove_same(curr_board[:i] + curr_hand[j] + curr_board[i:], i)
                        new_hand = curr_hand[:j] + curr_hand[j+1:]
                        if not new_board:
                            return step + 1
                        if (new_board, new_hand) not in visited:
                            q.append((new_board, new_hand, step+1))
                            visited.add((new_board, new_hand))

        return -1
```

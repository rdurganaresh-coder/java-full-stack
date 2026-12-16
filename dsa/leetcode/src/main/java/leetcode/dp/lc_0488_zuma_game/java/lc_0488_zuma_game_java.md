<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #488 — Zuma Game

### *Dynamic Programming · String, Dynamic Programming, Stack, Breadth-First Search, Memoization*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#488** | 🔴 Hard | String, Dynamic Programming, Stack, Breadth-First Search, Memoization | [`Solution0488_ZumaGame_Approach1.java`](./Solution0488_ZumaGame_Approach1.java) · [`Solution0488_ZumaGame_Approach2.java`](./Solution0488_ZumaGame_Approach2.java) | [Open Problem](https://leetcode.com/problems/zuma-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: DFS + Memoization (Easy Solution) — [`Solution0488_ZumaGame_Approach1.java`](./Solution0488_ZumaGame_Approach1.java)

#### 📝 Explanation

**Intuition**

At each step, we need to choose a ball from the hand and insert it into the board. A straightforward DFS would try every ball at every possible position, which creates many unnecessary branches.

There are two observations that reduce the search:
- Balls with the same color are interchangeable, so we sort the hand and skip duplicate balls.
- Most insertion positions are useless. A ball only needs to be inserted next to a ball of the same color, or between two balls of the same color. These are the only positions that can immediately create a group of three and cause a collapse.

We use DFS to try all valid choices and memoization to avoid solving the same (board, remainingHand) state multiple times.

**Approach**

- Sort the hand so identical balls are adjacent. This allows us to skip duplicate choices.
- Use DFS with the state: board + remainingHand
- The DFS returns the minimum number of balls needed to clear the board from that state.
- For every distinct ball in the hand, try every insertion position.
Before inserting, use isGoodPlace() to skip positions that cannot help form a group:
    - The ball is inserted next to the same color.
    - The ball is inserted between two balls of the same color.
- After inserting a ball, call collapse() to remove every group of three or more identical balls. If removing a group causes two new groups to connect and form another group of three, collapse() recursively removes those as well.
- Recursively solve the resulting state and keep the minimum number of balls used.
- Store each state in memo so that if the same board and remaining hand are encountered again, we can return the previously calculated answer immediately.

**Complexity**

Let H be the number of balls in the hand and B be the maximum board length.
There are at most O(6^H) different hand configurations when considering the five possible colors, and up to O(B) relevant board configurations for each hand configuration. Each state can try up to O(H × B) transitions, with collapse() taking up to O(B) time.

- Time complexity: approximately $$O(H⋅B 2⋅6H)$$ in the memoized search, with the actual runtime substantially reduced by skipping duplicate balls and invalid insertion positions.
- Space complexity: $$O(B ⋅ 6^H)$$ for the memoization table, plus $$O(B + H)$$ recursion and temporary string space.

Because Zuma Game has only 5 balls in the hand, the exponential dependence on H is manageable in practice.

_Explanation source: [original post](https://leetcode.com/problems/zuma-game/solutions/8486668/)_

```java
import java.util.*;

public class Solution0488_ZumaGame_Approach1 {

    public int findMinStep(String board, String hand) {
        char[] handArr = hand.toCharArray();
        Arrays.sort(handArr);

        return dfs(board, new String(handArr), new HashMap<>());
    }

    private int dfs(String board, String remainingHand, HashMap<String, Integer> memo) {
        if (board.isEmpty()) return 0;
        if (remainingHand.isEmpty()) return -1;

        String key = board + '#' + remainingHand;
        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        int best = Integer.MAX_VALUE;

        for (int i = 0; i < remainingHand.length(); i++) {
            if (i > 0 && remainingHand.charAt(i) == remainingHand.charAt(i-1)) {
                continue;
            }

            char ball = remainingHand.charAt(i);
            String newHand = remainingHand.substring(0, i) + remainingHand.substring(i + 1);

            for (int pos = 0; pos <= board.length(); pos++) {
                if (!isGoodPlace(board, pos, ball)) {
                    continue;
                }

                String newBoard = board.substring(0, pos) + ball + board.substring(pos);
                String collapsedBoard = collapse(newBoard);
                
                int sub = dfs(collapsedBoard, newHand, memo);
                if (sub != -1) {
                    best = Math.min(best, sub + 1);
                }
            }
        }

        int result = (best == Integer.MAX_VALUE)? -1: best;
        memo.put(key, result);
        return result;
    }

    private boolean isGoodPlace(String board, int pos, char ball) {
        if (pos > 0 && board.charAt(pos - 1) == ball) {
            return true;
        }

        if (pos > 0 && pos < board.length()
                    && board.charAt(pos - 1) == board.charAt(pos)) {
            return true;
        }

        return false;
    }

    private String collapse(String board) {
        int i = 0;
        while (i < board.length()) {
            int j = i;
            while (j < board.length() && board.charAt(j) == board.charAt(i)) {
                j++;
            }

            if (j - i >= 3) {
                String newBoard = board.substring(0, i) + board.substring(j);
                return collapse(newBoard);
            } else {
                i = j;
            }
        }

        return board;
    }
}
```

### 💡 Approach 2: Beats 100% 🚀 | Solved Without Pointer/Recursion Hell | The "Sandwich Split" Heuristic Explained — [`Solution0488_ZumaGame_Approach2.java`](./Solution0488_ZumaGame_Approach2.java)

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

```java
import java.util.*;

public class Solution0488_ZumaGame_Approach2 {
    public int findMinStep(String board, String hand) {
        char[] handArr = hand.toCharArray();
        Arrays.sort(handArr);
        return dfs(board, new String(handArr), new HashMap<>());
    }

    private int dfs(String board, String hand, Map<String, Integer> memo) {
        if (board.isEmpty()) {
            return 0;
        }
        if (hand.isEmpty()) {
            return -1;
        }

        String key = board + '#' + hand;
        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        int minSteps = Integer.MAX_VALUE;

        for (int i = 0; i < hand.length(); i++) {
            // Prune duplicate balls in hand at the same recursion depth
            if (i > 0 && hand.charAt(i) == hand.charAt(i - 1)) {
                continue;
            }

            char ball = hand.charAt(i);
            String nextHand = hand.substring(0, i) + hand.substring(i + 1);

            for (int j = 0; j <= board.length(); j++) {
                // Prune unpromising insertion slots
                if (!isGoodPlace(board, j, ball)) {
                    continue;
                }

                String insertedBoard = board.substring(0, j) + ball + board.substring(j);
                String collapsedBoard = collapse(insertedBoard);

                int subSteps = dfs(collapsedBoard, nextHand, memo);
                if (subSteps != -1) {
                    minSteps = Math.min(minSteps, subSteps + 1);
                }
            }
        }

        int result = (minSteps == Integer.MAX_VALUE) ? -1 : minSteps;
        memo.put(key, result);
        return result;
    }

    private boolean isGoodPlace(String board, int pos, char ball) {
        // Scenario 1: Extend an existing same-color run
        if (pos > 0 && board.charAt(pos - 1) == ball) {
            return true;
        }
        // Scenario 2: Split an identical pair to enable nested cascades
        if (pos > 0 && pos < board.length() && board.charAt(pos - 1) == board.charAt(pos)) {
            return true;
        }
        return false;
    }

    private String collapse(String board) {
        int i = 0;
        while (i < board.length()) {
            int j = i;
            while (j < board.length() && board.charAt(i) == board.charAt(j)) {
                j++;
            }
            if (j - i >= 3) {
                return collapse(board.substring(0, i) + board.substring(j));
            } else {
                i = j;
            }
        }
        return board;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0488_ZumaGame_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0488_zuma_game/java/Solution0488_ZumaGame_Approach1Test.java)
- [`Solution0488_ZumaGame_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0488_zuma_game/java/Solution0488_ZumaGame_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>

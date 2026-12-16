[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2029 — Stone Game IX (Python)

## 📖 Problem Statement

Alice and Bob continue their games with stones. There is a row of n stones, and each stone has an associated value. You are given an integer array `stones`, where `stones[i]` is the **value** of the `i^th` stone.

Alice and Bob take turns, with **Alice** starting first. On each turn, the player may remove any stone from `stones`. The player who removes a stone **loses** if the **sum** of the values of **all removed stones** is divisible by `3`. Bob will win automatically if there are no remaining stones (even if it is Alice's turn).

Assuming both players play **optimally** , return `true` _if Alice wins and_ `false` _if Bob wins_.

**Example 1:**
    
    
    **Input:** stones = [2,1]
    **Output:** true
    **Explanation:** The game will be played as follows:
    - Turn 1: Alice can remove either stone.
    - Turn 2: Bob removes the remaining stone. 
    The sum of the removed stones is 1 + 2 = 3 and is divisible by 3. Therefore, Bob loses and Alice wins the game.
    

**Example 2:**
    
    
    **Input:** stones = [2]
    **Output:** false
    **Explanation:** Alice will remove the only stone, and the sum of the values on the removed stones is 2. 
    Since all the stones are removed and the sum of values is not divisible by 3, Bob wins the game.
    

**Example 3:**
    
    
    **Input:** stones = [5,1,2,4,3]
    **Output:** false
    **Explanation:** Bob will always win. One possible way for Bob to win is shown below:
    - Turn 1: Alice can remove the second stone with value 1. Sum of removed stones = 1.
    - Turn 2: Bob removes the fifth stone with value 3. Sum of removed stones = 1 + 3 = 4.
    - Turn 3: Alices removes the fourth stone with value 4. Sum of removed stones = 1 + 3 + 4 = 8.
    - Turn 4: Bob removes the third stone with value 2. Sum of removed stones = 1 + 3 + 4 + 2 = 10.
    - Turn 5: Alice removes the first stone with value 5. Sum of removed stones = 1 + 3 + 4 + 2 + 5 = 15.
    Alice loses the game because the sum of the removed stones (15) is divisible by 3. Bob wins the game.
    

**Constraints:**

  * `1 <= stones.length <= 10^5`
  * `1 <= stones[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2029_StoneGameIx_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2029_stone_game_ix/Solution2029_StoneGameIx_Approach1_test.py) · [`Solution2029_StoneGameIx_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2029_stone_game_ix/Solution2029_StoneGameIx_Approach2_test.py) · [`Solution2029_StoneGameIx_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2029_stone_game_ix/Solution2029_StoneGameIx_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2029_StoneGameIx_Approach1.py`](./Solution2029_StoneGameIx_Approach1.py)

```python
class Solution2029_StoneGameIx_Approach1:
    def stoneGameIX(self, stones: List[int]) -> bool:
        cnt0 = cnt1 = cnt2 = 0
        for val in stones:
            if (typ := val % 3) == 0:
                cnt0 += 1
            elif typ == 1:
                cnt1 += 1
            else:
                cnt2 += 1
        if cnt0 % 2 == 0:
            return cnt1 >= 1 and cnt2 >= 1
        return cnt1 - cnt2 > 2 or cnt2 - cnt1 > 2
```

### 🐍 Python 2: Greedy | Mod 3 + Remainder | Freq. Array | 2-Cases Explained | Beats 100% — [`Solution2029_StoneGameIx_Approach2.py`](./Solution2029_StoneGameIx_Approach2.py)

#### 📝 Explanation

**Intuition**

Alice and Bob lose if they take a $stone$ that makes the running sum divisible by $3$.

So we only care about the $remainder$ of the $running~sum$ after each move.

<div align=center>

</div>

---
For any stones, there are only $three$ possibilities:
- Either it belongs to $0$, $1$, or $2$-group:

{:align=center}

Since we only need to count how many stones belong to each remainder, the actual values of the stones does not matter.

> A stone with remainder of $0$, or (simply $0$-$stone$) does not change the running sum.

---

**Optimal Pattern**

Alice starts the game, and takes a $1$-stone.
- The $running~sum$ becomes $1$, so Bob cannot take a $2$, since that would make the sum divisible by $3$. Bob must take another $1$.

- The running sum is now $2$, so Alice cannot take another $1$. Alice must take a $2$.

After that, the same two conditions $repeat$:

$$
\begin{aligned}
1 \rightarrow 2 \rightarrow 1 \rightarrow 2 \rightarrow \cdots
\end{aligned}
$$

Therefore, once Alice starts with $1$, the $non-zero$ moves are forced into:

$$
\begin{aligned}
\boxed{1→1\longrightarrow2→1→2→1→2→\dots}
\end{aligned}
$$

By $symmetry$, starting with $2$ forces:

$$
\begin{aligned}
\boxed{2→2\longrightarrow1→2→1→2→1→\dots}
\end{aligned}
$$

So there are only $two$ possible $optimal~patterns$, determined entirely by Alice's first non-zero move.

---

The effect of the $0$-stones depends only on their $parity$, giving us two cases:

**Case 1**

An $odd~number$ of $0$-stones virtually gives $Bob$ a free $skip~turn$:

Consider the optimal pattern starting with $1$:

$$
\begin{aligned}
1\rightarrow1\rightarrow2\rightarrow1\rightarrow2\rightarrow1\rightarrow2\rightarrow\cdots
\end{aligned}
$$

- The first two $1$-stones form the $starting~pair$:

$$
\begin{aligned}
\boxed{1\rightarrow1}
\end{aligned}
$$

- After that, the pattern consists of repeating pairs:

$$
\begin{aligned}
\boxed{2\rightarrow1},\quad
\boxed{2\rightarrow1},\quad
\boxed{2\rightarrow1},\quad\cdots

\end{aligned}
$$

- Since there is an odd number of $0$-stones, Bob can use one to skip his turn.

Therefore, the pattern can be arranged as:

$$
\begin{aligned}
\underbrace{1\rightarrow1}_{Alice\rightarrow Alice}
\rightarrow
\underbrace{2\rightarrow1\rightarrow2\rightarrow1\rightarrow\cdots}_{\text{repeating pairs}}
\rightarrow
\underbrace{1}_{Bob}
\end{aligned}
$$

>The repeating pairs can be ignored because each pair uses one $1$-stone and one $2$-stone.

---
What matters is the three remaining $1$-stones:

$$
\begin{aligned}
\underbrace{1\rightarrow1}_{Alice\rightarrow Alice}
\rightarrow
\underbrace{1}_{Bob}
\end{aligned}
$$

After these three $1$-stones, the running sum is divisible by $3$, so Bob loses on the third $1$-stone.

- Therefore, Alice needs $\underline{at~least~3}$ or more $1$-stones than $2$-stones.

Note that the pattern starting with $2\rightarrow2\dots$ is symmetric, thus,

$$
\begin{aligned}
\boxed{\boxed{freq[1]-freq[2]\ge3 freq[2]-freq[1]\ge3}}
\end{aligned}
$$

---

**Case 2**

The effect of an $even~number$ of $0$-stones is $idempotent$:

- Alice and Bob each get the same number of extra turns, leaving the game state unchanged.

---
In order to win, Alice only needs $one$ of the $two~optimal~patterns$ to be available:
> Note that if the game ran out of stones, Bob wins by $default$.

**For example**

$1$-stone $>$ $2$-stone:
$$
\begin{aligned}
\color{red}\text{BOB WINS} &=\underbrace{1}_{Alice} → \underbrace{1}_{Bob} → \underbrace{2}_{Alice} →\underbrace{​​\varnothing}_{Bob} → \color{red}\text{default} \\\\

\color{lightgreen}\text{ALICE WINS} &=\underbrace{2}_{Alice} → \underbrace{1}_{Bob} → \color{red}\text{div~by~3}
\end{aligned}
$$

---
$2$-stone $>$ $1$-stone:
$$
\begin{aligned}

\color{lightgreen}\text{ALICE WINS} &=\underbrace{1}_{Alice} → \underbrace{2}_{Bob} → \color{red}\text{div~by~3}\\\
\color{red}\text{BOB WINS} &=\underbrace{2}_{Alice} → \underbrace{2}_{Bob} → \underbrace{1}_{Alice} →\underbrace{​​\varnothing}_{Bob} → \color{red}\text{default} \\
\end{aligned}
$$
---

$$
\begin{aligned}

\color{lightgreen}\text{ALICE WINS} &=\underbrace{1}_{Alice} → \underbrace{1}_{Bob} → \underbrace{2}_{Alice} → \underbrace{2}_{Bob}→\color{red}\text{div~by~3}\\\
\color{red}\text{BOB WINS} &=\underbrace{2}_{Alice} → \underbrace{2}_{Bob} → \underbrace{1}_{Alice}  → \underbrace{2}_{Bob} → \underbrace{1}_{Alice}→\underbrace{​​\varnothing}_{Bob} → \color{red}\text{default} \\
\end{aligned}
$$

---

$1$-stone $=$ $2$-stone:

$$
\begin{aligned}

\color{lightgreen}\text{ALICE WINS} &=\underbrace{1}_{Alice} → \underbrace{1}_{Bob} → \underbrace{2}_{Alice} → \underbrace{2}_{Bob}→\color{red}\text{div~by~3}\\\
\color{lightgreen}\text{ALICE WINS} &=\underbrace{2}_{Alice} → \underbrace{2}_{Bob} → \underbrace{1}_{Alice} → \underbrace{1}_{Bob}→\color{red}\text{div~by~3}\
\end{aligned}
$$

---

Essentially, the pattern can be arranged as:

$$
\begin{aligned}
\underbrace{1\rightarrow1}_{Alice\rightarrow Bob}
\rightarrow
\underbrace{2\rightarrow1\rightarrow2\rightarrow1\rightarrow\cdots}_{\text{repeating pairs}}
\rightarrow
\underbrace{2\rightarrow2}_{Alice\rightarrow Bob}→\color{red}\text{div~by~3}\\

\end{aligned}
$$

$$
\begin{aligned}
\underbrace{1\rightarrow1}_{Alice\rightarrow Bob}
\rightarrow
\underbrace{2\rightarrow1\rightarrow2\rightarrow1\rightarrow\cdots}_{\text{repeating pairs}}
\rightarrow
\underbrace{2\rightarrow\varnothing}_{Alice\rightarrow Bob}→\color{red}\text{default}\
\end{aligned}
$$

$$
\begin{aligned}
\cdots
\end{aligned}
$$
> Similarly to $Case~1$, the pattern starting with $2\rightarrow2\dots$ is symmetric.
> Also, the $2\rightarrow1$ pattern can repeat, so it can be ignored.

Alice can only win if Bob has no choice but to pick the stone with running sum that is $div~by~3$.
Thus, as long as Alice have $access$ to $both~patterns$, she can win.

---

$\text{Note:}$ if one of the $1$ or $2$-stones are $not~present$:
- Then, Alice can $ran~out$ of required stones,
  - She will be forced to play a move that makes the sum $div~by~3$, or simply Bob wins by $default$.
- Therefore, she wins as long as there is at least $one$ $1$-stone and at least $one$ $2$-stone:

$$
\begin{aligned}
\boxed{\boxed{freq[1] \ge 1 \quad\text{and}\quad freq[2] \ge 1}}
\end{aligned}
$$

---
**Time Complexity:** $O(n)$
**Space Complexity:** $O(1)$

---

_Explanation source: [original post](https://leetcode.com/problems/stone-game-ix/solutions/8464033/)_

```python
class Solution2029_StoneGameIx_Approach2:
    def stoneGameIX(self, stones: List[int]) -> bool:
        f = [0, 0, 0]

        for s in stones:
            f[s % 3] += 1

        if f[0] & 1:
            return abs(f[1] - f[2]) >= 3

        return min(f[1], f[2]) >= 1
```

### 🐍 Python 3: God is Great 434 — [`Solution2029_StoneGameIx_Approach3.py`](./Solution2029_StoneGameIx_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/stone-game-ix/solutions/8463805/)_

```python
from collections import Counter

# credit: lee215
class Solution2029_StoneGameIx_Approach3:
    def stoneGameIX(self, stones: List[int]) -> bool:
        cnt = Counter(x % 3 for x in stones)

        # when cnt[0] is even, 
        # the game is equivalent to having no cnt[0]=0

        if cnt[0]%2 == 0:
            # Alice will win if both cnt[1] & cnt[2] > 0, she will choose the one with lower frequency
            # if cnt[1] or cnt[2] = 0 then whoever goes first loses or it's a tie (still Alice's loss)
            # i.e. only cnt[1] > 0, 1 -> 2 -> 0; only cnt[2] > 0, 2 -> 1 -> 0;
            return cnt[1] > 0 and cnt[2] > 0

        else:
            # cnt[0] gives opportunity to flip to winning side
            # choosing two 2s has same effect as choosing 1
            # choosing two 1s has same effect as choosing 2
            return abs(cnt[1]-cnt[2]) > 2
```

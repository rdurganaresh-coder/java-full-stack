[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1927 — Sum Game (Python)

## 📖 Problem Statement

Alice and Bob take turns playing a game, with **Alice****starting first**.

You are given a string `num` of **even length** consisting of digits and `'?'` characters. On each turn, a player will do the following if there is still at least one `'?'` in `num`:

  1. Choose an index `i` where `num[i] == '?'`.
  2. Replace `num[i]` with any digit between `'0'` and `'9'`.



The game ends when there are no more `'?'` characters in `num`.

For Bob to win, the sum of the digits in the first half of `num` must be **equal** to the sum of the digits in the second half. For Alice to win, the sums must **not be equal**.

  * For example, if the game ended with `num = "243801"`, then Bob wins because `2+4+3 = 8+0+1`. If the game ended with `num = "243803"`, then Alice wins because `2+4+3 != 8+0+3`.



Assuming Alice and Bob play **optimally** , return `true` _if Alice will win and_`false` _if Bob will win_.

**Example 1:**
    
    
    **Input:** num = "5023"
    **Output:** false
    **Explanation:** There are no moves to be made.
    The sum of the first half is equal to the sum of the second half: 5 + 0 = 2 + 3.
    

**Example 2:**
    
    
    **Input:** num = "25??"
    **Output:** true
    **Explanation:** Alice can replace one of the '?'s with '9' and it will be impossible for Bob to make the sums equal.
    

**Example 3:**
    
    
    **Input:** num = "?3295???"
    **Output:** false
    **Explanation:** It can be proven that Bob will always win. One possible outcome is:
    - Alice replaces the first '?' with '9'. num = "93295???".
    - Bob replaces one of the '?' in the right half with '9'. num = "932959??".
    - Alice replaces one of the '?' in the right half with '2'. num = "9329592?".
    - Bob replaces the last '?' in the right half with '7'. num = "93295927".
    Bob wins because 9 + 3 + 2 + 9 = 5 + 9 + 2 + 7.
    

**Constraints:**

  * `2 <= num.length <= 10^5`
  * `num.length` is **even**.
  * `num` consists of only digits and `'?'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1927_SumGame_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1927_sum_game/Solution1927_SumGame_Approach1_test.py) · [`Solution1927_SumGame_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1927_sum_game/Solution1927_SumGame_Approach2_test.py) · [`Solution1927_SumGame_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1927_sum_game/Solution1927_SumGame_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1927_SumGame_Approach1.py`](./Solution1927_SumGame_Approach1.py)

```python
class Solution1927_SumGame_Approach1:
    def sumGame(self, num: str) -> bool:
        n = len(num)

        def get(s: str) -> (int, int):
            nn = qq = 0
            for ch in s:
                if ch == "?":
                    qq += 1
                else:
                    nn += int(ch)
            return nn, qq

        n0, q0 = get(num[: n // 2])
        n1, q1 = get(num[n // 2 :])

        return (q0 + q1) % 2 == 1 or n0 - n1 != (q1 - q0) * 9 // 2
```

### 🐍 Python 2: Optimal Strategy | Math Induction | Game Theory Explained — [`Solution1927_SumGame_Approach2.py`](./Solution1927_SumGame_Approach2.py)

#### 📝 Explanation

**Intuition**

The goal is to determine whether Bob can force the $sum$ of the two halves to be $equal$.

- The $fixed~digits$ determine the current difference between the two halves.

- The character $\color{yellow}\textbf{?}$ determine who gets the final move and how each side can change.

- When $\color{yellow}\textbf{?}$ exist on both sides, Bob can cancel Alice's move by choosing the same digit on the other side, keeping the $diff$ unchanged.

- When extra $\color{yellow}\textbf{?}$ remain on one side, we only need to consider how much those remaining $\color{yellow}\textbf{?}$ can change that side's sum.
---

**Approach**

For example, let's take:

{:align=center}

- Here, the $sum$ of the $left$ side, $right$ side are:
  - $sumL=14$, and $sumR= 5$, respectively.

- The total number of $\color{yellow}\textbf{?}$ is $even$:

  - Which means Bob makes the $final$ move, so Bob can always $counter$ Alice's move.

- If Alice places a digit $x$ on one side, Bob can place the same digit on the other:

{:align=center}

$~~\text{or}\\\\

2diff&\stackrel{?}{=}
{9\cdot diff_Q}\\
\end{aligned}
$$

{:align=center}

---

If each side of the equation are equal:

$$
\begin{aligned}
\boxed{2\cdot diff\stackrel{\checkmark}{=}
{9\cdot diff_Q}}
\end{aligned}
$$

- Bob can $balance$ the $left$ and $right$ sum and wins.
- Otherwise, Alice wins.

</details>

---

**Explicit Code**

**Time Complexity:** $O(n)$
**Space Complexity:** $O(1)$

---

_Explanation source: [original post](https://leetcode.com/problems/sum-game/solutions/8477120/)_

```python
class Solution1927_SumGame_Approach2:
    def sumGame(self, num: str) -> bool:
        n = len(num)
        sumL = sumR = qL = qR = 0

        for i in range(n):
            if i < n // 2:
                if num[i] == '?':
                    qL += 1
                else:
                    sumL += int(num[i])
            else:
                if num[i] == '?':
                    qR += 1
                else:
                    sumR += int(num[i])

        # Case 1: string only contains digits
        if qL + qR == 0:
            return sumL != sumR

        # Case 2: odd no. of '?'
        if (qL + qR) % 2:
            return True

        # Case 3: even no. of '?'
        # 3a:
        if qL == qR:
            return sumL != sumR

        # 3b: 
        return 2 * (sumL - sumR) != 9 * (qR - qL)
```

### 🐍 Python 3: 1927. Sum Game: Alice vs Bob Optimal Strategy Explained — [`Solution1927_SumGame_Approach3.py`](./Solution1927_SumGame_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Alice wants the two half sums to be different.

Bob wants to make them equal.

So instead of simulating the game, compare the final possible balance between the two halves.

Let:

Also count question marks:

Each ? can become any digit from 0 to 9.

A question mark on the left can increase diff.

A question mark on the right can decrease diff.

**The key trick:**

Bob can force equality only when the unknown digits can perfectly compensate the current diff.

**Observation**

Each player controls exactly half of the ? positions overall only if the number of ? is even.

If the total number of ? is odd, Alice gets one extra move.

That extra move is enough to break equality.

**So:**

Now assume total ? is even.

The net effect of unmatched question marks is:

Why 9?

Because in optimal play, one side can offset the other by at most 9 per extra question mark pair.

Bob wins only if:

Otherwise Alice wins.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Split the string into two halves.
2. Compute:
  - leftSum
  - rightSum
  - leftQ
  - rightQ
3. If total question marks is odd, return true.
4. Compute:

5. If diff == target, Bob can force a tie, so return false.
6. Otherwise, Alice wins, return true.

**Visual Representation**

Example:

Split into halves:

Known sums:

Question marks:

Total ? is even, so Bob may have a chance.

Compare:

They are not equal, so Alice wins.

**Flow Diagram**

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sum-game/solutions/8477288/)_

```python
class Solution1927_SumGame_Approach3:
  def sumGame(self, num: str) -> bool:
    n = len(num)
    ans = 0.0

    def getExpectation(c: str) -> float:
      return 4.5 if c == '?' else int(c)

    for i in range(n // 2):
      ans += getExpectation(num[i])

    for i in range(n // 2, n):
      ans -= getExpectation(num[i])

    return ans != 0.0
```

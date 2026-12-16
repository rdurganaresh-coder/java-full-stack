[← Back to Dynamic Programming](../../README.md)

# 🧩 #838 — Push Dominoes (Python)

## 📖 Problem Statement

There are `n` dominoes in a line, and we place each domino vertically upright. In the beginning, we simultaneously push some of the dominoes either to the left or to the right.

After each second, each domino that is falling to the left pushes the adjacent domino on the left. Similarly, the dominoes falling to the right push their adjacent dominoes standing on the right.

When a vertical domino has dominoes falling on it from both sides, it stays still due to the balance of the forces.

For the purposes of this question, we will consider that a falling domino expends no additional force to a falling or already fallen domino.

You are given a string `dominoes` representing the initial state where:

  * `dominoes[i] = 'L'`, if the `i^th` domino has been pushed to the left,
  * `dominoes[i] = 'R'`, if the `i^th` domino has been pushed to the right, and
  * `dominoes[i] = '.'`, if the `i^th` domino has not been pushed.



Return _a string representing the final state_.

**Example 1:**
    
    
    **Input:** dominoes = "RR.L"
    **Output:** "RR.L"
    **Explanation:** The first domino expends no additional force on the second domino.
    

**Example 2:**

![](../java/images/lc_0838_push_dominoes_img1.png)
    
    
    **Input:** dominoes = ".L.R...LR..L.."
    **Output:** "LL.RR.LLRRLL.."
    

**Constraints:**

  * `n == dominoes.length`
  * `1 <= n <= 10^5`
  * `dominoes[i]` is either `'L'`, `'R'`, or `'.'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0838_PushDominoes_Approach1_test.py`](../../../../../../test/python/dp/lc_0838_push_dominoes/Solution0838_PushDominoes_Approach1_test.py) · [`Solution0838_PushDominoes_Approach2_test.py`](../../../../../../test/python/dp/lc_0838_push_dominoes/Solution0838_PushDominoes_Approach2_test.py) · [`Solution0838_PushDominoes_Approach3_test.py`](../../../../../../test/python/dp/lc_0838_push_dominoes/Solution0838_PushDominoes_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0838_PushDominoes_Approach1.py`](./Solution0838_PushDominoes_Approach1.py)

```python
class Solution0838_PushDominoes_Approach1(object):
    def pushDominoes(self, dominoes):
        symbols = [(i, x) for i, x in enumerate(dominoes) if x != '.']
        symbols = [(-1, 'L')] + symbols + [(len(dominoes), 'R')]

        ans = list(dominoes)
        for (i, x), (j, y) in zip(symbols, symbols[1:]):
            if x == y:
                for k in xrange(i+1, j):
                    ans[k] = x
            elif x > y: #RL
                for k in xrange(i+1, j):
                    ans[k] = '.LR'[cmp(k-i, j-k)]

        return "".join(ans)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0838_PushDominoes_Approach2.py`](./Solution0838_PushDominoes_Approach2.py)

```python
class Solution0838_PushDominoes_Approach2(object):
    def pushDominoes(self, dominoes):
        N = len(dominoes)
        force = [0] * N

        # Populate forces going from left to right
        f = 0
        for i in xrange(N):
            if dominoes[i] == 'R': f = N
            elif dominoes[i] == 'L': f = 0
            else: f = max(f-1, 0)
            force[i] += f

        # Populate forces going from right to left
        f = 0
        for i in xrange(N-1, -1, -1):
            if dominoes[i] == 'L': f = N
            elif dominoes[i] == 'R': f = 0
            else: f = max(f-1, 0)
            force[i] -= f

        return "".join('.' if f==0 else 'R' if f > 0 else 'L'
                       for f in force)
```

### 🐍 Python 3: 🁢 Domino Push Simulation — Left & Right Forces ⚙️ — [`Solution0838_PushDominoes_Approach3.py`](./Solution0838_PushDominoes_Approach3.py)

#### 📝 Explanation

**🧠 Intuition**

Dominoes can fall left `'L'` or right `'R'`, or stay upright `'.'`.
We simulate the propagation of forces from `'L'` and `'R'`, ensuring they influence the dominoes between them accordingly.

Key idea:
- When we encounter an `'R'`, it starts pushing right until another force interrupts it.
- When we encounter an `'L'`, it either:
  - Collides with a previous `'R'` (balanced fall inward), or
  - Pushes everything leftward if no `'R'` was before it.

---

**🧭 Approach**

1. Traverse the domino string from left to right.
2. Track:
   - `last_right`: index of the last seen `'R'`
   - `last_left`: index where left pushes start if no `'R'` is in play
3. On encountering:
   - `'R'`: fill all `'.'`s between previous `'R'` and this one with `'R'`
   - `'L'`:
     - If a `'R'` was active → fill inwards (`'R'...L`) toward the center
     - Otherwise → fill all dominoes from `last_left` to this `'L'` with `'L'`
4. After the loop, if a `'R'` was still pending, push all remaining to the right.

---

**📊 Complexity**

- **Time complexity:** $$O(n)$$
  Each character is visited at most twice.

- **Space complexity:** $$O(1)$$
  In-place string manipulation.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/push-dominoes/solutions/6706897/)_

```python
class Solution0838_PushDominoes_Approach3:
    def pushDominoes(self, dominoes: str) -> str:
        dominoes = list(dominoes)
        n = len(dominoes)
        last_right = -1
        last_left = 0

        for i, d in enumerate(dominoes):
            if d == 'R':
                if last_right != -1:
                    for j in range(last_right + 1, i):
                        dominoes[j] = 'R'
                last_right = i
            elif d == 'L':
                if last_right != -1:
                    l, r = last_right + 1, i - 1
                    while l < r:
                        dominoes[l], dominoes[r] = 'R', 'L'
                        l += 1
                        r -= 1
                    last_right = -1
                else:
                    for j in range(last_left, i):
                        dominoes[j] = 'L'
                last_left = i

        if last_right != -1:
            for i in range(last_right + 1, n):
                dominoes[i] = 'R'

        return ''.join(dominoes)
```

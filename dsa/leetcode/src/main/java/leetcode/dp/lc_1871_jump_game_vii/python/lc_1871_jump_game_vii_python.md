[← Back to Dynamic Programming](../../README.md)

# 🧩 #1871 — Jump Game VII (Python)

## 📖 Problem Statement

You are given a **0-indexed** binary string `s` and two integers `minJump` and `maxJump`. In the beginning, you are standing at index `0`, which is equal to `'0'`. You can move from index `i` to index `j` if the following conditions are fulfilled:

  * `i + minJump <= j <= min(i + maxJump, s.length - 1)`, and
  * `s[j] == '0'`.



Return `true` _if you can reach index_`s.length - 1` _in_`s` _, or_`false` _otherwise._

**Example 1:**
    
    
    **Input:** s = "_0_ 11 _0_ 1 _0_ ", minJump = 2, maxJump = 3
    **Output:** true
    **Explanation:**
    In the first step, move from index 0 to index 3. 
    In the second step, move from index 3 to index 5.
    

**Example 2:**
    
    
    **Input:** s = "01101110", minJump = 2, maxJump = 3
    **Output:** false
    

**Constraints:**

  * `2 <= s.length <= 10^5`
  * `s[i]` is either `'0'` or `'1'`.
  * `s[0] == '0'`
  * `1 <= minJump <= maxJump < s.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1871_JumpGameVii_Approach1_test.py`](../../../../../../test/python/dp/lc_1871_jump_game_vii/Solution1871_JumpGameVii_Approach1_test.py) · [`Solution1871_JumpGameVii_Approach2_test.py`](../../../../../../test/python/dp/lc_1871_jump_game_vii/Solution1871_JumpGameVii_Approach2_test.py) · [`Solution1871_JumpGameVii_Approach3_test.py`](../../../../../../test/python/dp/lc_1871_jump_game_vii/Solution1871_JumpGameVii_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1871_JumpGameVii_Approach1.py`](./Solution1871_JumpGameVii_Approach1.py)

```python
class Solution1871_JumpGameVii_Approach1:
    def canReach(self, s: str, minJump: int, maxJump: int) -> bool:
        n = len(s)
        f, pre = [0] * n, [0] * n
        f[0] = 1
        # since we start dynamic programming from i=minJump, we need to precompute the prefix sums for the part [0, minJump)
        for i in range(minJump):
            pre[i] = 1
        for i in range(minJump, n):
            left, right = i - maxJump, i - minJump
            if s[i] == "0":
                total = pre[right] - (0 if left <= 0 else pre[left - 1])
                f[i] = int(total != 0)
            pre[i] = pre[i - 1] + f[i]

        return bool(f[n - 1])
```

### 🐍 Python 2: 🔥 NARUTO BEATS 100% | SEE IT IN ACTION 🔥 — [`Solution1871_JumpGameVii_Approach2.py`](./Solution1871_JumpGameVii_Approach2.py)

#### 📝 Explanation

> Hope this visual explanation made the intuition easier to grasp ❤️
> Wishing you success in your coding journey🤞

**[SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii) 👇🔗**

> [Tap the title to understand quickly](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii) 🔗

[](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii)

---

**⚔️ [Naruto Analogy](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii)**

> Skip if not interested‼️

[](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii)

**[Naruto’s Chakra Path Training](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii) 🏔️**

<details>
<summary> 👈 Tap to open </summary>

<br>

Naruto is running across a long training bridge made of chakra platforms.

Each spot on the bridge is either:

Kakashi gives a rule:

> “You can only jump forward within a fixed range.”

Naruto confidently says:

> “Easy! I’ll just keep jumping forward 😤”

But then Kakashi adds:

Naruto:

> “So I have to find the *right distance zone*?! 😭”

Shikamaru sighs:

> “What a drag…”

Now Naruto realizes something:

At any position, he only cares if:

Not all of them… just at least one.

Kurama whispers:

> “Stop checking everything again and again… just track what’s usable.”

So Naruto learns:

Now every step becomes fast and smooth.

Naruto:

> “I’m basically surfing forward now 🔥”

</details>

---

**[What Are We Actually Doing?](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii)**

We move left → right through the string.

At each index:

But only indices inside:

If at least one reachable index exists → current becomes reachable.

---

**[Key Insight](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii)**

Instead of scanning every time:

So each step becomes:

---

**[Pattern](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii)**

| Signal                  | Technique                 |
| ----------------------- | ------------------------- |
| Fixed jump range        | Sliding Window            |
| Reachability chain      | Dynamic Tracking          |
| Avoid repeated scanning | Prefix-style accumulation |
| Binary string path      | Greedy DP                 |

Pattern →

---

**[Example Walkthrough](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii)**

Final:

---

**[Why This Works?](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii)**

Instead of re-checking every past index:

If:

then:

---

**[Code](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii)**

---

**[Complexity](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii)**

| Metric | Value    |
| ------ | -------- |
| Time   | **O(n)** |
| Space  | **O(n)** |

---

**[Recap](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii)**

Core idea:

Optimization:

Pattern:

---

| -------------------------------------------------------------------------------------------------------------------- |                                                                                                                     |
|  |

_Explanation source: [original post](https://leetcode.com/problems/jump-game-vii/solutions/8291518/)_

```python
class Solution1871_JumpGameVii_Approach2:
    def canReach(self, s: str, minJump: int, maxJump: int) -> bool:
        n = len(s)
        if s[-1] == '1':
            return False

        dp = [False] * n
        dp[0] = True

        reachable = 0

        for i in range(1, n):
            if i >= minJump and dp[i - minJump]:
                reachable += 1

            if i > maxJump and dp[i - maxJump - 1]:
                reachable -= 1

            if reachable > 0 and s[i] == '0':
                dp[i] = True

        return dp[-1]
```

### 🐍 Python 3: The Simplest Accepted BFS Solution You’ll Find | C++ Java Python | O(n) Explained — [`Solution1871_JumpGameVii_Approach3.py`](./Solution1871_JumpGameVii_Approach3.py)

#### 📝 Explanation

**Intuition**

We can think of this problem as a graph traversal problem.

- Every index is a node.
- From index `i`, we can jump to every index in the range:

but only if that position contains `'0'`.

A simple BFS works because we only need to know whether we can reach the last index or not.

The main problem with a naive BFS/DFS is that we may repeatedly scan the same ranges again and again, causing TLE.

To optimize this, we maintain a variable called `further`.

`further` stores the farthest index range that has already been processed.

So whenever we process a new node, we only scan the new unseen part of the range instead of rescanning old indices.

**Approach**

1. Start BFS from index `0`.

2. For every current index `idx`, valid next jumps lie in:

3. Instead of scanning the entire range every time, we start from:

because all indices before `further` were already checked earlier.

4. If a position contains `'0'`:
   - push it into the queue

5. If we ever reach `n-1`, return `true`.

6. If BFS finishes without reaching the last index, return `false`.

**Complexity**

- Time complexity:

Each index is processed at most once.

- Space complexity:

For queue .

_Explanation source: [original post](https://leetcode.com/problems/jump-game-vii/solutions/8291754/)_

```python
from collections import deque

class Solution1871_JumpGameVii_Approach3:
    def canReach(self, s: str, minJump: int, maxJump: int) -> bool:

        n = len(s)

        q = deque([0])

        further = 0

        while q:

            idx = q.popleft()

            if idx == n - 1:
                return True

            l = max(further + 1, idx + minJump)
            r = min(idx + maxJump, n - 1)

            for k in range(l, r + 1):

                if s[k] == '0':
                    q.append(k)

            further = max(further, r)

        return False
```

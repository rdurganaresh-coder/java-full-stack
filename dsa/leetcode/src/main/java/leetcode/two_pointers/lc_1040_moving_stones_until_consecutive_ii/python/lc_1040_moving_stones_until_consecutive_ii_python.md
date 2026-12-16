[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1040 — Moving Stones Until Consecutive II (Python)

## 📖 Problem Statement

There are some stones in different positions on the X-axis. You are given an integer array `stones`, the positions of the stones.

Call a stone an **endpoint stone** if it has the smallest or largest position. In one move, you pick up an **endpoint stone** and move it to an unoccupied position so that it is no longer an **endpoint stone**.

  * In particular, if the stones are at say, `stones = [1,2,5]`, you cannot move the endpoint stone at position `5`, since moving it to any position (such as `0`, or `3`) will still keep that stone as an endpoint stone.



The game ends when you cannot make any more moves (i.e., the stones are in three consecutive positions).

Return _an integer array_`answer` _of length_`2` _where_ :

  * `answer[0]` _is the minimum number of moves you can play, and_
  * `answer[1]` _is the maximum number of moves you can play_.



**Example 1:**
    
    
    **Input:** stones = [7,4,9]
    **Output:** [1,2]
    **Explanation:** We can move 4 -> 8 for one move to finish the game.
    Or, we can move 9 -> 5, 4 -> 6 for two moves to finish the game.
    

**Example 2:**
    
    
    **Input:** stones = [6,5,4,3,10]
    **Output:** [2,3]
    **Explanation:** We can move 3 -> 8 then 10 -> 7 to finish the game.
    Or, we can move 3 -> 7, 4 -> 8, 5 -> 9 to finish the game.
    Notice we cannot move 10 -> 2 to finish the game, because that would be an illegal move.
    

**Constraints:**

  * `3 <= stones.length <= 10^4`
  * `1 <= stones[i] <= 10^9`
  * All the values of `stones` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1040_MovingStonesUntilConsecutiveIi_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1040_moving_stones_until_consecutive_ii/Solution1040_MovingStonesUntilConsecutiveIi_Approach1_test.py) · [`Solution1040_MovingStonesUntilConsecutiveIi_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1040_moving_stones_until_consecutive_ii/Solution1040_MovingStonesUntilConsecutiveIi_Approach2_test.py) · [`Solution1040_MovingStonesUntilConsecutiveIi_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_1040_moving_stones_until_consecutive_ii/Solution1040_MovingStonesUntilConsecutiveIi_Approach3_test.py)

### 🐍 Python 1: python3 — [`Solution1040_MovingStonesUntilConsecutiveIi_Approach1.py`](./Solution1040_MovingStonesUntilConsecutiveIi_Approach1.py)

```python
class Solution1040_MovingStonesUntilConsecutiveIi_Approach1:
    def numMovesStonesII(self, stones: list[int]) -> list[int]:
        """
        1. For the higher bound, it is determined by either moving the leftmost
            to the right side, or by moving the rightmost to the left side:
            1.1 If moving leftmost to the right side, the available moving
                positions are A[n - 1] - A[1] + 1 - (n - 1) = 
                A[n - 1] - A[1] - n + 2
            1.2 If moving rightmost to the left side, the available moving
                positions are A[n - 2] - A[0] + 1 - (n - 1) = 
                A[n - 2] - A[0] - n + 2.
        2. For the lower bound, we could use sliding window to find a window
            that contains the most consecutive stones (A[i] - A[i - 1] = 1):
            2.1 Generally the moves we need are the same as the number of
                missing stones in the current window.
            2.3 When the window is already consecutive and contains all the
                n - 1 stones, we need at least 2 steps to move the last stone
                into the current window. For example, 1,2,3,4,10:
                2.3.1 We need to move 1 to 6 first as we are not allowed to
                    move 10 to 5 as it will still be an endpoint stone.
                2.3.2 Then we need to move 10 to 5 and now the window becomes
                    2,3,4,5,6.
        """
        A, N = sorted(stones), len(stones)
        maxMoves = max(A[N - 1] - A[1] - N + 2, A[N - 2] - A[0] - N + 2)
        minMoves = N

        # Calculate minimum moves through sliding window.
        start = 0
        for end in range(N):
            while A[end] - A[start] + 1 > N:
                start += 1

            if end - start + 1 == N - 1 and A[end] - A[start] + 1 == N - 1:
                # Case: N - 1 stones with N - 1 positions.
                minMoves = min(minMoves, 2)
            else:
                minMoves = min(minMoves, N - (end - start + 1))

        return [minMoves, maxMoves]
```

### 🐍 Python 2: Simple Python Solution - Beats 100% — [`Solution1040_MovingStonesUntilConsecutiveIi_Approach2.py`](./Solution1040_MovingStonesUntilConsecutiveIi_Approach2.py)

```python
class Solution1040_MovingStonesUntilConsecutiveIi_Approach2:
    def numMovesStonesII(self, stones: list[int]) -> list[int]:
        stones.sort()
        n = len(stones)
        high = max(stones[-1] - stones[1] + 1 - (n - 1), stones[-2] - stones[0] + 1 - (n - 1))
        idx, low = 0, n
        for i in range(n):
            while stones[i] - stones[idx] + 1 > n:
                idx += 1
            cnt = i - idx + 1
            if cnt == n - 1 and stones[i] - stones[idx] == n - 2:
                low = min(low, 2)
            else:
                low = min(low, n - cnt)
        return [low, high]
```

### 🐍 Python 3: Python medium — [`Solution1040_MovingStonesUntilConsecutiveIi_Approach3.py`](./Solution1040_MovingStonesUntilConsecutiveIi_Approach3.py)

```python
class Solution1040_MovingStonesUntilConsecutiveIi_Approach3:
    def numMovesStonesII(self, stones: List[int]) -> List[int]:
        N = len(stones)
        stones.sort()
        mx = sum(stones[i]-stones[i-1]-1 for i in range(1, N-1))

        mx = max(mx, sum((stones[i]-stones[i-1]-1) for i in range(2, N)))


        mn = 10 ** 12


        l = 0

        for r in range(N):

            while stones[r]-stones[l]+1>N:
                l+=1


            amt = r-l+1
            left = N-amt

            if left == 1 and stones[r] - stones[l] + 1 == N-1:
                left = 2

            mn = min(mn, left)






        return [mn, mx]
```

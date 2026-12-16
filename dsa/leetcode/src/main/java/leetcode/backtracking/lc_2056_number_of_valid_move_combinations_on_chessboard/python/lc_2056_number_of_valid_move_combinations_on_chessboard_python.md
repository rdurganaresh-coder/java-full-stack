[← Back to Backtracking](../../README.md)

# 🧩 #2056 — Number of Valid Move Combinations On Chessboard (Python)

## 📖 Problem Statement

There is an `8 x 8` chessboard containing `n` pieces (rooks, queens, or bishops). You are given a string array `pieces` of length `n`, where `pieces[i]` describes the type (rook, queen, or bishop) of the `i^th` piece. In addition, you are given a 2D integer array `positions` also of length `n`, where `positions[i] = [r_i, c_i]` indicates that the `i^th` piece is currently at the **1-based** coordinate `(r_i, c_i)` on the chessboard.

When making a **move** for a piece, you choose a **destination** square that the piece will travel toward and stop on.

  * A rook can only travel **horizontally or vertically** from `(r, c)` to the direction of `(r+1, c)`, `(r-1, c)`, `(r, c+1)`, or `(r, c-1)`.
  * A queen can only travel **horizontally, vertically, or diagonally** from `(r, c)` to the direction of `(r+1, c)`, `(r-1, c)`, `(r, c+1)`, `(r, c-1)`, `(r+1, c+1)`, `(r+1, c-1)`, `(r-1, c+1)`, `(r-1, c-1)`.
  * A bishop can only travel **diagonally** from `(r, c)` to the direction of `(r+1, c+1)`, `(r+1, c-1)`, `(r-1, c+1)`, `(r-1, c-1)`.



You must make a **move** for every piece on the board simultaneously. A **move combination** consists of all the **moves** performed on all the given pieces. Every second, each piece will instantaneously travel **one square** towards their destination if they are not already at it. All pieces start traveling at the `0^th` second. A move combination is **invalid** if, at a given time, **two or more** pieces occupy the same square.

Return _the number of**valid** move combinations_​​​​​.

**Notes:**

  * **No two pieces** will start in the**same** square.
  * You may choose the square a piece is already on as its **destination**.
  * If two pieces are **directly adjacent** to each other, it is valid for them to **move past each other** and swap positions in one second.



**Example 1:**

![](../java/images/lc_2056_number_of_valid_move_combinations_on_chessboard_img1.png)
    
    
    **Input:** pieces = ["rook"], positions = [[1,1]]
    **Output:** 15
    **Explanation:** The image above shows the possible squares the piece can move to.
    

**Example 2:**

![](../java/images/lc_2056_number_of_valid_move_combinations_on_chessboard_img2.png)
    
    
    **Input:** pieces = ["queen"], positions = [[1,1]]
    **Output:** 22
    **Explanation:** The image above shows the possible squares the piece can move to.
    

**Example 3:**

![](../java/images/lc_2056_number_of_valid_move_combinations_on_chessboard_img3.png)
    
    
    **Input:** pieces = ["bishop"], positions = [[4,3]]
    **Output:** 12
    **Explanation:** The image above shows the possible squares the piece can move to.
    

**Constraints:**

  * `n == pieces.length `
  * `n == positions.length`
  * `1 <= n <= 4`
  * `pieces` only contains the strings `"rook"`, `"queen"`, and `"bishop"`.
  * There will be at most one queen on the chessboard.
  * `1 <= r_i, c_i <= 8`
  * Each `positions[i]` is distinct.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2056_NumberOfValidMoveCombinationsOnChessboard_Approach1_test.py`](../../../../../../test/python/backtracking/lc_2056_number_of_valid_move_combinations_on_chessboard/Solution2056_NumberOfValidMoveCombinationsOnChessboard_Approach1_test.py) · [`Solution2056_NumberOfValidMoveCombinationsOnChessboard_Approach2_test.py`](../../../../../../test/python/backtracking/lc_2056_number_of_valid_move_combinations_on_chessboard/Solution2056_NumberOfValidMoveCombinationsOnChessboard_Approach2_test.py) · [`Solution2056_NumberOfValidMoveCombinationsOnChessboard_Approach3_test.py`](../../../../../../test/python/backtracking/lc_2056_number_of_valid_move_combinations_on_chessboard/Solution2056_NumberOfValidMoveCombinationsOnChessboard_Approach3_test.py)

### 🐍 Python 1: ✅ Python3 | DFS with backtracking | Clean code with comments — [`Solution2056_NumberOfValidMoveCombinationsOnChessboard_Approach1.py`](./Solution2056_NumberOfValidMoveCombinationsOnChessboard_Approach1.py)

```python
class Solution2056_NumberOfValidMoveCombinationsOnChessboard_Approach1:
    BOARD_SIZE = 8

    def diag(self, r, c):
        # Return all diagonal indices except (r, c)
        # Diagonal indices has the same r - c
        inv = r - c
        result = []
        for ri in range(self.BOARD_SIZE):
            ci = ri - inv
            if 0 <= ci < self.BOARD_SIZE and ri != r:
                result.append((ri, ci))

        return result

    def reverseDiag(self, r, c):
        # Return all reverse diagonal indices except (r, c)
        # Reverse diagonal indices has the same r + c
        inv = r + c
        result = []
        for ri in range(self.BOARD_SIZE):
            ci = inv - ri
            if 0 <= ci < self.BOARD_SIZE and ri != r:
                result.append((ri, ci))

        return result

    def generatePossiblePositions(self, piece, start):
        # Generate list of possible positions for every figure
        rs, cs = start[0] - 1, start[1] - 1

        # Start position
        result = [(rs, cs)]

        # Straight
        if piece == "rook" or piece == "queen":
            result.extend([(r, cs) for r in range(self.BOARD_SIZE) if r != rs])
            result.extend([(rs, c) for c in range(self.BOARD_SIZE) if c != cs])

        # Diagonal
        if piece == "bishop" or piece == "queen":
            result.extend(self.diag(rs, cs))
            result.extend(self.reverseDiag(rs, cs))

        return result

    def collide(self, start1, end1, start2, end2):
        # Check if two figures will collide
        # Collision occures if: 
        #  - two figures have the same end points
        #  - one figure stands on the way of second one
        #
        # For this purpose let's model each step of two pieces 
        # and compare their positions at every time step.

        def steps(start, end):
            # Total steps that should be done
            return abs(end - start)

        def step(start, end):
            # Step direction -1, 0, 1
            if steps(start, end) == 0:
                return 0
            return (end - start) / steps(start, end)

        (rstart1, cstart1), (rend1, cend1) = start1, end1
        (rstart2, cstart2), (rend2, cend2) = start2, end2

        # Find step direction for each piece
        rstep1, cstep1 = step(rstart1, rend1), step(cstart1, cend1)
        rstep2, cstep2 = step(rstart2, rend2), step(cstart2, cend2)

        # Find maximum number of steps for each piece
        max_step1 = max(steps(rstart1, rend1), steps(cstart1, cend1))
        max_step2 = max(steps(rstart2, rend2), steps(cstart2, cend2))

        # Move pieces step by step and compare their positions
        for step_i in range(max(max_step1, max_step2) + 1):
            step_i1 = min(step_i, max_step1)
            r1 = rstart1 + step_i1 * rstep1
            c1 = cstart1 + step_i1 * cstep1

            step_i2 = min(step_i, max_step2)
            r2 = rstart2 + step_i2 * rstep2
            c2 = cstart2 + step_i2 * cstep2

            # If positions are the same then collision occures
            if r1 == r2 and c1 == c2:
                return True

        return False

    def countCombinations(self, pieces: List[str], positions: List[List[int]]) -> int:
        if len(pieces) == 0:
            return 0

        n = len(pieces)

        # Make zero-indexed
        start_positions = [[r - 1, c - 1] for r, c in positions]

        # All possible positions
        possible_positions = [
            self.generatePossiblePositions(piece, start) 
            for piece, start in zip(pieces, positions)
        ]

        # Let's use DFS with backtracking
        # For that we will keep set of already occupied coordinates
        # and current positions of pieces
        occupied = set()
        current_positions = [None] * n  # None means that we didn't placed the piece

        def collision(start, end):
            # Helper to check if moving from start to end position will collide with someone
            for start2, end2 in zip(start_positions, current_positions):
                if end2 is not None and self.collide(start, end, start2, end2):
                    return True
            return False

        def dfs(piece_i=0):
            # All pieces are placed
            if piece_i == n:
                return 1

            result = 0
            for position in possible_positions[piece_i]:
                # If position already occupied of collides with other pieces then skip it
                if position in occupied or collision(start_positions[piece_i], position):
                    continue

                # Occupy the position
                occupied.add(position)
                current_positions[piece_i] = position

                # Run DFS for next piece
                result += dfs(piece_i + 1)

                # Release the position
                occupied.remove(position)
                current_positions[piece_i] = None

            return result

        return dfs()
```

### 🐍 Python 2: Simple Python Solution - Beats 100% — [`Solution2056_NumberOfValidMoveCombinationsOnChessboard_Approach2.py`](./Solution2056_NumberOfValidMoveCombinationsOnChessboard_Approach2.py)

```python
from itertools import product

class Solution2056_NumberOfValidMoveCombinationsOnChessboard_Approach2:
    def countCombinations(self, pieces: list[str], positions: list[list[int]]) -> int:
        dirs = {
            'rook': [(1,0), (-1,0), (0,1), (0,-1)],
            'bishop': [(1,1), (1,-1), (-1,1), (-1,-1)],
            'queen': [(1,0), (-1,0), (0,1), (0,-1), (1,1), (1,-1), (-1,1), (-1,-1)]
                }
        n = len(pieces)
        dests = []
        steps = 0
        for piece, (row, col) in zip(pieces, positions):
            lst = []
            for dr, dc in dirs[piece]:
                nr, nc = row, col
                step = 0
                while (1 <= nr+dr and nr+dr <= 8) and (1 <= nc+dc and nc+dc <= 8):
                    nr += dr
                    nc += dc
                    step += 1
                    lst.append((row, col, dr, dc, step))
                    steps = max(steps, step)
            lst.append((row, col, 0, 0, 0))
            dests.append(lst)
        cnt = 0
        for case in product(*dests):
            ok = True
            for t in range(steps+1):
                seen = set()
                for r0, c0, dr, dc, st in case:
                    step = min(t, st)
                    row = r0 + dr*step
                    col = c0 + dc*step
                    if (row, col) in seen:
                        ok = False
                        break
                    seen.add((row, col))
                if not ok:
                    break
            if ok:
                cnt += 1
        return cnt
```

### 🐍 Python 3: implementation test — [`Solution2056_NumberOfValidMoveCombinationsOnChessboard_Approach3.py`](./Solution2056_NumberOfValidMoveCombinationsOnChessboard_Approach3.py)

```python
class Solution2056_NumberOfValidMoveCombinationsOnChessboard_Approach3:
    def countCombinations(self, pieces: list[str], positions: list[list[int]]) -> int:

        def oob(r, c):
            return r < 1 or r >= 9 or c < 1 or c >= 9

        # gives 4 lists of [(r, c, time1), (r, c, time2), ...]
        def rookMoves(r, c):
            moves = [[],[],[],[]]
            diffs = [[1,0],[-1,0],[0,1],[0,-1]]
            for i in range(len(diffs)):
                rd, cd = diffs[i]
                for time in range(1, 9):
                    nr = r + (rd * time)
                    nc = c + (cd * time)
                    if oob(nr, nc):
                        continue
                    moves[i].append((nr, nc, time))
            return moves

        # gives 4 lists of [(r, c, time1), (r, c, time2), ...]
        def bishopMoves(r, c):
            moves = [[],[],[],[]]
            diffs = [[1,1],[-1,-1],[1,-1],[-1,1]]
            for i in range(len(diffs)):
                rd, cd = diffs[i]
                for time in range(1, 9):
                    nr = r + (rd * time)
                    nc = c + (cd * time)
                    if oob(nr, nc):
                        continue
                    moves[i].append((nr, nc, time))
            return moves

        # gives 8 lists of [(r, c, time1), (r, c, time2), ...]
        def queenMoves(r, c):
            return rookMoves(r, c) + bishopMoves(r, c)

        pieceLists = []
        for i in range(len(pieces)):
            piece = pieces[i]
            r, c = positions[i]
            lst = rookMoves(r, c) if piece == 'rook' else bishopMoves(r, c) if piece == 'bishop' else queenMoves(r, c)
            pieceLists.append(lst)

        res = 0

        def bt(pieceI, timeMovesSet):
            nonlocal res
            if pieceI == len(pieces):
                res += 1
                return

            # stay put
            r, c = positions[pieceI]
            if not any((r, c, t) in timeMovesSet for t in range(1, 9)):
                for t in range(1, 9):
                    timeMovesSet.add((r, c, t))
                bt(pieceI + 1, timeMovesSet)
                for t in range(1, 9):
                    timeMovesSet.remove((r, c, t))

            channels = pieceLists[pieceI]
            for channel in channels:
                for i in range(len(channel)):
                    pf = channel[:i+1]
                    finalR, finalC, finalTime = pf[-1]
                    arr = pf[:]
                    for time in range(finalTime + 1, 9):
                        arr.append((finalR, finalC, time))
                    s = set(arr)
                    if s & timeMovesSet:
                        continue
                    timeMovesSet |= s
                    bt(pieceI + 1, timeMovesSet)
                    for v in s:
                        timeMovesSet.remove(v)
        bt(0, set())
        return res
```

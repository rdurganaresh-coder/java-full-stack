# Problem: Sliding Puzzle
# Approach: BFS over Compressed States | Precomputation | O(1) Look-up | Beats 100%
# Source: https://leetcode.com/problems/sliding-puzzle/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0773_SlidingPuzzle_Approach3:
    moves = {"123450": 0}
    adj = [[1, 3], [0, 2, 4], [1, 5], [0, 4], [1, 3, 5], [2, 4]]
    states = ["123450"]

    for s in states:
        z = s.find("0")

        for a in adj[z]:
            S = list(s)
            S[z], S[a] = S[a], S[z]

            n = "".join(S)
            if n in moves: continue
            moves[n] = moves[s] + 1

            states.append(n)

    def slidingPuzzle(self, board: list[list[int]]) -> int:
        return self.moves.get("".join(map(str, chain(*board))), -1)

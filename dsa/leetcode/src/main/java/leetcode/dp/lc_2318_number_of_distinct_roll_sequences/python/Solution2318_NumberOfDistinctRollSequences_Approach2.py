# Problem: Number of Distinct Roll Sequences
# Approach: Rust/Python/Go linear solution. Remember last two digits.
# Source: https://leetcode.com/problems/number-of-distinct-roll-sequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2318_NumberOfDistinctRollSequences_Approach2:
  def distinctSequences(self, n: int) -> int:
    if n == 1:
      return 6

    mapping = [  # -1 offset
      [1, 2, 3, 4, 5],
      [0, 2, 4],
      [0, 1, 3, 4],
      [0, 2, 4],
      [0, 1, 2, 3, 5],
      [0, 4]
    ]

    dp, MOD = [0] * 35, 10 ** 9 + 7
    for curr in range(6):
      for nxt in mapping[curr]:
        dp[curr * 6 + nxt] = 1

    for _ in range(n - 2):
      dp_ = [0] * 35
      for i, v in enumerate(dp):
        prev, curr = i // 6, i % 6
        for nxt in mapping[curr]:
          if prev != nxt and curr != nxt:
            dp_[curr * 6 + nxt] = (dp_[curr * 6 + nxt] + v) % MOD

      dp = dp_

    return sum(dp) % MOD

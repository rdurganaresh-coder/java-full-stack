# Problem: Shortest Impossible Sequence of Rolls
# Approach: Rust/Py linear solution 
# Source: https://leetcode.com/problems/shortest-impossible-sequence-of-rolls/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2350_ShortestImpossibleSequenceOfRolls_Approach2:
  def shortestSequence(self, rolls: List[int], k: int) -> int:
    res, cnt, num = 1, [False] * (k + 1), 0
    for v in rolls:
      if cnt[v] == False:
        cnt[v], num = True, num + 1
        if num == k:
          num, res, cnt = 0, res + 1, [0] * (k + 1)

    return res

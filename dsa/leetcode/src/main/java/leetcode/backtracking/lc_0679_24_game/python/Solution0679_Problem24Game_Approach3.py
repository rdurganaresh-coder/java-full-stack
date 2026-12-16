# Problem: 24 Game
# Approach: Beats 100% ⭐⚡| DFS + Math Tricks | Zero Redundancy 🏆
# Source: https://leetcode.com/problems/24-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from math import isclose
class Solution0679_Problem24Game_Approach3:
    def judgePoint24(self, cards: List[int]) -> bool:
      TARGET = 24.0
      EPS = 1e-4
      nums = [float(x) for x in cards]
      def dfs(a: list[float]) -> bool:
          n = len(a)
          if n == 1:
              return abs(a[0] - TARGET) < EPS
          for i in range(n):
              for j in range(i + 1, n):
                  x, y = a[i], a[j]
                  rest = [a[k] for k in range(n) if k != i and k != j]
                  for v in (x + y, x * y, x - y, y - x):
                      if dfs(rest + [v]):
                          return True
                  if abs(y) > EPS and dfs(rest + [x / y]):
                      return True
                  if abs(x) > EPS and dfs(rest + [y / x]):
                      return True
          return False
      return dfs(nums)

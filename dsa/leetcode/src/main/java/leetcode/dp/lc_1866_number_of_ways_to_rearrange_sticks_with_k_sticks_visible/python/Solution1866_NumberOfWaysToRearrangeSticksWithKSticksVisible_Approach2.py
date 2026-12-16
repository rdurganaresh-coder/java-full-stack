# Problem: Number of Ways to Rearrange Sticks With K Sticks Visible
# Approach: ◈ Python ◈ DP ◈ Counting ◈ Math
# Source: https://leetcode.com/problems/number-of-ways-to-rearrange-sticks-with-k-sticks-visible/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from functools import lru_cache
class Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach2:
  def rearrangeSticks(self, n: int, k: int) -> int:
    MOD = int(1e9+7)
    def invariant1(N,K=None):
      try:
        assert N>0
        if(K is not None):
          assert N>=K
        return True
      except:
        return False
    @lru_cache(maxsize=None)
    def p(N,K):
      if( not invariant1(N,K)):
        return 0
      if(N==K):
        return 1
      res = p(N-1,K-1) + (N-1) * p(N-1,K)
      return res % MOD
    return p(n,k)

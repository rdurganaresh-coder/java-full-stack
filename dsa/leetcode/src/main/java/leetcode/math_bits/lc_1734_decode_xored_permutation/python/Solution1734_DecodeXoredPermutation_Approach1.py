# Problem: Decode XORed Permutation
# Approach: 🍒 Psst, Senpai... XOR Knows the First Number! (๑>◡<๑) 
# Source: https://leetcode.com/problems/decode-xored-permutation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1734_DecodeXoredPermutation_Approach1:
  def decode(self, encoded: List[int]) -> List[int]:
    n = len(encoded) + 1
    full = tail = 0

    for i in range(1, n + 1):
      full ^= i
    for i in range(1, n - 1, 2):
      tail ^= encoded[i]

    perm = [0] * n
    perm[0] = full ^ tail

    for i in range(n - 1):
      perm[i + 1] = perm[i] ^ encoded[i]

    return perm

# Problem: Reverse Bits
# Approach: Bitset+XOR swap vs ctz+Brian Kernighan|beats 100%
# Source: https://leetcode.com/problems/reverse-bits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0190_ReverseBits_Approach3:
    def reverseBits(self, n: int) -> int:
        if n==0: return 0
        ans=0
        while n>0:
            ans+=1<<(32-(n&-n).bit_length())
            n&=(n-1)
        return ans

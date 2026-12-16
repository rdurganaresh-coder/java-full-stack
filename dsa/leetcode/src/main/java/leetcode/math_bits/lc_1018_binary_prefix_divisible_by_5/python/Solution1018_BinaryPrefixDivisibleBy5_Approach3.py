# Problem: Binary Prefix Divisible By 5
# Approach:  most-significant-bit first->1 line->NO %5|beats 100%
# Source: https://leetcode.com/problems/binary-prefix-divisible-by-5/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1018_BinaryPrefixDivisibleBy5_Approach3:
    def prefixesDivBy5(self, nums: List[int]) -> List[bool]:
        return (msb:=0) or [((msb:=((msb<<1)+x)%5)==0) for x in nums ]

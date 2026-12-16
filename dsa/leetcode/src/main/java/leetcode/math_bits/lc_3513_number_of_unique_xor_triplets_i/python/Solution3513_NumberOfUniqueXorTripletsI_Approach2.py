# Problem: Number of Unique XOR Triplets I
# Approach: Number of Unique XOR Triplets || Bit width || Bit Smearing || Branchless || Beats 100%
# Source: https://leetcode.com/problems/number-of-unique-xor-triplets-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3513_NumberOfUniqueXorTripletsI_Approach2:
    def uniqueXorTriplets(self, nums: List[int]) -> int:
        n = len(nums)        
        return 1 << (n.bit_length() - 3 // (n + 1))

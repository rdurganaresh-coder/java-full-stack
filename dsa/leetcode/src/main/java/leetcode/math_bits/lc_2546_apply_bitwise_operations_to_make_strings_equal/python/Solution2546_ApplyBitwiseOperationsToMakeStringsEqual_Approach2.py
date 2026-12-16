# Problem: Apply Bitwise Operations to Make Strings Equal
# Approach: [Python3/Golang/Rust] Count one
# Source: https://leetcode.com/problems/apply-bitwise-operations-to-make-strings-equal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2546_ApplyBitwiseOperationsToMakeStringsEqual_Approach2:
    def makeStringsEqual(self, s: str, target: str) -> bool:
        return '1' in s and '1' in target or '1' not in target and '1' not in s

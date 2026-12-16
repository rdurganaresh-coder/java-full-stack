# Problem: Minimum Number of Flips to Make the Binary String Alternating
# Approach: Python3 ||  tally the flips  || T/S: 94% / 71%
# Source: https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3:
    def minFlips(self, s: str) -> int:

        n, list0, list1, s, ans = len(s), [0,0], [0,0], list(map(int,s)), inf

        for i,digit in enumerate(s):
            list0[(i&1)^(digit)]+= 1

        if not n%2: return min(list0)

        for i,digit in enumerate(s):
            list0[ i&1^digit]-= 1
            list1[~i&1^digit]+= 1

            ans = min(ans,list0[0]+list1[0],list0[1]+list1[1])

        return ans

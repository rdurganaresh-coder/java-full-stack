# Problem: Minimum Possible Integer After at Most K Adjacent Swaps On Digits
# Approach: SortedList abuse O(10 * n * log n)
# Source: https://leetcode.com/problems/minimum-possible-integer-after-at-most-k-adjacent-swaps-on-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach2:
    def minInteger(self, num: str, k: int) -> str:

        # we want every digit stored in sorted order in one big SL, so we store tuples:
        # (indexForKeepingSortedPositions, value)
        sl = SortedList()
        for i, v in enumerate(num):
            sl.add((i, int(v)))

        # now I will construct the answer one position at a time, trying smaller digits first
        # "can I bring a 1 to the front?"
        # we need the leftmost 1 that is still an option, and how many moves it takes to bring it to the left
        # its position in the big `sl` will literally tell us how far in the sl it is
        # sl.index(tuple) -> tells us the idx in the sl

        # but for a given digit, we also want the leftmost tuple for that digit, which is kind of key-ing
        # by the second term in the tuples

        # to support these, we also bookkeep 10 mini SLs for each digit, and the leftmost is just the active smallest one for that digit
        digitToSl = [SortedList() for _ in range(10)]

        for i, v in enumerate(num):
            digitToSl[int(v)].add((i, int(v)))

        remainOps = k
        res = []
        for i in range(len(num)):
            for d in range(10):
                miniSl = digitToSl[d]
                if not miniSl:
                    continue
                leftmostIdx, _ = miniSl[0]
                posInBig = sl.index((leftmostIdx, d))
                if posInBig <= remainOps:
                    remainOps -= posInBig
                    sl.remove((leftmostIdx, d))
                    res.append(str(d))
                    miniSl.pop(0)
                    break

        return ''.join(res)

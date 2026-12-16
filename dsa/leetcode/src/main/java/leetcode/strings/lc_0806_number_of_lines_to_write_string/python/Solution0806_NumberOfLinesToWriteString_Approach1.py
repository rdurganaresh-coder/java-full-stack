# Problem: Number of Lines To Write String
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/number-of-lines-to-write-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0806_NumberOfLinesToWriteString_Approach1(object):
    def numberOfLines(self, widths, S):
        lines, width = 1, 0
        for c in S:
            w = widths[ord(c) - ord('a')]
            width += w
            if width > 100:
                lines += 1
                width = w

        return lines, width

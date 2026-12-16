# Problem: Number of Lines To Write String
# Approach: With INDIAN tadka|| [CPP/JAVA/PY]  --code
# Source: https://leetcode.com/problems/number-of-lines-to-write-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0806_NumberOfLinesToWriteString_Approach2:
    def numberOfLines(self, widths: List[int], s: str) -> List[int]:
        lines = 1
        total = 0
        for ch in s:
            w = widths[ord(ch) - ord('a')]
            if total + w > 100:
                lines += 1
                total = 0
            total += w
        return [lines, total]

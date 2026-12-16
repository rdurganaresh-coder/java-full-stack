# Problem: Split Strings by Separator
# Approach: 🚀 My Solution to the Problem: Split Words by Separator
# Source: https://leetcode.com/problems/split-strings-by-separator/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2788_SplitStringsBySeparator:
    def splitWordsBySeparator(self, words: List[str], separator: str) -> List[str]:
        ans = []

        for word in words:
            for i in word.split(separator):
                if i:
                    ans.append(i)

        return ans

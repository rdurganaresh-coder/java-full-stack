# Problem: Redistribute Characters to Make All Strings Equal
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/redistribute-characters-to-make-all-strings-equal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach2:
    def makeEqual(self, words: List[str]) -> bool:
        return not any([val % len(words) for val in collections.Counter("".join(words)).values()])

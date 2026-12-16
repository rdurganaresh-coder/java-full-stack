# Problem: Find the Sequence of Strings Appeared on the Screen
# Approach: Direct Construction — O(n·m) Time
# Source: https://leetcode.com/problems/find-the-sequence-of-strings-appeared-on-the-screen/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3324_FindTheSequenceOfStringsAppearedOnTheScreen:
    def stringSequence(self, target: str) -> List[str]:
        res = []
        prefix = ""

        for ch in target:
            for code in range(ord('a'), ord(ch) + 1):
                res.append(prefix + chr(code))

            prefix += ch

        return res

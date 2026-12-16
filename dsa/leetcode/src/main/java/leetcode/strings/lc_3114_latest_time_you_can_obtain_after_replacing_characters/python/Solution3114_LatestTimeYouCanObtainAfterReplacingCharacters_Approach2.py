# Problem: Latest Time You Can Obtain After Replacing Characters
# Approach: 5 Lines
# Source: https://leetcode.com/problems/latest-time-you-can-obtain-after-replacing-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters_Approach2:
    def findLatestTime(self, s: str) -> str:
        hh, mm = [list(part) for part in s.split(":")]
        if hh[0] == "?":
            hh[0] = "1" if hh[1] in "01?" else "0"
        if hh[1] == "?":
            hh[1] = "1" if hh[0] == "1" else "9"
        return ":".join(
            [
                "".join(hh),
                "".join(v if mm[i] == "?" else mm[i] for i, v in enumerate(["5", "9"])),
            ]
        )

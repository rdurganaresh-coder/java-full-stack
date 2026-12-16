# Problem: Find Special Substring of Length K
# Approach: [Python3] 1-line
# Source: https://leetcode.com/problems/find-special-substring-of-length-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3456_FindSpecialSubstringOfLengthK_Approach1:
    def hasSpecialSubstring(self, s: str, k: int) -> bool:
        return any(len(list(grp)) == k for _, grp in groupby(s))

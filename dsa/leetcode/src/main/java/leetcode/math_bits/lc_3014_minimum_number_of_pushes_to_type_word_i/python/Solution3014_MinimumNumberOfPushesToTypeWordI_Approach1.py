# Problem: Minimum Number of Pushes to Type Word I
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-number-of-pushes-to-type-word-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3014_MinimumNumberOfPushesToTypeWordI_Approach1:
    def minimumPushes(self, word: str) -> int:
        return sum(i // 8 + 1 for i in range(len(word)))

# Problem: Minimum Number of Pushes to Type Word II
# Approach: Simple | Interview Friendly |Greedy | Frequency Counting | Sort Frequencies | Java C++ C Python
# Source: https://leetcode.com/problems/minimum-number-of-pushes-to-type-word-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach3:
    def minimumPushes(self, word: str) -> int:
        char_count = [0] * 26

        for ch in word:
            char_count[ord(ch) - ord('a')] += 1

        char_count.sort(reverse=True)

        min_push_count = 0

        for i in range(26):
            min_push_count += char_count[i] * (i // 8 + 1)

        return min_push_count

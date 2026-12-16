# Problem: Reorganize String
# Approach: Video Solution
# Source: https://leetcode.com/problems/reorganize-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0767_ReorganizeString_Approach1:
    def reorganizeString(self, s: str) -> str:
        char_freq = {}
        for c in s:
            char_freq[c] = char_freq.get(c, 0) + 1

        max_heap = [(-freq, char) for char, freq in char_freq.items()]
        heapq.heapify(max_heap)

        res = []
        prev_freq, prev_char = 0, ""

        while max_heap:
            freq, char = heapq.heappop(max_heap)
            res.append(char)

            if prev_freq < 0:
                heapq.heappush(max_heap, (prev_freq, prev_char))

            freq += 1
            prev_freq, prev_char = freq, char

        if len(res) != len(s):
            return ""

        return "".join(res)

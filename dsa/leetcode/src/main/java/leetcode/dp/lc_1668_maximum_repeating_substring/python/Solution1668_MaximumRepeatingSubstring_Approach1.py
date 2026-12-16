# Problem: Maximum Repeating Substring
# Approach: 🌟 Beats 100% and Simplest Solution Python3 💯🔥
# Source: https://leetcode.com/problems/maximum-repeating-substring/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1668_MaximumRepeatingSubstring_Approach1:
    def maxRepeating(self, sequence: str, word: str) -> int:
        temp, res = word, 0
        while temp in sequence:
            res += 1
            temp += word
        return res

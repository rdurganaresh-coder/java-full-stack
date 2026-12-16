# Problem: Substring Matching Pattern
# Approach: Python Elegant & Short | Find vs Regex
# Source: https://leetcode.com/problems/substring-matching-pattern/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3407_SubstringMatchingPattern_Approach2:
    def hasMatch(self, string: str, pattern: str) -> bool:
        left_part, right_part = pattern.split('*')

        left_idx = string.find(left_part)
        right_idx = string.find(right_part, left_idx + len(left_part))

        return left_idx != -1 and right_idx != -1

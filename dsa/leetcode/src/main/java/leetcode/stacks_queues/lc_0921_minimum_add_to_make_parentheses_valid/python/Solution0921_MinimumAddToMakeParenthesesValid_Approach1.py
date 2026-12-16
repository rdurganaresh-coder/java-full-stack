# Problem: Minimum Add to Make Parentheses Valid
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-add-to-make-parentheses-valid/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0921_MinimumAddToMakeParenthesesValid_Approach1:
    def minAddToMakeValid(self, s: str) -> int:
        open_brackets = 0
        min_adds_required = 0

        for c in s:
            if c == "(":
                open_brackets += 1
            else:
                if open_brackets > 0:
                    open_brackets -= 1
                else:
                    min_adds_required += 1

        # Add the remaining open brackets as closing brackets would be required.
        return min_adds_required + open_brackets

# Problem: Minimum Time to Type Word Using Special Typewriter
# Approach: ✅Easiest Solution || Beats 100% || All Languages
# Source: https://leetcode.com/problems/minimum-time-to-type-word-using-special-typewriter/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach1:
    def minTimeToType(self, word: str) -> int:
        answer = 0
        pointer = 'a'

        for char in word:
            clockwise = abs(ord(char) - ord(pointer))
            counterclockwise = 26 - clockwise
            answer += min(clockwise, counterclockwise) + 1
            pointer = char

        return answer

# Problem: Percentage of Letter in String
# Approach: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡
# Source: https://leetcode.com/problems/percentage-of-letter-in-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2278_PercentageOfLetterInString_Approach2:
    def percentageLetter(self, s, letter):
        count = s.count(letter)
        return int((count / len(s)) * 100)

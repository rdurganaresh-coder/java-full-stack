# Problem: Generate a String With Characters That Have Odd Counts
# Approach: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡
# Source: https://leetcode.com/problems/generate-a-string-with-characters-that-have-odd-counts/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1374_GenerateAStringWithCharactersThatHaveOddCounts_Approach1:
    def generateTheString(self, n: int) -> str:
        s = ""
        if n % 2 == 0:
            s = "a" * (n-1) 
            s += "b"
        else:
            s = "a" * n

        return s

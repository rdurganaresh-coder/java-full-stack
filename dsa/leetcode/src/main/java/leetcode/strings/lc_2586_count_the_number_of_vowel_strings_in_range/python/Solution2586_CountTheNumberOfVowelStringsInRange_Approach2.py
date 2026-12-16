# Problem: Count the Number of Vowel Strings in Range
# Approach: 🔥🔥🔥EASY 100ms SOLUTION 🔥🔥🔥
# Source: https://leetcode.com/problems/count-the-number-of-vowel-strings-in-range/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2586_CountTheNumberOfVowelStringsInRange_Approach2:
    def vowelStrings(self, words: List[str], left: int, right: int) -> int:
        stack = ['a', 'e', 'i', 'o', 'u']
        count = 0
        for i in range(left, right + 1):
            if words[i][0] in stack and words[i][-1] in stack:
                count += 1
        return count

# Problem: Count the Number of Vowel Strings in Range
# Approach: Simple python code || Beginner friendly || Beats 100%
# Source: https://leetcode.com/problems/count-the-number-of-vowel-strings-in-range/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2586_CountTheNumberOfVowelStringsInRange_Approach1:
    def vowelStrings(self, words: List[str], left: int, right: int) -> int:
        count = 0
        vowels = "aeiou"
        for i in range(left, right+1):
            if words[i][0] in vowels and words[i][-1] in vowels:
                count += 1

        return count

# Problem: Count Beautiful Substrings I
# Approach: Brute force approach
# Source: https://leetcode.com/problems/count-beautiful-substrings-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2947_CountBeautifulSubstringsI:
    def beautifulSubstrings(self, s: str, k: int) -> int:
        vowels = ["a","e","i","o","u"]
        count = 0
        for i in range(len(s)):
            vowel = 0
            const = 0
            for j in range(i,len(s)):
                if s[j] in vowels:
                    vowel += 1
                else:
                    const += 1
                if vowel == const and vowel * const % k == 0:
                    count += 1
        return count

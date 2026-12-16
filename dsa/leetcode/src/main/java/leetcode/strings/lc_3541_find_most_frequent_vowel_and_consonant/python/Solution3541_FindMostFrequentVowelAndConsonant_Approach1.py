# Problem: Find Most Frequent Vowel and Consonant
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-most-frequent-vowel-and-consonant/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter


class Solution3541_FindMostFrequentVowelAndConsonant_Approach1:
    def maxFreqSum(self, s: str) -> int:
        mp = Counter(s)
        vowel = max((mp[ch] for ch in mp if ch in "aeiou"), default=0)
        consonant = max((mp[ch] for ch in mp if ch not in "aeiou"), default=0)
        return vowel + consonant

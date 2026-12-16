# Problem: Unique Length-3 Palindromic Subsequences
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/unique-length-3-palindromic-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1930_UniqueLength3PalindromicSubsequences_Approach2:
    def countPalindromicSubsequence(self, s: str) -> int:
        return sum([len(set(s[s.index(letter)+1:s.rindex(letter)])) for letter in set(s)])

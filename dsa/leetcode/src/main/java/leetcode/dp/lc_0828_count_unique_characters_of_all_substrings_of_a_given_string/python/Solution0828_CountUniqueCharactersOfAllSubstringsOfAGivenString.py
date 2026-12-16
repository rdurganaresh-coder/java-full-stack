# Problem: Count Unique Characters of All Substrings of a Given String
# Approach: 🟢Probably the Easiest Solution Here | Try Once | C++ Java Python
# Source: https://leetcode.com/problems/count-unique-characters-of-all-substrings-of-a-given-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0828_CountUniqueCharactersOfAllSubstringsOfAGivenString:
    def uniqueLetterString(self, s: str) -> int:
        n = len(s)

        left = [0] * n
        right = [0] * n
        prev = [-1] * 26

        for i in range(n):
            idx = ord(s[i]) - ord('A')
            left[i] = prev[idx]
            prev[idx] = i

        prev = [n] * 26

        for i in range(n - 1, -1, -1):
            idx = ord(s[i]) - ord('A')
            right[i] = prev[idx]
            prev[idx] = i

        ans = 0

        for i in range(n):
            ans += (i - left[i]) * (right[i] - i)

        return ans

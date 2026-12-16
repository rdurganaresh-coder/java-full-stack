# Problem: Substrings That Begin and End With the Same Letter
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/substrings-that-begin-and-end-with-the-same-letter/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach1:
    def numberOfSubstrings(self, s: str) -> int:
        n = len(s)
        answer = 0
        prefix_count = [0] * 26

        for i in range(len(s)):
            # Increment the number of times we encountered the current letter so far.
            prefix_count[ord(s[i]) - ord("a")] += 1

            # Current letter can be paired with all the occurrences of it that
            # comes before, including itself, to form a valid substring.
            answer += prefix_count[ord(s[i]) - ord("a")]

        return answer

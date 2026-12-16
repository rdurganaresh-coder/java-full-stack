# Problem: Count Substrings With K-Frequency Characters I
# Approach: [Python] Sliding Window O(n), count all substrings that include valid window
# Source: https://leetcode.com/problems/count-substrings-with-k-frequency-characters-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3325_CountSubstringsWithKFrequencyCharactersI_Approach2:
    def numberOfSubstrings(self, s: str, k: int) -> int:
        """
        When we got to k repeated characters in our window all substrings 
        that include that window will satisfy the constraint, 
        that's len(s) - r number of substrings.
        Start shrinking the window, if the condition still holds, that's a new 
        window for which we need to add all substrings to the result.
        """
        res = 0
        freq = defaultdict(int)

        l = 0
        for r in range(len(s)):
            char = s[r]
            freq[char] += 1

            while freq[char] == k:
                res += len(s) - r
                freq[s[l]] -= 1
                l += 1

        return res

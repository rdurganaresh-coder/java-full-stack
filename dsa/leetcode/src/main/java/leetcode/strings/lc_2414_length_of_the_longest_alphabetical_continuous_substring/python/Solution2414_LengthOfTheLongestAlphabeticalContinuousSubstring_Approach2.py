# Problem: Length of the Longest Alphabetical Continuous Substring
# Approach: O(N) solution _Very Easy Solution _ Beginner Friendly Code!!!
# Source: https://leetcode.com/problems/length-of-the-longest-alphabetical-continuous-substring/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach2:
    def longestContinuousSubstring(self, s: str) -> int:
        count = 1
        long_alpha = 1  
        index = 0

        for i in range(1, len(s)):
            if ord(s[index]) + count == ord(s[i]):
                count += 1
            else:
                long_alpha = max(long_alpha, count)
                index = i
                count = 1

        # if the string was continous so last check for max
        return max(long_alpha, count)

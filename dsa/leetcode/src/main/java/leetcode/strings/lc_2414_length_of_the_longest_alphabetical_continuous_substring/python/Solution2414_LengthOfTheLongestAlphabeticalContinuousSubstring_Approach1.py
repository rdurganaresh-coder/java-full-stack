# Problem: Length of the Longest Alphabetical Continuous Substring
# Approach: O(n) time O(1) space complexity max function
# Source: https://leetcode.com/problems/length-of-the-longest-alphabetical-continuous-substring/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach1:
    def longestContinuousSubstring(self, s: str) -> int:
        length, max_length = 1, 1

        for i in range(len(s) - 1):
            if ord(s[i]) + 1 == ord(s[i + 1]):
                length += 1
            else:
                max_length = max(max_length, length)
                length = 1

        return max(length, max_length)

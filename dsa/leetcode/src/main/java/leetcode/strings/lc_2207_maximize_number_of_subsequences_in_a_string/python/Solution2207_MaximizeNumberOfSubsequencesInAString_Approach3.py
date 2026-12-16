# Problem: Maximize Number of Subsequences in a String
# Approach: Greedy Approach
# Source: https://leetcode.com/problems/maximize-number-of-subsequences-in-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2207_MaximizeNumberOfSubsequencesInAString_Approach3:
    def maximumSubsequenceCount(self, text: str, pattern: str) -> int:
        left_count = 0
        right_count = 0
        for s in text:
            if s == pattern[0]:
                left_count += 1
            elif s == pattern[1]:
                right_count += 1
        if left_count > right_count:
            new_text = text + pattern[1]
        else:
            new_text = pattern[0] + text
        left_count = 0
        count = 0
        print(new_text)
        for s in new_text:
            if s == pattern[1]:

                count += left_count
                print(left_count)
            if s == pattern[0]:
                left_count += 1

        return count

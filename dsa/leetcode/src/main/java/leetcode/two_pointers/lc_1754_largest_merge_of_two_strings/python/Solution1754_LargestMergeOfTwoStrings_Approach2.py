# Problem: Largest Merge Of Two Strings
# Approach: Lexicographically Largest Merge of Two Strings
# Source: https://leetcode.com/problems/largest-merge-of-two-strings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1754_LargestMergeOfTwoStrings_Approach2:
    def largestMerge(self, word1: str, word2: str) -> str:
        result = ""
        point1 = 0
        point2 = 0
        while point1 < len(word1) or point2 < len(word2) :
            if word1[point1:] > word2[point2:] :
                result += word1[point1]
                point1 += 1
            else :
                result += word2[point2]
                point2 += 1
        return result

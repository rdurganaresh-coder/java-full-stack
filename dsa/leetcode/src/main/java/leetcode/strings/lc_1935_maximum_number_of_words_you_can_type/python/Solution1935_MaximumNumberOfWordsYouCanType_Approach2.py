# Problem: Maximum Number of Words You Can Type
# Approach: Maximum Number of Words You Can Type | O(1) Space | HashSet |  Beats 100%
# Source: https://leetcode.com/problems/maximum-number-of-words-you-can-type/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1935_MaximumNumberOfWordsYouCanType_Approach2:
    def canBeTypedWords(self, text: str, broken: str) -> int:
        brokenKeys = set(broken)
        words = text.split(" ")
        count = 0

        for word in words:
            for c in word:
                if c in brokenKeys:
                    count += 1
                    break

        return len(words) - count

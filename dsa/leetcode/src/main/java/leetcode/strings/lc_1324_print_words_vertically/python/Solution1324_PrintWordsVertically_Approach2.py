# Problem: Print Words Vertically
# Approach: problem explanation with detailed solution - [CPP / java / py]
# Source: https://leetcode.com/problems/print-words-vertically/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1324_PrintWordsVertically_Approach2:
    def printVertically(self, s: str) -> List[str]:
        words = s.split()
        max_len = max(len(word) for word in words)
        result = []

        for i in range(max_len):
            vertical = ''
            for word in words:
                if i < len(word):
                    vertical += word[i]
                else:
                    vertical += ' '
            # Trim trailing spaces
            result.append(vertical.rstrip())
        return result

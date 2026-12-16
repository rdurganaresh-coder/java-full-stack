# Problem: Find the Lexicographically Largest String From the Box I
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-the-lexicographically-largest-string-from-the-box-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach1:
    def answerString(self, word: str, numFriends: int) -> str:
        if numFriends == 1:
            return word
        n = len(word)
        res = ""
        for i in range(n):
            res = max(res, word[i : min(i + n - numFriends + 1, n)])
        return res

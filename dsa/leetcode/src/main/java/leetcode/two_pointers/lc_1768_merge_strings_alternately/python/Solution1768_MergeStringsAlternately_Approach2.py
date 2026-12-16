# Problem: Merge Strings Alternately
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/merge-strings-alternately/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1768_MergeStringsAlternately_Approach2(object):
    def mergeAlternately(self, word1, word2):
        result = []
        n = max(len(word1), len(word2))
        for i in range(n):
            if i < len(word1):
                result += word1[i]
            if i < len(word2):
                result += word2[i]

        return "".join(result)

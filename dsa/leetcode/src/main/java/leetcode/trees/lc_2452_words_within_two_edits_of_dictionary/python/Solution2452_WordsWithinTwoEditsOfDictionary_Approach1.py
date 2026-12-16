# Problem: Words Within Two Edits of Dictionary
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/words-within-two-edits-of-dictionary/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2452_WordsWithinTwoEditsOfDictionary_Approach1:
    def twoEditWords(self, queries, dictionary):
        ans = []
        for query in queries:
            for s in dictionary:
                dis = 0
                for i in range(len(query)):
                    if query[i] != s[i]:
                        dis += 1
                if dis <= 2:
                    ans.append(query)
                    break
        return ans

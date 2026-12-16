# Problem: Find Mirror Score of a String
# Approach: Python solution beats 100%😎🤩 easy to understand simple with hashing
# Source: https://leetcode.com/problems/find-mirror-score-of-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3412_FindMirrorScoreOfAString_Approach2:
    def calculateScore(self, s: str) -> int:
        score=0
        dict1={}
        marked=set()

        for i in range(len(s)):
            mirror=chr(122-(ord(s[i])-97))

            if mirror in dict1:

                while dict1[mirror] and dict1[mirror][-1] in marked:
                    dict1[mirror].pop()

                if dict1[mirror]:
                    j = dict1[mirror].pop()  # Get the closest available index
                    score += i - j
                    marked.add(i)
                    marked.add(j)

            if s[i] in dict1:
                dict1[s[i]].append(i)
            else:
                dict1[s[i]]=[i]

        return score

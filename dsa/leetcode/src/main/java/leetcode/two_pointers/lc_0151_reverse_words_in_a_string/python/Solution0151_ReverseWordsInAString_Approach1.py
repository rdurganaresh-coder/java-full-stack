# Problem: Reverse Words in a String
# Approach: 【Video】2 solutions + Bonus - reversed iteration and two pointers
# Source: https://leetcode.com/problems/reverse-words-in-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0151_ReverseWordsInAString_Approach1:
    def reverseWords(self, s: str) -> str:
        words = s.split()
        res = []

        for i in range(len(words) - 1, -1, -1):
            res.append(words[i])
            if i != 0:
                res.append(" ")

        return "".join(res)

# Problem: Reverse Only Letters
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/reverse-only-letters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0917_ReverseOnlyLetters_Approach1(object):
    def reverseOnlyLetters(self, S):
        letters = [c for c in S if c.isalpha()]
        ans = []
        for c in S:
            if c.isalpha():
                ans.append(letters.pop())
            else:
                ans.append(c)
        return "".join(ans)

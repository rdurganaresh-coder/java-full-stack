# Problem: Shortest Uncommon Substring in an Array
# Approach: Python 3   ||  Find the substrings and sort   ||   T/S: 56% / 68%
# Source: https://leetcode.com/problems/shortest-uncommon-substring-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3076_ShortestUncommonSubstringInAnArray:
    def shortestSubstrings(self, arr: List[str]) -> List[str]:

        ans = [''] * len(arr)

        for i, s in enumerate(arr):

            subs = list(set(s[j:k] for j, k in 
                           combinations(range(len(s) + 1), 2)))

            subs.sort(key = lambda x: (len(x), x))

            for sub in subs:
                if all(i == j or sub not in ss for j, ss in enumerate(arr)):
                    ans[i] = sub
                    break

        return ans

# Problem: Permutation Difference between Two Strings
# Approach: O(n) || Hashmap
# Source: https://leetcode.com/problems/permutation-difference-between-two-strings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3146_PermutationDifferenceBetweenTwoStrings:
    def findPermutationDifference(self, s: str, t: str) -> int:
        mp = {}
        for i in range(len(t)):
            mp[t[i]] = i
        res = 0
        for i in range(len(s)):
            res += abs(i - mp[s[i]])
        return res

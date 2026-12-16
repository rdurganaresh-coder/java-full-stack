# Problem: Greatest Common Divisor of Strings
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/greatest-common-divisor-of-strings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1071_GreatestCommonDivisorOfStrings_Approach1:
    def gcdOfStrings(self, str1: str, str2: str) -> str:
        len1, len2 = len(str1), len(str2)

        def valid(k):
            if len1 % k or len2 % k: 
                return False
            n1, n2 = len1 // k, len2 // k
            base = str1[:k]
            return str1 == n1 * base and str2 == n2 * base 

        for i in range(min(len1, len2), 0, -1):
            if valid(i):
                return str1[:i]
        return ""

# Problem: Greatest Common Divisor of Strings
# Approach: 【Video】Euclid's algorithm Solution + Bonus Solution without Euclid's algorithm
# Source: https://leetcode.com/problems/greatest-common-divisor-of-strings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1071_GreatestCommonDivisorOfStrings_Approach3:
    def gcdOfStrings(self, str1: str, str2: str) -> str:

        if str1 + str2 != str2 + str1:
            return ""

        def gcd(len1, len2):
            while len2:
                len1, len2 = len2, len1 % len2
            return len1

        return str1[:gcd(len(str1), len(str2))]

# Problem: Greatest Common Divisor of Strings
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/greatest-common-divisor-of-strings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1071_GreatestCommonDivisorOfStrings_Approach2:
    def gcdOfStrings(self, str1: str, str2: str) -> str:
        # Check if they have non-zero GCD string.
        if str1 + str2 != str2 + str1:
            return ""

        # Get the GCD of the two lengths.
        max_length = gcd(len(str1), len(str2))
        return str1[:max_length]

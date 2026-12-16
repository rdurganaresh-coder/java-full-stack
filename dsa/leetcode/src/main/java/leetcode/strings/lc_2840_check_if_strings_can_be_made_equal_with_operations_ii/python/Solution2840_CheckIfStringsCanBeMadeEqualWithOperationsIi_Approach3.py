# Problem: Check if Strings Can be Made Equal With Operations II
# Approach: Solved using frequency counting without sorting  |video solution available
# Source: https://leetcode.com/problems/check-if-strings-can-be-made-equal-with-operations-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach3:
    def checkStrings(self, s1: str, s2: str) -> bool:
        even = [0] * 26
        odd = [0] * 26

        for i in range(len(s1)):
            if i % 2 == 0:
                even[ord(s1[i]) - ord('a')] += 1
                even[ord(s2[i]) - ord('a')] -= 1
            else:
                odd[ord(s1[i]) - ord('a')] += 1
                odd[ord(s2[i]) - ord('a')] -= 1

        for i in range(26):
            if even[i] != 0 or odd[i] != 0:
                return False

        return True

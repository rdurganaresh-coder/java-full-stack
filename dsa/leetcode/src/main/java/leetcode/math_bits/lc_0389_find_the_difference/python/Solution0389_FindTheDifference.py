# Problem: Find the Difference
# Approach: 【Video】How we think about a solution - Python, JavaScript, Java, C++
# Source: https://leetcode.com/problems/find-the-difference/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0389_FindTheDifference:
    def findTheDifference(self, s: str, t: str) -> str:
        # Initialize a dictionary to store character counts
        count = {}

        # Count characters in string t
        for c in t:
            count[c] = count.get(c, 0) + 1

        # Subtract counts for characters in string s
        for c in s:
            count[c] -= 1
            if count[c] == 0:
                del count[c]

        # The remaining character in the dictionary is the difference
        return list(count.keys())[0]

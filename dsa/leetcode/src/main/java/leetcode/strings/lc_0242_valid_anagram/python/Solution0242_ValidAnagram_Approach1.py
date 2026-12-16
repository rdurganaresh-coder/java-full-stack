# Problem: Valid Anagram
# Approach: 【Video】4 Solutions
# Source: https://leetcode.com/problems/valid-anagram/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0242_ValidAnagram_Approach1:
    def isAnagram(self, s: str, t: str) -> bool:  
        return Counter(s) == Counter(t)

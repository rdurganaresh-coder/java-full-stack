# Problem: Removing Stars From a String
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/removing-stars-from-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# https://leetcode.com/problems/removing-stars-from-a-string/submissions/1011668695/
class Solution2390_RemovingStarsFromAString(object) :
    def removeStars(self, s) :
        res = []
        for c in s :
            if res and c == '*':
                res.pop()
            else:
                res.append(c)
        return ''.join(res)

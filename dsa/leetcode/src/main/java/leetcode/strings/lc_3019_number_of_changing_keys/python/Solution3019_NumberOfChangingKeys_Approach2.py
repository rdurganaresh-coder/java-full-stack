# Problem: Number of Changing Keys
# Approach: VERY beginner friendly solution for beginner friendly question 
# Source: https://leetcode.com/problems/number-of-changing-keys/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3019_NumberOfChangingKeys_Approach2:
    def countKeyChanges(self, s: str) -> int:
        changes=0
        lastused=s[0].lower()
        for i in range(len(s)-1):
                if s[i].lower() != s[i+1].lower():
                    changes+=1
        return changes

# Problem: Count Asterisks
# Approach: Easy approach || Pipe Line solutions with Python || 
# Source: https://leetcode.com/problems/count-asterisks/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2315_CountAsterisks:
    def countAsterisks(self, s: str) -> int:
        count=0
        pip_count=0

        for i in range(len(s)):
            if s[i] =='*' and pip_count%2==0:
                count+=1
            if s[i] =='|':
                pip_count+=1
        return count

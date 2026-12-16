# Problem: Valid Number
# Approach: Simple Number Validation Using "float()" method 😸
# Source: https://leetcode.com/problems/valid-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0065_ValidNumber_Approach2:
    def isNumber(self, s: str) -> bool:
        try:
            return (float(s) or float(s) == 0) and not ('n' in s or 'N' in s)
        except:
            return False

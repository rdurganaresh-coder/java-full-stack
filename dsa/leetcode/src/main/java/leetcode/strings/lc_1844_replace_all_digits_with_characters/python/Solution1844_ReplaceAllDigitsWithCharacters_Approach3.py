# Problem: Replace All Digits with Characters
# Approach: God is Great 553
# Source: https://leetcode.com/problems/replace-all-digits-with-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1844_ReplaceAllDigitsWithCharacters_Approach3:
    def replaceDigits(self, s: str) -> str:
        l = ""
        val = 0
        for i in s:
            if i.isalpha():
                l += i
                val = ord(i)
            else:
                l += str(chr(val+int(i)))
        return l

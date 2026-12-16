# Problem: Replace All Digits with Characters
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/replace-all-digits-with-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1844_ReplaceAllDigitsWithCharacters_Approach1:
    def replaceDigits(self, s: str) -> str:
        n = len(s)
        arr = list(s)
        for i in range(1, n, 2):
            arr[i] = chr(ord(arr[i - 1]) + int(arr[i]))
        return "".join(arr)

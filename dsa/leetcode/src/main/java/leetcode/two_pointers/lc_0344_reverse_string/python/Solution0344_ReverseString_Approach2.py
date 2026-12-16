# Problem: Reverse String
# Approach: 🔍 Clear & Simple | 🚀 Beginner-Friendly | ⚡ 100% Efficient | 🧠 Easily Explained
# Source: https://leetcode.com/problems/reverse-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0344_ReverseString_Approach2:
    def reverseString(self, s: List[str]) -> None:
        left = 0
        right = len(s) - 1

        while left < right:
            s[left], s[right] = s[right], s[left]
            left += 1
            right -= 1

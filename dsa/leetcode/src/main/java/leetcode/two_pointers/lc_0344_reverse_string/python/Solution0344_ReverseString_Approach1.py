# Problem: Reverse String
# Approach: 🚀 Best Optimal Solution | O(n) | Java | C++ | Python | JavaScript.
# Source: https://leetcode.com/problems/reverse-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0344_ReverseString_Approach1:
    def reverseString(self, s):

        start = 0
        end = len(s) - 1

        while start <= end:

            s[start], s[end] = s[end], s[start]

            start += 1
            end -= 1

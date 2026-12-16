# Problem: To Lower Case
# Approach: 🚀Best Optimal Solution | Easy Solution | Java | C++ | Python | JavaScript
# Source: https://leetcode.com/problems/to-lower-case/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0709_ToLowerCase:
    def toLowerCase(self, s: str) -> str:

        result = ""

        for ch in s:

            if 65 <= ord(ch) <= 90:
                result += chr(ord(ch) + 32)
            else:
                result += ch

        return result

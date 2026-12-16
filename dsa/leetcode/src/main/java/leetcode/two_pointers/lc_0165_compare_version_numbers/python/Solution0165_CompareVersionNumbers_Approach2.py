# Problem: Compare Version Numbers
# Approach: 🔥Super Easy Beats 100% | ✅Beginner clean code | JAVA,C++,PYTHON
# Source: https://leetcode.com/problems/compare-version-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0165_CompareVersionNumbers_Approach2:
    def compareVersion(self, version1: str, version2: str) -> int:
        v1 = list(map(int, version1.split('.')))
        v2 = list(map(int, version2.split('.')))
        n = max(len(v1), len(v2))

        for i in range(n):
            num1 = v1[i] if i < len(v1) else 0
            num2 = v2[i] if i < len(v2) else 0
            if num1 < num2:
                return -1
            if num1 > num2:
                return 1
        return 0

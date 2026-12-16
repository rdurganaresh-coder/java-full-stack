# Problem: Maximum Number of Balloons
# Approach: 3 Approaches (Brute force→ Better → Optimal) | Optimized Time & Space Solutions
# Source: https://leetcode.com/problems/maximum-number-of-balloons/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1189_MaximumNumberOfBalloons_Approach2:
    def maxNumberOfBalloons(self, text):
        text = list(text)
        ans = 0

        while True:
            word = list("balloon")

            for c in word:
                found = False

                for i in range(len(text)):
                    if text[i] == c:
                        text[i] = '#'
                        found = True
                        break

                if not found:
                    return ans

            ans += 1

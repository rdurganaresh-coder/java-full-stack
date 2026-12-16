# Problem: Maximum Elegance of a K-Length Subsequence
# Approach: 100% Beats | (C, C++, Python, Java, JS, Go, Swift, PHP) | Easy Sorting
# Source: https://leetcode.com/problems/maximum-elegance-of-a-k-length-subsequence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2813_MaximumEleganceOfAKLengthSubsequence(object):
    def findMaximumElegance(self, items, k):
        items.sort(key=lambda x: x[0], reverse=True)

        total_profit = 0
        seen = set()
        duplicate_profits = []
        max_elegance = 0

        for i, (profit, category) in enumerate(items):
            if i < k:
                total_profit += profit
                if category in seen:
                    duplicate_profits.append(profit)
                else:
                    seen.add(category)
            elif category not in seen and duplicate_profits:
                seen.add(category)
                total_profit += profit - duplicate_profits.pop()

            max_elegance = max(max_elegance, total_profit + len(seen) ** 2)

        return max_elegance

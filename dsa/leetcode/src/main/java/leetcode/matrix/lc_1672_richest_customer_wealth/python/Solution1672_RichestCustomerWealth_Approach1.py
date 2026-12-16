# Problem: Richest Customer Wealth
# Approach: Clean & Simple ✅ | Easy Explanation 🧠 | Beats 100% 🔥 | Efficient ⚡
# Source: https://leetcode.com/problems/richest-customer-wealth/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1672_RichestCustomerWealth_Approach1(object):
    def maximumWealth(self, accounts):
        rich = 0
        for i in accounts:
            rich = max(rich, sum(i))
        return rich

# Problem: Richest Customer Wealth
# Approach: [Java / Python / C++ / C / JavaScript / C#] 100% easy to understand 
# Source: https://leetcode.com/problems/richest-customer-wealth/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1672_RichestCustomerWealth_Approach2:
    def maximumWealth(self, accounts: list[list[int]]) -> int:
        max_wealth = 0
        for customer in accounts:
            max_wealth = max(max_wealth, sum(customer))
        return max_wealth

# Problem: Form Largest Integer With Digits That Add up to Target
# Approach: Backtrack exhaustive beats 12% in Python
# Source: https://leetcode.com/problems/form-largest-integer-with-digits-that-add-up-to-target/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach3:
    def largestNumber(self, cost: List[int], target: int) -> str:
        # largest number of digits to be put
        minCostDigit, minCost = min(reversed(list(enumerate(cost))), key=operator.itemgetter(1))
        # print(minCostDigit, minCost)
        # From largest digit, try to fit it in to the bucket until the target number is matched / exceeded. 
        for m in range(math.floor(target / minCost), 0, -1):
            # when curDigits == m, all minCost digits are replaced and should stop
            # print(m)
            digits = self.dfs(cost, target - m * minCost, minCost, len(cost) - 1, m, minCostDigit + 1)
            if digits:
                return ''.join(str(x) for x in sorted(digits, reverse=True))
        return '0'


    def dfs(self, cost, leftover, minCost, cur, curNumDigits, minCostDigit): # return a list of numbers selected
        if cur < 0 or curNumDigits <= 0:
            return []

        if cost[cur] - minCost > leftover:
            return self.dfs(cost, leftover, minCost, cur - 1, curNumDigits, minCostDigit)

        # print(leftover, minCost, cur, curNumDigits)
        num = math.floor(leftover / (cost[cur] - minCost)) if cost[cur] != minCost else curNumDigits
        if num <= curNumDigits and leftover == num * (cost[cur] - minCost):
            return [cur + 1] * num + [minCostDigit] * (curNumDigits - num) 
        for i in range(num, -1, -1):
            result = self.dfs(cost, leftover - i * (cost[cur] - minCost), minCost, cur - 1, curNumDigits - i, minCostDigit)
            if result:
                return i * [cur + 1] + result

# Problem: Find Good Days to Rob the Bank
# Approach: Increasing & decreasing sub array problem
# Source: https://leetcode.com/problems/find-good-days-to-rob-the-bank/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2100_FindGoodDaysToRobTheBank_Approach3:
    def goodDaysToRobBank(self, security: List[int], time: int) -> List[int]:
        # before: time days non increasing (sub array)
        # after: time days non decreasing
        # the local min for time days
        # l = 2 * (time + 1)
        # 2 sub (len time) and find the intersection?
        # b: [5,3]: 1, [3,3]: 2, [3,3]: 3  [before array: cand]
        # a: 1 : [3,3], 2: [3,3], 3: [3,5], 4: [5,6]
        time += 1
        # 1. find before candidate
        cand_before_i = set()
        non_inc_stack = [] # len is time
        for i, n in enumerate(security):

            if non_inc_stack and non_inc_stack[-1] < n:
                non_inc_stack = []
            non_inc_stack.append(n)
            if len(non_inc_stack) >= time:
                cand_before_i.add(i)
            if len(non_inc_stack) > time:
                non_inc_stack.pop(0)
        # 2. find after candidate
        cand_after_i = set()
        non_dec_stack = []

        for i, n in enumerate(security):
            if non_dec_stack and non_dec_stack[-1][0] > n:
                non_dec_stack = []
            non_dec_stack.append((n,i))
            if len(non_dec_stack) >= time:
                _, j = non_dec_stack.pop(0)
                cand_after_i.add(j)
        # print(cand_after_i, cand_before_i)
        return list(cand_after_i.intersection(cand_before_i))

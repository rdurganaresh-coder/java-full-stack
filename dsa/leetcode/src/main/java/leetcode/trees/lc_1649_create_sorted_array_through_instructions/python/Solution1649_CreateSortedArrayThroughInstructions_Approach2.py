# Problem: Create Sorted Array through Instructions
# Approach: Simple Python Solution: O(nlogn)
# Source: https://leetcode.com/problems/create-sorted-array-through-instructions/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Fenwick:
    def __init__(self, size):
        self.tree = [0] * (size + 1)

    def update(self, index):
        while index < len(self.tree):
            self.tree[index] += 1
            index += index & -index   

    def prefix(self, index):
        total = 0
        while index > 0:
            total += self.tree[index]
            index -= index & -index
        return total    

    def range_sum(self, left , right):
        # if left == right:
        #     return 0
        return self.prefix(right) - self.prefix(left)         

class Solution1649_CreateSortedArrayThroughInstructions_Approach2:
    def createSortedArray(self, instructions: List[int]) -> int:
        values = sorted(set(instructions))
        ranks = {val: i + 1 for i, val in enumerate(values)}
        fenwick = Fenwick(len(values))
        total_cost = 0
        val_len = len(values)

        for num in instructions:
            index = ranks[num]
            lower_cost = fenwick.prefix(index - 1)
            upper_cost = fenwick.range_sum(index, val_len)
            total_cost += min(lower_cost, upper_cost)
            fenwick.update(index)
            # print(f" lower cost {lower_cost} , upper_cost : {upper_cost}, fenwick : { fenwick} , total_cost {total_cost}")

        return total_cost % (10**9 + 7)

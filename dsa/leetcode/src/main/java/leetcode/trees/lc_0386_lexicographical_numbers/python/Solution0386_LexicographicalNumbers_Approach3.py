# Problem: Lexicographical Numbers
# Approach: From Brute to DFS then to Iterative || Recursion Tree Diagram || Easiest Explanation You will find
# Source: https://leetcode.com/problems/lexicographical-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0386_LexicographicalNumbers_Approach3:
    def lexicalOrder(self, n: int) -> list[int]:
        self.ans = []

        def solve(i):
            # base conditon - where recursion gets over
            if i > n:
                return

            cur = i  # 1 
            self.ans.append(cur)
            for i in range(10):
                tmp = str(cur) + str(i)  # 1 0 
                solve(int(tmp))

                # int tmp = cur*10 +  i;
                # solve(tmp,n);

        for i in range(1, 10):
            solve(i)

        return self.ans

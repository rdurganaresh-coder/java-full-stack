# Problem: Find the Minimum Number of Fibonacci Numbers Whose Sum Is K
# Approach: python3
# Source: https://leetcode.com/problems/find-the-minimum-number-of-fibonacci-numbers-whose-sum-is-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK:
    def findMinFibonacciNumbers(self, k: int) -> int:
        if k<2:
            return k
        fib = [1,1]
        while fib[-1]<k:
            fib.append(fib[-1]+fib[-2])
        i=len(fib)-1
        count=0
        while k>0:
            if fib[i]<=k:
                k-=fib[i]
                count+=1
            else:
                i-=1
        return count

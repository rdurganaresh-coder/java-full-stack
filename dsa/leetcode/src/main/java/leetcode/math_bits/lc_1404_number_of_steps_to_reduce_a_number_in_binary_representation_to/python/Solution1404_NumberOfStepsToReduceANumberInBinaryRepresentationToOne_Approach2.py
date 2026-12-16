# Problem: Number of Steps to Reduce a Number in Binary Representation to One
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/number-of-steps-to-reduce-a-number-in-binary-representation-to-one/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach2:
    def numSteps(self, s: str) -> int:
        N = len(s)

        operations = 0
        carry = 0
        for i in range(N - 1, 0, -1):
            digit = int(s[i]) + carry
            if digit % 2 == 1:
                operations += 2
                carry = 1
            else:
                operations += 1

        return operations + carry

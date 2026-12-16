# Problem: Number of Steps to Reduce a Number in Binary Representation to One
# Approach: 🔥 Naruto Beats 100% | See It In Action Video 🔥
# Source: https://leetcode.com/problems/number-of-steps-to-reduce-a-number-in-binary-representation-to-one/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach3:
    def numSteps(self, s: str) -> int:
        num = int(s, 2)
        steps = 0

        while num != 1:
            if num % 2 == 0:
                num //= 2
            else:
                num += 1
            steps += 1

        return steps

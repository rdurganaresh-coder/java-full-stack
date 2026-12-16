# Problem: Self Dividing Numbers
# Approach: Best Optimal Solution | Full Explanation | Java | C++ | Python | JS
# Source: https://leetcode.com/problems/self-dividing-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0728_SelfDividingNumbers_Approach2:
    def selfDividingNumbers(self, left, right):

        result = []

        for num in range(left, right + 1):
            if self.isDivisible(num):
                result.append(num)

        return result


    def isDivisible(self, num):

        temp = num

        while temp > 0:

            rem = temp % 10

            if rem == 0 or num % rem != 0:
                return False

            temp //= 10

        return True

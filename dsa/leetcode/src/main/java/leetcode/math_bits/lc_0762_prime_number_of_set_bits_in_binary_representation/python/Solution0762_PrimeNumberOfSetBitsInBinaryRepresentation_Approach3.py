# Problem: Prime Number of Set Bits in Binary Representation
# Approach: Iterative Solution | Beginner Friendly | 100% beat
# Source: https://leetcode.com/problems/prime-number-of-set-bits-in-binary-representation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach3:   
    def countSetBits(self, n):
        count = 0
        while n > 0:
            rem = n % 2
            count += rem
            n //= 2
        return count

    def isPrime(self, n):
        if n <= 1:
            return False
        i = 2
        while i * i <= n:
            if n % i == 0:
                return False
            i += 1

        return True

    def countPrimeSetBits(self, left: int, right: int) -> int:
        count = 0
        for i in range(left, right + 1):
            num = self.countSetBits(i)
            if self.isPrime(num):
                count += 1

        return count

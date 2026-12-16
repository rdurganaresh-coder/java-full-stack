# Problem: Prime Palindrome
# Approach: easy python solution
# Source: https://leetcode.com/problems/prime-palindrome/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0866_PrimePalindrome_Approach1:
    def primePalindrome(self, n: int) -> int:

        def is_palindrome(x):
            return str(x) == str(x)[::-1]

        def is_prime(x):
            if x < 2:
                return False
            for i in range(2, int(x ** 0.5) + 1):
                if x % i == 0:
                    return False
            return True

        while True:
            if is_palindrome(n) and is_prime(n):
                return n
            n += 1
            if 10**7 < n < 10**8:
                n = 10**8

# Problem: Additive Number
# Approach: Quadratic solution with constant memory
# Source: https://leetcode.com/problems/additive-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


"""
Given a string S of length n.

Find two initial integers a0 = S[0 ... i], and a1 = S[i+1 ... j] (inclusive)
where 0 <= i < j < n-1

and we can split the string S[j+1 ... n-1]

into strings a2, a3, ... , ak

where each ai = a(i-1) + a(i-2)

Now the only challenge is finding a0, and a1.
Numbers in the additive sequence cannot have leading zeros, so sequence 1, 2, 03 or 1, 02, 3 is invalid.
"""


class Solution0306_AdditiveNumber_Approach2:
    def isAdditiveNumber(self, num: str) -> bool:


        #Check if num is a valid additive subsequence with a0, and a1 as the initital numbers
        def check(a0, a1, num):
            i = 0
            #Similar to fibonnaci sequence
            while i < len(num):
                a0 = int(a0)
                a1 = int(a1)

                res = str(a0 + a1)
                j = 0

                while i < len(num) and j < len(res) and res[j] == num[i]:
                    j, i = j+1, i+1
                if j < len(res):
                    return False
                #Update the two numbers
                a0, a1 = a1, res

            return True

        #Helper function, checks if a number is invalid (starts with a leading 0 and other digits)

        def invalid(x):
            return x[0] == '0' and len(x) > 1


        n = len(num)


        #Try each possible pair of initial numbers.
        for j in range(1, n-1):
            for i in range(0, j):
                a0 = num[:i+1]
                a1 = num[i+1:j+1]

                if invalid(a0) or invalid(a1):
                    continue

                if check(a0,a1,num[j+1:]): return True

        return False

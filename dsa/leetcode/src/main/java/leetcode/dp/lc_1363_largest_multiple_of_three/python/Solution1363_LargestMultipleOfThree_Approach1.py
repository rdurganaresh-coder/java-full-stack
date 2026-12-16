# Problem: Largest Multiple of Three
# Approach: Think About the Sum, Not the Number | O(n) Greedy
# Source: https://leetcode.com/problems/largest-multiple-of-three/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1363_LargestMultipleOfThree_Approach1:
    def largestMultipleOfThree(self, digits: List[int]) -> str:
        def remove_digit(arr,n):
            removed = 0
            for i in arr:
                while count[i] > 0 and removed < n:
                    count[i] -= 1
                    removed += 1
            return removed == n

        count = [0] * 10
        total = 0
        for i in digits:
            count[i] += 1
            total += i

        remainder = total % 3

        if remainder == 1:
            if not remove_digit([1,4,7],1):
                remove_digit([2,5,8],2)
        elif remainder == 2:
            if not remove_digit([2,5,8],1):
                remove_digit([1,4,7],2)
        res = []
        for i in range(9,-1,-1):
            res.append(str(i)*count[i])
        final = "".join(res)
        if final == "":
            return ""
        elif final[0] == "0":
            return "0"
        else:
            return final

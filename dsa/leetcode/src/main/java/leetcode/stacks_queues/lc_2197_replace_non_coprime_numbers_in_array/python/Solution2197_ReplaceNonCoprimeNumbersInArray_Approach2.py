# Problem: Replace Non-Coprime Numbers in Array
# Approach: 💥 Beats 94% | ✅ Simple Explanation | 👶 Beginner-Friendly | ⚡ Efficient
# Source: https://leetcode.com/problems/replace-non-coprime-numbers-in-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from math import gcd

class Solution2197_ReplaceNonCoprimeNumbersInArray_Approach2:
    def replaceNonCoprimes(self, nums: List[int]) -> List[int]:
        stack = []

        for num in nums:
            while stack:
                g = gcd(stack[-1], num)
                if g == 1:
                    break
                num = (stack.pop() * num) // g
            stack.append(num)

        return stack

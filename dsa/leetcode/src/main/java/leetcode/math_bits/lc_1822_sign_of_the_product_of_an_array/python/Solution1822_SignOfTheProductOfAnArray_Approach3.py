# Problem: Sign of the Product of an Array
# Approach: 😼 An Introduction to XOR (Bit Manipulation): Important Concept Beginner Friendly
# Source: https://leetcode.com/problems/sign-of-the-product-of-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1822_SignOfTheProductOfAnArray_Approach3:
    def arraySign(self, nums):
        neg = 0
        for c in nums:
            if c == 0:
                return 0
            if c < 0:
                neg += 1
        return 1 if neg % 2 == 0 else -1

# Problem: XOR Operation in an Array
# Approach: 🧼 Simple & Clean Solution | 📘 Easy Explanation | ⚡ Efficient & Straightforward | 🥇 Beats 100%
# Source: https://leetcode.com/problems/xor-operation-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1486_XorOperationInAnArray(object):
    def xorOperation(self, n, start):
        nums = [0] * n
        for i in range(n):
            nums[i] = start+2*i

        count = nums[0]
        for j in range (1,n):
            count ^= nums[j]
        return count

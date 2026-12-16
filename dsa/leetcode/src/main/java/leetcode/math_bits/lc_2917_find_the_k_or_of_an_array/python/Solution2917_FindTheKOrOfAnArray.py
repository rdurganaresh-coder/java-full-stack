# Problem: Find the K-or of an Array
# Approach: [Python3] Bit manipulation with explanation
# Source: https://leetcode.com/problems/find-the-k-or-of-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2917_FindTheKOrOfAnArray:
    def findKOr(self, nums: List[int], k: int) -> int:
        ans = 0

        for i in range(32):
            count = 0

            for num in nums:
                if 2 ** i & num == 2 ** i:
                    count += 1

            if count >= k:
                ans |= 2 ** i

        return ans

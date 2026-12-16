# Problem: Binary Prefix Divisible By 5
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/binary-prefix-divisible-by-5/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1018_BinaryPrefixDivisibleBy5_Approach1:
    def prefixesDivBy5(self, nums: List[int]) -> List[bool]:
        answer = list()
        prefix = 0
        for num in nums:
            prefix = ((prefix << 1) + num) % 5
            answer.append(prefix == 0)
        return answer

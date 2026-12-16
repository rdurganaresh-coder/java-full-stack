# Problem: Number of Different Integers in a String
# Approach: [Python3] Short and easy to understand
# Source: https://leetcode.com/problems/number-of-different-integers-in-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1805_NumberOfDifferentIntegersInAString_Approach1:
    def numDifferentIntegers(self, word: str) -> int:
        word = re.findall('(\d+)', word)
        nums = [int(i) for i in word]

        return len(set(nums))

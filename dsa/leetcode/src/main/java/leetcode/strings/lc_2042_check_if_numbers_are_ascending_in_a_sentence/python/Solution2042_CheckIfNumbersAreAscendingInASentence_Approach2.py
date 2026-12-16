# Problem: Check if Numbers Are Ascending in a Sentence
# Approach: [Python3] Easy solution (regex)
# Source: https://leetcode.com/problems/check-if-numbers-are-ascending-in-a-sentence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2042_CheckIfNumbersAreAscendingInASentence_Approach2:
    def areNumbersAscending(self, s: str) -> bool:
        nums = re.findall('\d+', s)
        nums = [int(num) for num in nums]

        return nums == sorted(set(nums))

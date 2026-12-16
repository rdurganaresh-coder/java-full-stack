# Problem: Frequency of the Most Frequent Element
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/frequency-of-the-most-frequent-element/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1838_FrequencyOfTheMostFrequentElement_Approach2:
    def maxFrequency(self, nums: List[int], k: int) -> int:
        nums.sort()
        left = 0
        curr = 0

        for right in range(len(nums)):
            target = nums[right]
            curr += target

            if (right - left + 1) * target - curr > k:
                curr -= nums[left]
                left += 1

        return len(nums) - left

# Problem: Increasing Triplet Subsequence
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/increasing-triplet-subsequence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0334_IncreasingTripletSubsequence_Approach2:
    def increasingTriplet(self, nums: List[int]) -> bool:
        first = float('inf')  # Initialize first to positive infinity
        second = float('inf')  # Initialize second to positive infinity
        
        for num in nums:
            if num <= first:
                first = num  # Update first if num is smaller or equal
            elif num <= second:
                second = num  # Update second if num is smaller or equal
            else:
                return True  # We found a triplet: first < second < num
        
        return False  # No triplet exists

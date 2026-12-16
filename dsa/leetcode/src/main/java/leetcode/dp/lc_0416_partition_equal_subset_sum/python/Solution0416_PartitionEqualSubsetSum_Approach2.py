# Problem: Partition Equal Subset Sum
# Approach: [Python] DP & DFS Solutions - Easy-to-understand with Explanation
# Source: https://leetcode.com/problems/partition-equal-subset-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0416_PartitionEqualSubsetSum_Approach2:
    def canPartition(self, nums: List[int]) -> bool:
	    if sum(nums) % 2:
		    return False
		# main logic here

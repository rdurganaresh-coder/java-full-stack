# Problem: Minimum Operations to Make a Subsequence
# Approach: This example clears it | O(n log n) time and O(n) space
# Source: https://leetcode.com/problems/minimum-operations-to-make-a-subsequence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1713_MinimumOperationsToMakeASubsequence_Approach1:
    def minOperations(self, target: list[int], arr: list[int]) -> int:

        def lis(nums):
            # finds the longest common subsequence in an array
            subsequence = []
            for i in range(len(nums)):
                # X is the smallest number where nums[i] <= X
                X_idx = bisect_left(subsequence, nums[i])
                if X_idx == len(subsequence):
                    subsequence.append(nums[i])
                else:
                    subsequence[X_idx] = nums[i]
            return len(subsequence)


        target_idx_mapping = dict( [x,i] for i,x in enumerate(target) )

        indices_target_in_arr = [
            # index of arr[i] in target
            target_idx_mapping[x] for x in arr if x in target_idx_mapping
        ]

        longest_common_subsequence_len = lis(indices_target_in_arr)

        # number of deletions required = len(target) - common elements
        return len(target) - longest_common_subsequence_len

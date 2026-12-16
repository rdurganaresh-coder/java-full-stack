# Problem: 3Sum With Multiplicity
# Approach: Easy to understand soln | O(n^2) || JAVA || PYTHON3 || C++ || JAVASCRIPT
# Source: https://leetcode.com/problems/3sum-with-multiplicity/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0923_Problem3sumWithMultiplicity_Approach3:
    def threeSumMulti(self, nums: list[int], target: int) -> int:
        nums.sort()
        n = len(nums)
        count = 0
        MOD = 1_000_000_007

        for i in range(n - 2):
            j = i + 1
            k = n - 1
            req_sum = target - nums[i]

            while j < k:
                current_sum = nums[j] + nums[k]
                if current_sum == req_sum:
                    # Case 1: nums[j] and nums[k] are different
                    if nums[j] != nums[k]:
                        j_count = 1
                        k_count = 1
                        # Count occurrences of nums[j]
                        while j + 1 < k and nums[j] == nums[j+1]:
                            j_count += 1
                            j += 1
                        # Count occurrences of nums[k]
                        while k - 1 > j and nums[k] == nums[k-1]:
                            k_count += 1
                            k -= 1

                        count += (j_count * k_count)
                        j += 1 # Move j to find new distinct number
                        k -= 1 # Move k to find new distinct number
                    # Case 2: nums[j] and nums[k] are the same
                    else: # nums[j] == nums[k]
                        # All elements from j to k are identical
                        length = k - j + 1
                        # Choose 2 elements from 'length' identical elements
                        count += (length * (length - 1)) // 2
                        break # All valid pairs for current i are found
                elif current_sum < req_sum:
                    j += 1
                else: # current_sum > req_sum
                    k -= 1

        return int(count % MOD)

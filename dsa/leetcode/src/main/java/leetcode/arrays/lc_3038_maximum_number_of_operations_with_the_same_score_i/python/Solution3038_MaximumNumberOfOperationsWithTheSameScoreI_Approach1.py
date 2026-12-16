# Problem: Maximum Number of Operations With the Same Score I
# Approach: 3038. Maximum Number of Operations With..., Time complexity: O(N), Space complexity: O(1)
# Source: https://leetcode.com/problems/maximum-number-of-operations-with-the-same-score-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque

class Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach1:
    def maxOperations(self, nums):
        nums_queue = deque(nums)

        ret_val = 0

        prev_score = None
        while (len(nums_queue) >= 2):
            num_1 = nums_queue.popleft()
            num_2 = nums_queue.popleft()
            score = num_1 + num_2
            if (prev_score is not None and score != prev_score):
                break

            ret_val += 1
            prev_score = score

        return ret_val

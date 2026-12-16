# Problem: Find Latest Group of Size M
# Approach: 🔥Easy VISUALIZATION for Beginners 🔥Comment🔥Binary Search🔥
# Source: https://leetcode.com/problems/find-latest-group-of-size-m/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1562_FindLatestGroupOfSizeM:
    def findLatestStep(self, arr: List[int], m: int) -> int:
        n = len(arr)
        ans = -1

        # Lists to keep track of lengths of segments ending at each position and counts of these lengths
        len_at_index = [0] * (n + 2)
        count_len = [0] * (n + 2)

        for i in range(n):
            left_len = len_at_index[arr[i] - 1]  # Length of segment ending just before arr[i]
            right_len = len_at_index[arr[i] + 1]  # Length of segment starting just after arr[i]

            new_len = left_len + right_len + 1  # New length of the segment that includes arr[i]

            # Update the lengths at arr[i], arr[i] - left_len, and arr[i] + right_len
            len_at_index[arr[i]] = new_len
            len_at_index[arr[i] - left_len] = new_len
            len_at_index[arr[i] + right_len] = new_len

            # Update count_len list to reflect the change in segment lengths
            count_len[left_len] -= 1
            count_len[right_len] -= 1
            count_len[new_len] += 1

            # Check if there is any segment of length m after this step
            if count_len[m] > 0:
                ans = i + 1  # Update ans to the current step (1-based index)

        return ans

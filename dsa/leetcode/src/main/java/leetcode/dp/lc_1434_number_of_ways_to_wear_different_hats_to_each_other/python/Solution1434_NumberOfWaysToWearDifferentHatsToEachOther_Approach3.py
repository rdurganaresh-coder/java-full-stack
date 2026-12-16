# Problem: Number of Ways to Wear Different Hats to Each Other
# Approach: Number of Ways to Wear Different Hats to Each Other-Bitmask DP & Combinatorial Assignment Optimized.
# Source: https://leetcode.com/problems/number-of-ways-to-wear-different-hats-to-each-other/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import numpy as np

class Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach3:
    def numberWays(self, hats: List[List[int]]) -> int:
        n = len(hats)
        MOD = 10**9 + 7

        # 1. Map Hats to People
        hat_to_people = [[] for _ in range(41)]
        for i, h_list in enumerate(hats):
            for h in h_list:
                hat_to_people[h].append(i)

        # 2. Initialize the State Field (Uint64 for speed and overflow safety)
        dp = np.zeros(1 << n, dtype=np.uint64)
        dp[0] = 1

        # 3. The Tensor-Shift Propagation
        for h in range(1, 41):
            people_who_like_h = hat_to_people[h]
            if not people_who_like_h:
                continue

            # We must work on a copy to ensure 'one hat per person' in this step
            # This is the "Temporal Slice" of our state space
            new_updates = np.zeros_like(dp)

            for person_id in people_who_like_h:
                person_bit = 1 << person_id

                # VECTORIZED MASKING: 
                # Find all states where this person IS NOT yet wearing a hat
                # (~arange & person_bit) would be slow, so we use a slice or a boolean mask
                mask = (np.arange(1 << n) & person_bit) == 0

                # SHIFTED ADDITION:
                # All valid states 'mask' transition to 'mask | person_bit'
                # This is a bulk update of the entire field
                indices_to_update = np.where(mask)[0]
                target_indices = indices_to_update | person_bit

                new_updates[target_indices] += dp[indices_to_update]

            # Merge the updates back into the main field
            dp = (dp + new_updates) % MOD

        return int(dp[(1 << n) - 1])

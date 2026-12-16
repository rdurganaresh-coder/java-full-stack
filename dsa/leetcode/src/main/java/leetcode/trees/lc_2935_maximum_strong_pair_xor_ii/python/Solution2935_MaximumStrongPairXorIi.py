# Problem: Maximum Strong Pair XOR II
# Approach: 🚀 Memory-Optimal Spectral Masking: Bypassing the Persistent Trie
# Source: https://leetcode.com/problems/maximum-strong-pair-xor-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter

class Solution2935_MaximumStrongPairXorIi:
    def maximumStrongPairXor(self, nums: List[int]) -> int:
        # 1. Sort the Signal
        # Sorting allows us to maintain the y <= 2x condition via a sliding window
        nums.sort()
        n = len(nums)

        max_xor = 0
        left = 0

        # 2. Spectral Scan from MSB to LSB
        for i in range(20, -1, -1):
            # Hypothesis: Can we achieve a '1' at this bit level?
            new_max = max_xor | (1 << i)
            mask = ~((1 << i) - 1) # Bandpass filter for bits >= i

            # 3. Sliding Window Resonance
            # We check each window [left, right] to see if it supports new_max
            prefixes = Counter()
            temp_left = 0
            found = False

            # To optimize, we can use the 'XOR Identity' within the window
            # But for the Hard version, we iterate and check prefixes
            for right in range(n):
                # Add the new 'y' signal to the window
                p_right = nums[right] & mask
                prefixes[p_right] += 1

                # Shrink window from the left to maintain y <= 2x
                while nums[left] * 2 < nums[right]:
                    p_left = nums[left] & mask
                    prefixes[p_left] -= 1
                    if prefixes[p_left] == 0:
                        del prefixes[p_left]
                    left += 1

                # Resonance Check: Does any p satisfy (p ^ new_max) in window?
                if (p_right ^ new_max) in prefixes:
                    found = True
                    # Note: We can't break here because we need to finish the sweep
                    # for the next bit, but we can flag success for this bit level

            if found:
                max_xor = new_max

            # Reset left for the next lower-frequency bit scan
            left = 0

        return max_xor

# Problem: Sum of Beauty of All Substrings
# Approach: Beats 99.82%| With Ai generated variable name and comments| Easy to understand Approach with example
# Source: https://leetcode.com/problems/sum-of-beauty-of-all-substrings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1781_SumOfBeautyOfAllSubstrings_Approach3:
    def beautySum(self, s: str) -> int:
        if len(s) < 3:
            return 0  # A substring of length < 3 has no "beauty" as per the problem definition

        total_beauty = 0
        n = len(s)

        # Loop through all possible substrings starting at index 'start'
        for start in range(n - 2):
            freq_map = {}            # Character frequency map
            max_freq = 0             # Track max frequency in current substring
            min_freq_map = {}        # Track characters with current min frequency
            current_min_freq = 1     # Start with 1 as initial frequency

            for end in range(start, n):
                char = s[end]

                # Update frequency map
                if char in freq_map:
                    freq_map[char] += 1

                    # If this character was among those with min frequency, remove it
                    if char in min_freq_map:
                        min_freq_map.pop(char)

                    # If no characters remain with previous min frequency,
                    # recalculate min frequency and update map
                    if len(min_freq_map) == 0:
                        current_min_freq = freq_map[char]
                        for c in freq_map:
                            if freq_map[c] == current_min_freq:
                                min_freq_map[c] = current_min_freq
                else:
                    # First occurrence of character
                    freq_map[char] = 1

                    # If min frequency is 1, just add to map
                    if current_min_freq == 1:
                        min_freq_map[char] = 1
                    else:
                        # Reset min frequency to 1
                        current_min_freq = 1
                        min_freq_map = {char: 1}

                # Update max frequency seen so far
                if freq_map[char] > max_freq:
                    max_freq = freq_map[char]

                # Only add to beauty if there’s more than one distinct frequency
                if max_freq - current_min_freq > 0:
                    total_beauty += max_freq - current_min_freq

        return total_beauty

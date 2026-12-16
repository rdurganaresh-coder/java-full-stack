# Problem: Minimum Deletions to Make String K-Special
# Approach: 🚀 Easy Explanation | Python | Java | C++ | Javascript 
# Source: https://leetcode.com/problems/minimum-deletions-to-make-string-k-special/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach3:
    def minimumDeletions(self, word: str, k: int) -> int:
        # Count frequency
        char_freq = Counter(word)

        # Sort the frequencies
        freq_list = sorted(char_freq.values())
        total_chars = len(freq_list)
        min_deletions = float('inf')

        # Try each frequency as the base
        for i in range(total_chars):
            base_freq = freq_list[i]
            deletions = 0

            # Delete all characters with frequency < base
            for j in range(i):
                deletions += freq_list[j]

            # Delete excess characters where freq > base + k
            for j in range(i+1, total_chars):
                if freq_list[j] > base_freq + k:
                    deletions += freq_list[j] - (base_freq + k)

            min_deletions = min(min_deletions, deletions)

        return min_deletions

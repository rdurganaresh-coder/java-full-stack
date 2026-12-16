# Problem: Substring XOR Queries
# Approach: The Algebraic Re-framing: Fixed-Target Signal Search
# Source: https://leetcode.com/problems/substring-xor-queries/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2564_SubstringXorQueries_Approach1:
    def substringXorQueries(self, s: str, queries: List[List[int]]) -> List[List[int]]:
        # Map to store the best [left, right] for each decimal value
        # This is our "Algebraic Look-up Table"
        signal_map = {}
        n = len(s)

        # We only need to check windows up to 30 bits (max integer range)
        # This is our "Bandwidth" limit
        for length in range(1, 31):
            for left in range(n - length + 1):
                right = left + length - 1
                substring = s[left : right + 1]

                # Convert signal to decimal
                val = int(substring, 2)

                # We want the shortest (length-based loop handles this) 
                # and the leftmost (the if-not-in handles this)
                if val not in signal_map:
                    signal_map[val] = [left, right]

            # Optimization: If the string is all '0' and '1', we don't need 
            # to re-scan long windows if they've all been filled.

        # Step 2: Solve queries in O(1) by recovering the pre-mapped signal
        results = []
        for first, second in queries:
            target = first ^ second
            results.append(signal_map.get(target, [-1, -1]))

        return results

# Problem: Minimum Deletions to Make String K-Special
# Approach: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥 Beats 100% 🔥 | 🌟 O(N) 🌟 | 🔥 Greedy + BS 🔥
# Source: https://leetcode.com/problems/minimum-deletions-to-make-string-k-special/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter
import bisect

class Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach2:
    def minimumDeletions(self, word: str, k: int) -> int:
        # Step 1: Count character frequencies
        freq = sorted(Counter(word).values())

        # Step 2: Sort frequencies (already done above)
        n = len(freq)

        # Step 3: Compute prefix sum
        prefix = [0] * (n + 1)
        for i in range(n):
            prefix[i + 1] = prefix[i] + freq[i]

        total = prefix[-1]
        min_del = float('inf')

        # Step 4: Try every frequency as target
        for i in range(n):
            target = freq[i]
            max_allowed = target + k

            # Step 5: Use binary search to find upper bound
            j = bisect.bisect_right(freq, max_allowed)

            # Step 6: Compute deletions
            delete_below = prefix[i]
            delete_above = total - prefix[j] - (max_allowed * (n - j))
            deletions = delete_below + delete_above

            min_del = min(min_del, deletions)

        return min_del

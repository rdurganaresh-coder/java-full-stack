# Problem: Take K of Each Character From Left and Right
# Approach: ✅Sliding Window Maximum  O(N), [C++ , Java, Python3]
# Source: https://leetcode.com/problems/take-k-of-each-character-from-left-and-right/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach3:
    def takeCharacters(self, s: str, k: int) -> int:

        # If no characters are required
        if k == 0:
            return 0

        n = len(s)

        # Frequency of a, b, c
        freq = [0] * 3

        for ch in s:
            freq[ord(ch) - ord('a')] += 1

        # Not enough characters available
        if freq[0] < k or freq[1] < k or freq[2] < k:
            return -1

        left = 0
        max_window_size = 0

        """
        Find the largest valid middle window
        """

        for right in range(n):

            freq[ord(s[right]) - ord('a')] -= 1

            while freq[ord(s[right]) - ord('a')] < k:
                freq[ord(s[left]) - ord('a')] += 1
                left += 1

            max_window_size = max(
                max_window_size,
                right - left + 1
            )

        return n - max_window_size

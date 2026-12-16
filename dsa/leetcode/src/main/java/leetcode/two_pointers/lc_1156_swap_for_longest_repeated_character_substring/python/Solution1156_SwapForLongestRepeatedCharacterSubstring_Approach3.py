# Problem: Swap For Longest Repeated Character Substring
# Approach: Python3 | Classic Sliding Window Solution 🔥🔥🔥
# Source: https://leetcode.com/problems/swap-for-longest-repeated-character-substring/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3:
    def maxRepOpt1(self, text: str) -> int:
        n = len(text)
        res = 0
        freq = {}
        for i in text:
            freq[i] = freq.get(i, 0) + 1

        for char in set(text):
            left = 0
            count = 0
            for right in range(n):
                if text[right] != char:
                    count += 1

                while count > 1 or right-left+1 > freq[char]:
                    if text[left] != char:
                        count -= 1
                    left += 1

                res = max(right-left+1, res)

        return res

# Problem: String Compression
# Approach: Simple Two Pointers Approach | 0ms Beats 100% ✔️
# Source: https://leetcode.com/problems/string-compression/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0443_StringCompression_Approach2:
    def compress(self, chars: list[str]) -> int:
        index = 0  # write position
        i = 0

        while i < len(chars):
            current = chars[i]
            count = 0

            # count duplicates
            while i < len(chars) and chars[i] == current:
                i += 1
                count += 1

            # write char
            chars[index] = current
            index += 1

            # write count if > 1
            if count > 1:
                for c in str(count):
                    chars[index] = c
                    index += 1

        return index

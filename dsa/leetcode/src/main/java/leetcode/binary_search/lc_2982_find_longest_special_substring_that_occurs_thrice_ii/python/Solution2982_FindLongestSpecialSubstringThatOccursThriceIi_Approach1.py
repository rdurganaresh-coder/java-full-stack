# Problem: Find Longest Special Substring That Occurs Thrice II
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-longest-special-substring-that-occurs-thrice-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach1:
    def maximumLength(self, s: str) -> int:
        frequency = [[0] * (len(s) + 1) for _ in range(26)]
        previous_character = s[0]
        substring_length = 1
        frequency[ord(s[0]) - ord("a")][1] = 1

        ans = -1
        for char_idx in range(1, len(s)):
            current_character = s[char_idx]
            if current_character == previous_character:
                substring_length += 1
                frequency[ord(current_character) - ord("a")][
                    substring_length
                ] += 1
            else:
                previous_character = current_character
                substring_length = 1
                frequency[ord(current_character) - ord("a")][1] += 1

        for char_idx in range(26):
            for length in range(len(s) - 1, 0, -1):
                frequency[char_idx][length] += frequency[char_idx][length + 1]
                if frequency[char_idx][length] >= 3:
                    ans = max(ans, length)
                    break

        return ans

# Problem: Find Longest Special Substring That Occurs Thrice II
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/find-longest-special-substring-that-occurs-thrice-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach2:
    def maximumLength(self, s: str) -> int:
        substring_length = 0
        ans = -1
        previous_character = ""
        substring_lengths = [[-1, -1, -1] for _ in range(26)]
        for character in s:
            if character == previous_character:
                substring_length += 1
            else:
                substring_length = 1
                previous_character = character

            # Replace the minimum frequency with the current length, if it is
            # greater.
            min_length = min(substring_lengths[ord(character) - ord("a")])
            if substring_length > min_length:
                substring_lengths[ord(character) - ord("a")][
                    substring_lengths[ord(character) - ord("a")].index(
                        min_length
                    )
                ] = substring_length

        # Find the character with the maximum value of its minimum frequency.
        for char_idx in range(26):
            ans = max(ans, min(substring_lengths[char_idx]))

        return ans

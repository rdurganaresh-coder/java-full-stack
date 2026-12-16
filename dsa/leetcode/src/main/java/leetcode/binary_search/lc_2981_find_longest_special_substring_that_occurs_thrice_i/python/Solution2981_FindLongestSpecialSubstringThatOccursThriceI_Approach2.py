# Problem: Find Longest Special Substring That Occurs Thrice I
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/find-longest-special-substring-that-occurs-thrice-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach2:
    def maximumLength(self, s: str) -> int:
        # Create a dictionary to store the count of all substrings.
        count = {}
        for start in range(len(s)):
            character = s[start]
            substring_length = 0
            for end in range(start, len(s)):
                # If the string is empty, or the current character is equal to
                # the previously added character, then add it to the map.
                # Otherwise, break the iteration.
                if character == s[end]:
                    substring_length += 1
                    count[(character, substring_length)] = (
                        count.get((character, substring_length), 0) + 1
                    )
                else:
                    break

        # Create a variable ans to store the longest length of substring with
        # frequency atleast 3.
        ans = -1
        for i in count.items():
            length = i[0][1]
            if i[1] >= 3 and length > ans:
                ans = length

        return ans

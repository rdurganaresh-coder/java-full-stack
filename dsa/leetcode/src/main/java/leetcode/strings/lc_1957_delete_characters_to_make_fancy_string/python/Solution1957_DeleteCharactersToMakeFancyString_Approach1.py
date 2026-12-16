# Problem: Delete Characters to Make Fancy String
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/delete-characters-to-make-fancy-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1957_DeleteCharactersToMakeFancyString_Approach1:
    def makeFancyString(self, s: str) -> str:

        prev = s[0]
        frequency = 1
        ans = s[0]

        for i in range(1, len(s)):
            if s[i] == prev:
                # If the current character is equal to the previous character, increment the
                # frequency.
                frequency += 1
            else:
                # Otherwise, we can restart the frequency counter with 1, and store the current
                # character's value in prev.
                prev = s[i]
                frequency = 1

            # If the frequency counter has value less than 3, add the character to the
            # answer string.
            if frequency < 3:
                ans += s[i]

        return ans

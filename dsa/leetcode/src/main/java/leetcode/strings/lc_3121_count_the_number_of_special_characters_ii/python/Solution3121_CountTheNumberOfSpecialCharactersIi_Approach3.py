# Problem: Count the Number of Special Characters II
# Approach: 🔥AOT BEATS 100% VIDEO | SEE IT IN ACTION🔥
# Source: https://leetcode.com/problems/count-the-number-of-special-characters-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3121_CountTheNumberOfSpecialCharactersIi_Approach3:
    def numberOfSpecialChars(self, word: str) -> int:
        last_lower = {}
        first_upper = {}
        invalid = set()

        for i, ch in enumerate(word):
            letter = ch.lower()

            if ch.islower():
                last_lower[letter] = i

                # lowercase appeared after uppercase
                if letter in first_upper:
                    invalid.add(letter)

            else:
                # store only first uppercase occurrence
                if letter not in first_upper:
                    first_upper[letter] = i

        special_count = 0

        for letter in last_lower:
            if letter in first_upper and letter not in invalid:
                special_count += 1

        return special_count

# Problem: Clear Digits
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/clear-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3174_ClearDigits_Approach1:
    def clearDigits(self, s: str) -> str:
        s = list(s)
        char_index = 0

        # Until we reach the end of the string
        while char_index < len(s):
            if s[char_index].isdigit():
                # Remove the digit from the string
                del s[char_index]
                # Remove the character to the left of the digit
                del s[char_index - 1]
                # Adjust the index to account for the removed character
                char_index -= 1
            else:
                # Move to the next character if it's not a digit
                char_index += 1
        return "".join(s)

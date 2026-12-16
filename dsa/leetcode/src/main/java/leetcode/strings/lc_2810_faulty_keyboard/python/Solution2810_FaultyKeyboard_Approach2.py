# Problem: Faulty Keyboard
# Approach: Very simple and easy.
# Source: https://leetcode.com/problems/faulty-keyboard/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2810_FaultyKeyboard_Approach2:
    def finalString(self, s: str) -> str:
        result = []
        # Process each character in the input string
        for char in s:
            if char == 'i':
                # Reverse the current string when 'i' is encountered
                result.reverse()
            else:
                # Append normal characters
                result.append(char)
    return ''.join(result)

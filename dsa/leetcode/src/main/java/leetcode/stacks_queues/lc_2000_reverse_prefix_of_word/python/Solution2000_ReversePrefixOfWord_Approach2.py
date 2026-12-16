# Problem: Reverse Prefix of Word
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/reverse-prefix-of-word/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2000_ReversePrefixOfWord_Approach2:
    def reversePrefix(self, word: str, ch: str) -> str:
        ch_index = word.find(ch)
        if (ch_index == -1):
            return word

        result = ""

        for i in range(0, len(word)):
            # Add characters through ch to the result in reverse order
            if (i <= ch_index):
                result += word[ch_index - i]
            # Add the rest of the characters to result
            else:
                result += word[i]

        return result

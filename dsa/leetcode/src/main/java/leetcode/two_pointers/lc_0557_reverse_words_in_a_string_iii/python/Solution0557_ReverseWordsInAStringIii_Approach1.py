# Problem: Reverse Words in a String III
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/reverse-words-in-a-string-iii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0557_ReverseWordsInAStringIii_Approach1:
    def reverseWords(self, s: str) -> str:
        result = []
        last_space_index = -1

        for str_index in range(len(s)):
            if str_index == len(s) - 1 or s[str_index] == ' ':
                reverse_str_index = str_index if str_index == len(s) - 1 else str_index - 1
                while reverse_str_index > last_space_index:
                    result.append(s[reverse_str_index])
                    reverse_str_index -= 1
                if str_index != len(s) - 1:
                    result.append(' ')
                last_space_index = str_index

        return ''.join(result)

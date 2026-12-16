# Problem: Custom Sort String
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/custom-sort-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0791_CustomSortString_Approach3:
    def customSortString(self, order: str, s: str) -> str:
        char_count_of_s = {}
        for i in s:
            char_count_of_s[i] = char_count_of_s.get(i, 0) + 1
        
        satisfied_string = ""
        for char in order:
            if char in char_count_of_s:
                satisfied_string += char * char_count_of_s[char]
                del char_count_of_s[char]
        
        for key,val in char_count_of_s.items():
            satisfied_string += key * val

        return satisfied_string

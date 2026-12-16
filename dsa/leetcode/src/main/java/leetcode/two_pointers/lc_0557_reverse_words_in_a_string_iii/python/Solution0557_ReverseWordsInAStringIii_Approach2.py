# Problem: Reverse Words in a String III
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/reverse-words-in-a-string-iii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0557_ReverseWordsInAStringIii_Approach2:
    def reverseWords(self, s: str) -> str:
        words = s.split()
        reversed_str = ''
        for word in words:
            reversed_str += word[::-1] + ' '
        return reversed_str.strip()

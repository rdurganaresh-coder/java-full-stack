# Problem: Reverse Only Letters
# Approach: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡
# Source: https://leetcode.com/problems/reverse-only-letters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0917_ReverseOnlyLetters_Approach3(object):
    def reverseOnlyLetters(self, s):
        start = 0
        end = len(s) - 1
        s = list(s)
        while True:
            if start >= end:
                break

            if s[start].isalpha() and s[end].isalpha():
                s[start], s[end] = s[end], s[start]
                start += 1
                end -= 1

            elif not s[start].isalpha():
                start += 1

            else:
                end -= 1

        return ''.join(s)

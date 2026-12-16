# Problem: Replace All ?'s to Avoid Consecutive Repeating Characters
# Approach: 💻✅BEATS 100%⌛⚡[C++/Java/Py3/JS]🍨| EASY n CLEAN EXPLANATION⭕💌
# Source: https://leetcode.com/problems/replace-all-s-to-avoid-consecutive-repeating-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach1:
    def modifyString(self, s: str) -> str:
        s = list(s)
        n = len(s)

        for i in range(n):
            if s[i] == '?':
                left = s[i - 1] if i > 0 else ' '
                right = s[i + 1] if i + 1 < n else ' '

                if left != 'a' and right != 'a':
                    s[i] = 'a'
                elif left != 'b' and right != 'b':
                    s[i] = 'b'
                else:
                    s[i] = 'c'

        return "".join(s)

# Problem: Break a Palindrome
# Approach: Break a Palindrome | Animation + Visualization | Easy Greedy Solution
# Source: https://leetcode.com/problems/break-a-palindrome/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1328_BreakAPalindrome:
    def breakPalindrome(self, str):

        if len(str) == 1:
            return ""

        arr = list(str)
        n = len(arr)

        for i in range(n // 2):

            if arr[i] != 'a':
                arr[i] = 'a'
                return ''.join(arr)

        arr[n - 1] = 'b'

        return ''.join(arr)

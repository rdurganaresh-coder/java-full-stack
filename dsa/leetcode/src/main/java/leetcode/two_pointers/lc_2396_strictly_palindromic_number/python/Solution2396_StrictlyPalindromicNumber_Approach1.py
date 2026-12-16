# Problem: Strictly Palindromic Number
# Approach: ✨ Clean & Simple | 💡 Easy Explanation | 📝 One Liner | 🚀 Beats 100% | 👶 Beginner Friendly
# Source: https://leetcode.com/problems/strictly-palindromic-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2396_StrictlyPalindromicNumber_Approach1(object):
    def isStrictlyPalindromic(self, n):
        for i in range(2, n - 1):
            temp = n
            digits = ''
            while temp > 0:
                rem = temp % i
                digits = str(rem) + digits
                temp = temp // i
            if digits != digits[::-1]:
                return False
        return True

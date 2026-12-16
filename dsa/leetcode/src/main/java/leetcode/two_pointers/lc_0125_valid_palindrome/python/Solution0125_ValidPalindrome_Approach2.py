# Problem: Valid Palindrome
# Approach: Clean & Simple ✨ | Efficient ⚡ | Beginner-Friendly 👶 | Easy Explanation 🧠
# Source: https://leetcode.com/problems/valid-palindrome/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0125_ValidPalindrome_Approach2(object):
    def isPalindrome(self, s):
        new = ""
        for i in s:
            if i.isalnum():
                new += i.lower()
        return new == new[::-1]

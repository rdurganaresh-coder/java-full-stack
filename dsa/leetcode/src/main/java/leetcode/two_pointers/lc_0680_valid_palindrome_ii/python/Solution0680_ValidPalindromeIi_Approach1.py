# Problem: Valid Palindrome II
# Approach: CPP / JAVA / PYTHON ||🫅GREEDY ||👍100% BEATS ||😊EASY TO UNDERSTAND 
# Source: https://leetcode.com/problems/valid-palindrome-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0680_ValidPalindromeIi_Approach1(object):
    def is_palindrome(self, s, left, right):
        while left < right:
            if s[left] != s[right]:
                return False
            left += 1
            right -= 1
        return True

    def validPalindrome(self, s):
        left, right = 0, len(s) - 1

        while left < right:
            if s[left] != s[right]:
                return self.is_palindrome(s, left + 1, right) or self.is_palindrome(s, left, right - 1)
            left += 1
            right -= 1

        return True

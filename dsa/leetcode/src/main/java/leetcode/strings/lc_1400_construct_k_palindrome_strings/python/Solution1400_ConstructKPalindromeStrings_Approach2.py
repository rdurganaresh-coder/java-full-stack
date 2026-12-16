# Problem: Construct K Palindrome Strings
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/construct-k-palindrome-strings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1400_ConstructKPalindromeStrings_Approach2:
    def canConstruct(self, s: str, k: int) -> bool:
        # Handle edge cases
        if len(s) < k:
            return False
        if len(s) == k:
            return True
        # Initialize oddCount as an integer bitmask
        odd_count = 0

        # Update the bitmask for each character in the string
        for chr in s:
            odd_count ^= 1 << (ord(chr) - ord("a"))
        # Return if the number of odd frequencies is less than or equal to
        return bin(odd_count).count("1") <= k

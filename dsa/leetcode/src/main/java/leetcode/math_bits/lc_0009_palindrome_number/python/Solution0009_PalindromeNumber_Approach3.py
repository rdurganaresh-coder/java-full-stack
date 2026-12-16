# Problem: Palindrome Number
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/palindrome-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0009_PalindromeNumber_Approach3:
    def isPalindrome(self, x: int) -> bool:
        if x < 0: return False
        
        div = 1
        while x >= 10 * div:
            div *= 10
            
        while x:
            right = x % 10
            left = x // div
            
            if left != right: return False
            
            x = (x % div) // 10
            div = div / 100
        return True

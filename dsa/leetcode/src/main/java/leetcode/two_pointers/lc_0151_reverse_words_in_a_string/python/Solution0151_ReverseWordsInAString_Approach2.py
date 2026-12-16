# Problem: Reverse Words in a String
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/reverse-words-in-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0151_ReverseWordsInAString_Approach2:
    def reverseWords(self, s: str) -> str:
        # Remove leading and trailing spaces
        s = s.strip()
        
        # Split the string into words
        words = s.split()
        
        # Reverse the order of words
        words = words[::-1]
        
        # Join the words with a single space
        reversed_str = ' '.join(words)
        
        return reversed_str

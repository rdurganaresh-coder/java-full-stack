# Problem: Reverse Words in a String III
# Approach: 【Video】How we think about a solution - Python, JavaScript, Java, C++
# Source: https://leetcode.com/problems/reverse-words-in-a-string-iii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0557_ReverseWordsInAStringIii_Approach3:
    def reverseWords(self, s: str) -> str:
        # Split the input string into words and reverse each word
        words = s.split()
        reversed_words = [word[::-1] for word in words]

        # Join the reversed words to form the final result
        return ' '.join(reversed_words)

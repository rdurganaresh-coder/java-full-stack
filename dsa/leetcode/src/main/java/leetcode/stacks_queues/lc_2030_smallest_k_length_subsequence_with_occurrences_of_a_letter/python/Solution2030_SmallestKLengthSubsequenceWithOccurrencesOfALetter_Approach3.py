# Problem: Smallest K-Length Subsequence With Occurrences of a Letter
# Approach: Lexicographic Subsequence Builder with Repetition Guarantee
# Source: https://leetcode.com/problems/smallest-k-length-subsequence-with-occurrences-of-a-letter/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter

class Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter_Approach3:
    def smallestSubsequence(self, s: str, k: int, letter: str, repetition: int) -> str:
        freq = s.count(letter)
        stack = []
        n = len(s)

        for i, ch in enumerate(s):
            while stack and (stack[-1] > ch and n - i + len(stack) > k and (stack[-1] != letter or repetition < freq)) or k - len(stack) < repetition:
                if stack[-1] == letter:
                    repetition += 1
                stack.pop()

            if ch == letter:
                freq -= 1
            if len(stack) < k:
                if ch == letter:
                    repetition -= 1
                stack.append(ch)

        return "".join(stack)

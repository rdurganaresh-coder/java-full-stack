# Problem: Count of Substrings Containing Every Vowel and K Consonants I
# Approach: Python 🔥 || Nested Loops & Hash Set 🧠 || Break Early Optimization 😊 || Beginner Friendly ⛳️
# Source: https://leetcode.com/problems/count-of-substrings-containing-every-vowel-and-k-consonants-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI_Approach2:
    def countOfSubstrings(self, word: str, k: int) -> int:
        n = len(word)
        ans = 0

        for i in range(n):
            vowels = set()
            consonants = 0
            for j in range(i, n):
                if word[j] in "aeiou":
                    vowels.add(word[j])
                else:
                    consonants += 1

                if consonants > k:
                    break

                if consonants == k and len(vowels) == 5:
                    ans += 1
        return ans

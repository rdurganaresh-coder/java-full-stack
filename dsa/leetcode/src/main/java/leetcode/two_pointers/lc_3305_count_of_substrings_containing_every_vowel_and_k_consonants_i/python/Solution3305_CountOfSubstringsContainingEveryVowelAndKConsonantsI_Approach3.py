# Problem: Count of Substrings Containing Every Vowel and K Consonants I
# Approach: Easy Solution
# Source: https://leetcode.com/problems/count-of-substrings-containing-every-vowel-and-k-consonants-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI_Approach3:
    def countOfSubstrings(self, word: str, k: int) -> int:

        vowels = set("aeiou")
        ans = 0
        n = len(word)

        for i in range(n):

            counter = Counter()
            consonants = 0

            for j in range(i,n):
                c = word[j]
                counter[c] += 1

                if c not in vowels:
                    consonants += 1

                if consonants > k:
                    break

                valid = True
                for v in vowels:

                    if counter[v] == 0:
                        valid = False
                        break

                if valid and consonants == k:
                    ans += 1

        return ans

# Problem: Count of Substrings Containing Every Vowel and K Consonants II
# Approach: Beats 100% | Java, C++, C, Python3, C#, JS, TS | Optimized Approach
# Source: https://leetcode.com/problems/count-of-substrings-containing-every-vowel-and-k-consonants-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach3:
    def countOfSubstrings(self, word: str, k: int) -> int:
        frequencies = [{}, {}]
        for v in "aeiou":
            frequencies[0][v] = 1

        response, currentK, vowels, extraLeft, left = 0, 0, 0, 0, 0

        for right, rightChar in enumerate(word):
            if rightChar in frequencies[0]:
                frequencies[1][rightChar] = frequencies[1].get(rightChar, 0) + 1
                if frequencies[1][rightChar] == 1:
                    vowels += 1
            else:
                currentK += 1

            while currentK > k:
                leftChar = word[left]
                if leftChar in frequencies[0]:
                    frequencies[1][leftChar] -= 1
                    if frequencies[1][leftChar] == 0:
                        vowels -= 1
                else:
                    currentK -= 1
                left += 1
                extraLeft = 0

            while vowels == 5 and currentK == k and left < right and word[left] in frequencies[0] and frequencies[1][word[left]] > 1:
                extraLeft += 1
                frequencies[1][word[left]] -= 1
                left += 1

            if currentK == k and vowels == 5:
                response += (1 + extraLeft)

        return response

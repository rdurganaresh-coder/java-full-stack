# Problem: Vowel Spellchecker
# Approach: 🎯 SUPER SIMPLE  || 📝 EASY & CLEAN || 🔡 VOWEL ERROR SPELLCHECKER
# Source: https://leetcode.com/problems/vowel-spellchecker/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0966_VowelSpellchecker_Approach2:
    def spellchecker(self, wordlist, queries):
        exact = set(wordlist)
        caseMap = {}
        vowelMap = {}

        for w in wordlist:
            lower = w.lower()
            devowel = self.deVowel(lower)
            if lower not in caseMap:
                caseMap[lower] = w
            if devowel not in vowelMap:
                vowelMap[devowel] = w

        result = []
        for q in queries:
            if q in exact:
                result.append(q)
            else:
                lower = q.lower()
                devowel = self.deVowel(lower)
                if lower in caseMap:
                    result.append(caseMap[lower])
                elif devowel in vowelMap:
                    result.append(vowelMap[devowel])
                else:
                    result.append("")
        return result

    def deVowel(self, s):
        return ''.join('*' if c in 'aeiou' else c for c in s)

# Problem: Unique Morse Code Words
# Approach: 😼Binary Trie vs Hashing: Important Data Structure in Java & Python
# Source: https://leetcode.com/problems/unique-morse-code-words/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0804_UniqueMorseCodeWords_Approach2:
    MORSE = [".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."]

    def uniqueMorseRepresentations(self, words):
        # Intuition: equal transformations collapse into one set entry
        seen = set()
        for word in words:
            sb = []
            for c in word:
                sb.append(self.MORSE[ord(c) - ord('a')])
            seen.add("".join(sb))
        return len(seen)

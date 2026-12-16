# Problem: Unique Morse Code Words
# Approach: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡
# Source: https://leetcode.com/problems/unique-morse-code-words/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0804_UniqueMorseCodeWords_Approach3:
    def uniqueMorseRepresentations(self, words):
        s = set()
        code = [".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."]

        for i in words:
            l = ""
            for j in i:
                l += code[ord(j)-97]
            s.add(l)
        return len(s)

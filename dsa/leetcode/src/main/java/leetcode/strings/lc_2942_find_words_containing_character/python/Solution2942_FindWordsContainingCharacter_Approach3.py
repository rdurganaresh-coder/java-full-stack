# Problem: Find Words Containing Character
# Approach: 💯 Beats  | Clean ✨ | Easy to Understand 🧠 | Efficient ⚡ | Beginner-Friendly 👶
# Source: https://leetcode.com/problems/find-words-containing-character/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2942_FindWordsContainingCharacter_Approach3(object):
    def findWordsContaining(self, words, x):
        l = []
        for i in range (len(words)):
            if x in words[i]:
                l.append(i)
        return l

# Problem: Maximum Number of Words You Can Type
# Approach: Simple & Clean ✨ | Easy to Understand 📖 | Beginner-Friendly 👶 | 2 Loops (Python) 🐍
# Source: https://leetcode.com/problems/maximum-number-of-words-you-can-type/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1935_MaximumNumberOfWordsYouCanType_Approach3(object):
    def canBeTypedWords(self, text, brokenLetters):
        l = text.split()
        count = 0
        for i in l:
            for j in brokenLetters:
                if j in i:
                    break
            else:
                count += 1
        return count

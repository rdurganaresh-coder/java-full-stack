# Problem: Check if the Sentence Is Pangram
# Approach: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡
# Source: https://leetcode.com/problems/check-if-the-sentence-is-pangram/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1832_CheckIfTheSentenceIsPangram(object):
    def checkIfPangram(self, sentence):
        if len(sentence) < 26:
            return False

        for i in range(26):
            if chr(97+i) not in sentence:
                return False
        return True

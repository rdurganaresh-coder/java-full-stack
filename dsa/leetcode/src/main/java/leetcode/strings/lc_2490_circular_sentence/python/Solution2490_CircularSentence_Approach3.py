# Problem: Circular Sentence
# Approach: 2490. Circular Sentence, Time complexity: O(len(words)), Space complexity: O(N)
# Source: https://leetcode.com/problems/circular-sentence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2490_CircularSentence_Approach3:
    def isCircularSentence(self, sentence):
        words = sentence.split(' ')
        len_words = len(words)
        i = len_words - 2
        while (i >= -1):
            if (words[i+1][0] != words[i][-1]):
                return False
            i -= 1

        return True

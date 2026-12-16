# Problem: Find the Lexicographically Largest String From the Box I
# Approach: CPP / JAVA / PYTHON ||🫅Enumeration ||👍100% beats ||😊easy to understand
# Source: https://leetcode.com/problems/find-the-lexicographically-largest-string-from-the-box-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach3(object):
    def answerString(self, word, numFriends):
        """
        :type word: str
        :type numFriends: int
        :rtype: str
        """
        if numFriends == 1:
            return word

        n = len(word)
        length = n - numFriends + 1
        max_char = max(word)
        result = ""

        for i in range(n):
            if word[i] == max_char:
                substr = word[i:i + length]
                result = max(result, substr)

        return result

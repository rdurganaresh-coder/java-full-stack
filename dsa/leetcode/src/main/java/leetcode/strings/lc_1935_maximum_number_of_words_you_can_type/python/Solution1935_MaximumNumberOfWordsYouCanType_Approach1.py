# Problem: Maximum Number of Words You Can Type
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-number-of-words-you-can-type/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1935_MaximumNumberOfWordsYouCanType_Approach1:
    def canBeTypedWords(self, text: str, brokenLetters: str) -> int:
        broken = set(brokenLetters)  # set of broken letter keys
        res = 0  # the number of words that can be fully inputted
        flag = (
            True  # is the current character in the word completely inputtable
        )
        for ch in text:
            if ch == " ":
                # the current character is a space, check the status of the previous word, update the count and initialize the flag
                if flag:
                    res += 1
                flag = True
            elif ch in broken:
                # the current character cannot be entered, the word it is in cannot be fully entered, update flag
                flag = False
        # judge the status of the last word and update the count
        if flag:
            res += 1
        return res

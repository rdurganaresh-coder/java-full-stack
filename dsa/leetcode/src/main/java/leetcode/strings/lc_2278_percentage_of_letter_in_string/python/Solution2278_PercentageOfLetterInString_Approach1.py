# Problem: Percentage of Letter in String
# Approach: Python 🔥 || Simple Counting 🧠 || One Pass 😊 || Beginner Friendly ⛳️
# Source: https://leetcode.com/problems/percentage-of-letter-in-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2278_PercentageOfLetterInString_Approach1(object):
    def percentageLetter(self, s, letter):
        count = 0

        for char in s:
            if char == letter:
                count += 1

        return (count * 100) / len(s)

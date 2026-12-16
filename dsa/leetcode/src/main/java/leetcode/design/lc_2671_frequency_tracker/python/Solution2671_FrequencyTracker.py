# Problem: Frequency Tracker
# Approach: Python Elegant & Short | O(1) | Two Hash Tables
# Source: https://leetcode.com/problems/frequency-tracker/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class FrequencyTracker:

    def __init__(self):
        self.count = defaultdict(int)
        self.freq = defaultdict(int)

    def add(self, number: int):
        self.freq[self.count[number]] -= 1
        self.count[number] += 1
        self.freq[self.count[number]] += 1

    def deleteOne(self, number: int):
        if self.count[number] > 0:
            self.freq[self.count[number]] -= 1
            self.count[number] -= 1
            self.freq[self.count[number]] += 1

    def hasFrequency(self, frequency: int) -> bool:
        return self.freq[frequency] > 0

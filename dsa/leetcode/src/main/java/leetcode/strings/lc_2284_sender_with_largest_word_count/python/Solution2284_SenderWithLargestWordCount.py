# Problem: Sender With Largest Word Count
# Approach: 🗣️🧮 "Who Speaks the Most Words?" — Counting Words by Sender 🧮🗣️ || C++ || JAVA || PYTHON
# Source: https://leetcode.com/problems/sender-with-largest-word-count/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2284_SenderWithLargestWordCount:
    def count_words(self, s: str) -> int:
        return s.count(' ') + 1

    def largestWordCount(self, messages: List[str], senders: List[str]) -> str:
        from collections import defaultdict

        word_count = defaultdict(int)

        # Step 1: Count total words sent by each sender
        for msg, sender in zip(messages, senders):
            word_count[sender] += self.count_words(msg)

        # Step 2: Find sender with max word count (tie-break lexicographically)
        max_count = 0
        result = ""
        for sender, count in word_count.items():
            if count > max_count:
                max_count = count
                result = sender
            elif count == max_count:
                result = max(result, sender)  # Lexicographically larger

        return result

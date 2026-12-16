# Problem: Report Spam Message
# Approach: 🚫 Leetcode-Style Prompt: Report Spam Messages
# Source: https://leetcode.com/problems/report-spam-message/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3295_ReportSpamMessage:
    def reportSpam(self, message: list[str], bannedWords: list[str]) -> bool:
        from collections import Counter

        freq = Counter(message)
        seen = set()
        c = 0

        for word in bannedWords:
            if word in freq and word not in seen:
                c += freq[word]
                seen.add(word)
            if c >= 2:
                return True

        return False

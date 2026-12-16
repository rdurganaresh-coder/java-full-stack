# Problem: Partition Labels
# Approach: ✔️ Easy | Python | C++ | Java | JS | C# | Go | Rust | Kotlin | Swift | PHP
# Source: https://leetcode.com/problems/partition-labels/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0763_PartitionLabels_Approach3:
    def partitionLabels(self, s: str) -> List[int]:
        last_occurrence = {}

        for i, char in enumerate(s):
            last_occurrence[char] = i

        result = []
        start = 0
        end = 0

        for i, char in enumerate(s):
            end = max(end, last_occurrence[char])

            if i == end:
                result.append(end - start + 1)
                start = i + 1

        return result

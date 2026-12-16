# Problem: Count Total Number of Colored Cells
# Approach: ✔️ Arithmetic Sequence | Python | C++ |  Java | JS | C# | Go | Swift | Kotlin
# Source: https://leetcode.com/problems/count-total-number-of-colored-cells/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2579_CountTotalNumberOfColoredCells_Approach3:
    def coloredCells(self, n: int) -> int:
        return 1 + 4 * n * (n-1) // 2

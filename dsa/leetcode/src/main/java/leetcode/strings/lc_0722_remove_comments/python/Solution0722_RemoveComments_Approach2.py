# Problem: Remove Comments
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/remove-comments/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0722_RemoveComments_Approach2:
    def removeComments(self, s: List[str]) -> List[str]:
        return [*filter(None,re.sub('//.*|/\*(.|\n)*?\*/','','\n'.join(s)).split('\n'))]

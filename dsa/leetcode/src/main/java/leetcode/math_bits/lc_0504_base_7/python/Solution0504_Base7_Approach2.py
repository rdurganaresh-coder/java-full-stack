# Problem: Base 7
# Approach: 🔢 Convert to Base 7 | Beats 100% in all Languages 🚀
# Source: https://leetcode.com/problems/base-7/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import numpy as np

class Solution0504_Base7_Approach2:
    def convertToBase7(self, num: int) -> str:
        return '-' + np.base_repr(-num, 7) if num < 0 else np.base_repr(num, 7)

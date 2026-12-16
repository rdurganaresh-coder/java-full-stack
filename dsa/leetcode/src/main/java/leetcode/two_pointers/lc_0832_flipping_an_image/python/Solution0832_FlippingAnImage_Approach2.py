# Problem: Flipping an Image
# Approach: Python One Line Solution with explanation🐍
# Source: https://leetcode.com/problems/flipping-an-image/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0832_FlippingAnImage_Approach2:
    def flipAndInvertImage(self, image: List[List[int]]) -> List[List[int]]:
        return list(map(lambda invert_list: list(map(lambda invert_int: invert_int^1, invert_list)), map(reversed, image)))

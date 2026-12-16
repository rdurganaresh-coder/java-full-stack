# Problem: Design Memory Allocator
# Approach: [Python3] Brute Force -> Optimal Solution (Beats 99%) 
# Source: https://leetcode.com/problems/design-memory-allocator/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Allocator:
    def __init__(self, n: int):
        self.memory_arr = [0] * n
        self.memory_id_to_locations = {}
        self.free_list = []
        # this will have a free block and how big it is

    def allocate(self, size: int, mID: int) -> int:
        start_idx = 0
        for end_idx, byte in enumerate(self.memory_arr):
            curr_block = end_idx - start_idx + 1
            if byte != 0:
                start_idx = end_idx + 1
            elif curr_block >= size: # i think == also works here
                self.memory_arr[start_idx: end_idx + 1] = [mID] * curr_block
                return start_idx
        # first fit algorithim

        return -1 # wasnt allocated (should enver reach here?)

    def freeMemory(self, mID: int) -> int:
        count = 0
        for i, byte in enumerate(self.memory_arr):
            if byte == mID:
                count += 1
                self.memory_arr[i] = 0

        return count

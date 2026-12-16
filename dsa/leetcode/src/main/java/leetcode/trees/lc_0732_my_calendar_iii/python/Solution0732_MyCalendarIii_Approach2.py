# Problem: My Calendar III
# Approach: Infinite Concurrency: Solving My Calendar III via a Sparse Haar Wavelet Transform
# Source: https://leetcode.com/problems/my-calendar-iii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class WaveletNode:
    def __init__(self):
        # The internal maximum signal amplitude (Detail Peak)
        self.max_k = 0
        # The uniform offset shift vector (Approximation Coefficient)
        self.lazy = 0
        # Multi-resolution child paths
        self.left = None
        self.right = None

class DynamicWaveletCalendar:
    def __init__(self):
        # Cover the entire possible timeline domain [0, 10^9] deterministically
        self.root = WaveletNode()
        self.DOMAIN_MAX = 10**9

    def update_signal(self, node: WaveletNode, start: int, end: int, l: int, r: int, val: int):
        """
        Injects a localized rectangular pulse into the wavelet domain.
        Coordinates are exact integers, ensuring absolute mathematical determinism.
        """
        # Case 1: The rectangular pulse completely covers this node's timeline slice
        if l <= start and end <= r:
            node.max_k += val
            node.lazy += val  # Accumulate into the low-frequency approximation coefficient
            return

        # Dynamically spawn sub-resolution detail channels on a dyadic split
        mid = (start + end) // 2
        if node.left is None:
            node.left = WaveletNode()
        if node.right is None:
            node.right = WaveletNode()

        # Deterministically push the low-frequency approximation down before processing details
        if node.lazy != 0:
            node.left.max_k += node.lazy
            node.left.lazy += node.lazy
            node.right.max_k += node.lazy
            node.right.lazy += node.lazy
            node.lazy = 0  # Consumed and localized

        # Route the pulse signal edges down the multi-resolution paths
        if l <= mid:
            self.update_signal(node.left, start, mid, l, min(mid, r), val)
        if r > mid:
            self.update_signal(node.right, mid + 1, end, max(mid + 1, l), r, val)

        # Synthesize the parent node state from the sub-resolution max peaks
        node.max_k = max(node.left.max_k, node.right.max_k)

class MultiGridSweepCalendar:
    def __init__(self, max_capacity: int = 400):
        # Scale block sizes appropriately based on maximum query parameters
        self.block_size = int(math.isqrt(max_capacity * 2)) + 1

        # Fine Layer: Each block holds a list of [timestamp, delta] pairs
        self.fine_blocks = [[]]

        # Coarse Layer: [block_total_delta, block_internal_max_k, block_max_time]
        self.coarse_summaries = [[0, 0, float('-inf')]]

    def _insert_point(self, time: int, delta: int):
        """Inserts a single coordinate point into the multi-grid and maintains sorting."""
        num_blocks = len(self.fine_blocks)
        target_block = -1

        # Find the appropriate spatial block based on timeline boundaries
        for b in range(num_blocks):
            if time <= self.coarse_summaries[b][2] or b == num_blocks - 1:
                target_block = b
                break

        block = self.fine_blocks[target_block]

        # Locate exact sorted insertion index inside the Fine block
        idx = bisect_left(block, [time, float('-inf')])

        # Coordinate Consolidation: If time already exists, combine the delta signals
        if idx < len(block) and block[idx][0] == time:
            block[idx][1] += delta
            if block[idx][1] == 0:
                block.pop(idx)  # Prune zero-energy coordinates to keep things sparse
        else:
            block.insert(idx, [time, delta])

        # If the block bursts past geometric limits, split it to maintain balance
        if len(block) > self.block_size * 2:
            mid = len(block) // 2
            left_half = block[:mid]
            right_half = block[mid:]

            self.fine_blocks[target_block] = left_half
            self.fine_blocks.insert(target_block + 1, right_half)

            # Allocate space for the new summary block
            self.coarse_summaries.insert(target_block + 1, [0, 0, float('-inf')])

            self._recompute_block_metadata(target_block)
            self._recompute_block_metadata(target_block + 1)
        else:
            self._recompute_block_metadata(target_block)

    def _recompute_block_metadata(self, b: int):
        """Local synchronization: Updates summary statistics for a single mutated block."""
        block = self.fine_blocks[b]
        if not block:
            self.coarse_summaries[b] = [0, 0, float('-inf')]
            return

        total_delta = 0
        internal_max_k = 0
        running = 0

        # Single flat sweep across the localized fine block chunk
        for time, delta in block:
            total_delta += delta
            running += delta
            if running > internal_max_k:
                internal_max_k = running

        self.coarse_summaries[b] = [total_delta, internal_max_k, block[-1][0]]

    def add_event_and_get_max_k(self, start: int, end: int) -> int:
        # Inject the +1 and -1 boundary signals into the multi-grid
        self._insert_point(start, 1)
        self._insert_point(end, -1)

        global_max_k = 0
        running_offset = 0

        # --- GLOBAL COARSE GRID SWEEP ---
        # Evaluate total structural energy peaks across all blocks in O(√N)
        for b in range(len(self.fine_blocks)):
            total_delta, internal_max_k, _ = self.coarse_summaries[b]

            # The peak inside this block is its internal peak riding on the historical offset
            peak_in_block = running_offset + internal_max_k
            if peak_in_block > global_max_k:
                global_max_k = peak_in_block

            # Accumulate the offset to pass down to the subsequent chronological block
            running_offset += total_delta

        return global_max_k

class MyCalendarThree:

    def __init__(self):
        # Maximum expected calls is 400
        self.wavelet_engine = DynamicWaveletCalendar()     

    def book(self, startTime: int, endTime: int) -> int:
        # Inject a localized step function (+1) into the timeline matrix.
        # The half-open interval [startTime, endTime) maps exactly to [startTime, endTime - 1]
        self.wavelet_engine.update_signal(
            self.wavelet_engine.root, 
            0, 
            self.wavelet_engine.DOMAIN_MAX, 
            startTime, 
            endTime - 1, 
            1
        )

        # The root node always holds the absolute global peak energy amplitude (K)
        return self.wavelet_engine.root.max_k       


# Your MyCalendarThree object will be instantiated and called as such:
# obj = MyCalendarThree()
# param_1 = obj.book(startTime,endTime)

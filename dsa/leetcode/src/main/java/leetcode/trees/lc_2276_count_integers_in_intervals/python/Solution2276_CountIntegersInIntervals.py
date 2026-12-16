# Problem: Count Integers in Intervals
# Approach: Spatial Volume Aggregation: Solving Count Integers in Intervals via Sparse Haar Wavelets
# Source: https://leetcode.com/problems/count-integers-in-intervals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class WaveletNode:
    __slots__ = ['total_covered', 'lazy', 'left', 'right']
    def __init__(self):
        # Total integers covered in this node's spatial footprint
        self.total_covered = 0
        # Low-frequency approximation vector flag (True if 100% covered)
        self.lazy = False
        # Multi-resolution sub-channels
        self.left = None
        self.right = None

class SparseWaveletVolumeTracker:
    def __init__(self):
        # Constraints specify coordinates up to 10^9
        self.root = WaveletNode()
        self.DOMAIN_MIN = 1
        self.DOMAIN_MAX = 10**9

    def add_volume(self, node: WaveletNode, start: int, end: int, l: int, r: int):
        """
        Injects a rectangular pulse over [l, r] into the wavelet domain.
        Maintains 100% exact integer determinism.
        """
        # If this entire dyadic domain is already fully saturated, skip processing
        if node.lazy:
            return

        # Case 1: The input interval completely swallows this node's spatial block
        if l <= start and end <= r:
            node.total_covered = end - start + 1
            node.lazy = True
            return

        # Dynamically spawn sub-resolution detail channels on a dyadic split
        mid = (start + end) // 2
        if node.left is None:
            node.left = WaveletNode()
        if node.right is None:
            node.right = WaveletNode()

        # Deterministically push the low-frequency approximation down before processing details
        # (Though for a pure addition/coverage model, if parent is lazy it would have short-circuited)

        # Route the boundaries down the multi-resolution paths
        if l <= mid:
            self.add_volume(node.left, start, mid, l, min(mid, r))
        if r > mid:
            self.add_volume(node.right, mid + 1, end, max(mid + 1, l), r)

        # Reconstruct parent state via synthesis of sub-resolution components
        node.total_covered = node.left.total_covered + node.right.total_covered

        # If both sub-channels become 100% saturated, pull the approximation flag up
        if node.total_covered == (end - start + 1):
            node.lazy = True

class CountIntervals:

    def __init__(self):
        self.wavelet_engine = SparseWaveletVolumeTracker()        

    def add(self, left: int, right: int) -> None:
        # Inject the interval into our sparse wavelet matrix
        self.wavelet_engine.add_volume(
            self.wavelet_engine.root,
            self.wavelet_engine.DOMAIN_MIN,
            self.wavelet_engine.DOMAIN_MAX,
            left,
            right
        )        

    def count(self) -> int:
        # The root node always maintains the globally synthesized non-overlapping volume
        return self.wavelet_engine.root.total_covered        


# Your CountIntervals object will be instantiated and called as such:
# obj = CountIntervals()
# obj.add(left,right)
# param_2 = obj.count()

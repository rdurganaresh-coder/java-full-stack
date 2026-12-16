# Problem: Put Boxes Into the Warehouse II
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/put-boxes-into-the-warehouse-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1580_PutBoxesIntoTheWarehouseIi_Approach1:
    def maxBoxesInWarehouse(
        self, boxes: List[int], warehouse: List[int]
    ) -> int:
        n = len(warehouse)
        minHeight = float("inf")
        effectiveHeights = [0] * n

        # Preprocess the height of the warehouse rooms to
        # get usable heights from the left end

        for i in range(n):
            minHeight = min(minHeight, warehouse[i])
            effectiveHeights[i] = minHeight
        minHeight = float("inf")
        # Update the effective heights considering the right end

        for i in range(n - 1, -1, -1):
            minHeight = min(minHeight, warehouse[i])
            effectiveHeights[i] = max(effectiveHeights[i], minHeight)
        # Sort the effective heights of the warehouse rooms

        effectiveHeights.sort()

        # Sort the boxes by height

        boxes.sort()

        count = 0
        boxIndex = 0
        # Try to place each box in the warehouse from
        # the smallest room to the largest

        for i in range(n):
            if boxIndex < len(boxes) and boxes[boxIndex] <= effectiveHeights[i]:
                # Place the box and move to the next one

                count += 1
                boxIndex += 1
        return count

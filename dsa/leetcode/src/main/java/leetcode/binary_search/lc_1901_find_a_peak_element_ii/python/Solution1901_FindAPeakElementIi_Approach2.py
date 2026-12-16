# Problem: Find a Peak Element II
# Approach: Simple Binary Search approach || Beats 100% 🔥🔥
# Source: https://leetcode.com/problems/find-a-peak-element-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1901_FindAPeakElementIi_Approach2:
    def findPeakGrid(self, mat: List[List[int]]) -> List[int]:

        # Helper function to find the row index of the maximum element in a given column
        def maxColEl(arr, m, col):
            ind = -1  # To store the index of the maximum element in the column
            val = -1  # To store the maximum value in the column
            for i in range(m):  # Loop through each row in the column
                if arr[i][col] > val:  # If current element is greater than the previous max
                    val = arr[i][col]
                    ind = i  # Update the index of the max element
            return ind  # Return the row index of the maximum element in the column

        m = len(mat)  # Number of rows
        n = len(mat[0])  # Number of columns

        low, high = 0, n - 1  # Initialize binary search boundaries on columns

        # Binary search loop on columns
        while low <= high:
            mid = (low + high) // 2  # Find the middle column
            row = maxColEl(mat, m, mid)  # Find the row with the maximum element in the mid column

            # Get the left and right neighbors of the current element
            l = -1 if mid == 0 else mat[row][mid - 1]  # Left neighbor (handle edge case if mid == 0)
            r = -1 if mid == n - 1 else mat[row][mid + 1]  # Right neighbor (handle edge case if mid == n - 1)
            c = mat[row][mid]  # Current element

            # Check if the current element is a peak
            if l < c > r:
                return [row, mid]  # Peak found, return its position

            # If left neighbor is greater, move to the left half
            elif c < l:
                high = mid - 1
            # If right neighbor is greater, move to the right half
            else:
                low = mid + 1

        # Return [-1, -1] if no peak is found (edge case, though the problem guarantees a peak exists)
        return [-1, -1]

# Problem: Number of Pairs Satisfying Inequality
# Approach: 🧠 How to Think About This Problem | O(N log N) Merge Sort | C++ & Python
# Source: https://leetcode.com/problems/number-of-pairs-satisfying-inequality/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2426_NumberOfPairsSatisfyingInequality:
    def numberOfPairs(self, nums1: List[int], nums2: List[int], diff: int) -> int:
        arr = [b - a for a, b in zip(nums1, nums2)]
        ans = 0

        def merge_sort(l, r):
            nonlocal ans

            if l >= r:
                return

            mid = (l + r) // 2

            merge_sort(l, mid)
            merge_sort(mid + 1, r)

            left = l
            right = mid + 1

            # Count valid pairs
            while left <= mid and right <= r:
                if arr[left] + diff < arr[right]:
                    left += 1
                else:
                    ans += mid - left + 1
                    right += 1

            temp = []
            i, j = l, mid + 1

            while i <= mid and j <= r:
                if arr[i] <= arr[j]:
                    temp.append(arr[i])
                    i += 1
                else:
                    temp.append(arr[j])
                    j += 1

            while i <= mid:
                temp.append(arr[i])
                i += 1

            while j <= r:
                temp.append(arr[j])
                j += 1

            arr[l:r + 1] = temp

        merge_sort(0, len(arr) - 1)
        return ans

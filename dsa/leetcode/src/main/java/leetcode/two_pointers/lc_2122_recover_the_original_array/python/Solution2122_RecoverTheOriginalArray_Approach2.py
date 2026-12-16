# Problem: Recover the Original Array
# Approach: # 🧩 Difference Pairing + Frequency Counter
# Source: https://leetcode.com/problems/recover-the-original-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2122_RecoverTheOriginalArray_Approach2:
    def recoverArray(self, nums: List[int]) -> List[int]:
        nums.sort()
        unique_nums = sorted(set(nums))

        def is_k_possible(k):
            freq = Counter(nums)
            for key in unique_nums:
                cnt = freq[key]
                if cnt == 0:
                    continue
                if freq[key + 2 * k] < cnt:
                    return False
                freq[key] -= cnt
                freq[key + 2 * k] -= cnt
            return True

        def recover(k):
            freq = Counter(nums)
            ans = []
            for key in unique_nums:
                cnt = freq[key]
                if cnt == 0:
                    continue
                ans.extend([key + k] * cnt)
                freq[key] -= cnt
                freq[key + 2 * k] -= cnt
            return ans

        for ele in unique_nums:
            diff = ele - unique_nums[0]
            if diff % 2 == 0:
                k = diff // 2
                if k > 0 and is_k_possible(k):
                    return recover(k)

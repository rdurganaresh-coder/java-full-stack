# Problem: Count Almost Equal Pairs II
# Approach: A much faster approach that doesn't generate permutations
# Source: https://leetcode.com/problems/count-almost-equal-pairs-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import numpy as np

CARRY_BITS = np.int64(0x80808080808080)
DIGIT_BITS = np.int64(0x7F7F7F7F7F7F7F)
ONE = np.int32(1)
FIFTEEN = np.int64(0xF)
POW_TENS = np.array([[1_000_000], [100_000], [10_000], [1_000], [100], [10], [1]], dtype=np.int64)
SHIFTS = np.array([[6 << 3], [5 << 3], [4 << 3], [3 << 3], [2 << 3], [1 << 3], [0 << 3]], dtype=np.int32)

class Solution3267_CountAlmostEqualPairsIi_Approach1:
    @staticmethod
    def process(n):
        digits = n // POW_TENS
        np.mod(digits, 10, out=digits)
        shifted = digits << SHIFTS
        bcd = np.bitwise_or.reduce(shifted)
        np.bitwise_left_shift(digits, 2, out=shifted)
        count_bits = np.int64(1) << shifted
        counts = np.add.reduce(count_bits)
        return counts, bcd

    @staticmethod
    def can_match(ab, diff_bits):
        diff_bits >>= 7
        lsb = diff_bits & -diff_bits

        offset, diff_bits = np.astype(np.log2(lsb), np.int32), diff_bits ^ lsb
        bits = ab >> offset
        np.bitwise_and(bits, FIFTEEN, out=bits)
        np.bitwise_left_shift(ONE, bits, out=bits)
        key = np.bitwise_or.reduce(bits)

        matches = np.zeros(key.shape, np.bool)
        curr = np.empty(key.shape, dtype=np.int64)
        for _ in range(3):
            np.bitwise_and(diff_bits, -diff_bits, out=lsb)
            offset = np.log2(lsb, casting='unsafe', out=offset)
            np.bitwise_xor(diff_bits, lsb, out=diff_bits)

            np.bitwise_right_shift(ab, offset, out=bits)
            np.bitwise_and(bits, FIFTEEN, out=bits)
            np.bitwise_left_shift(ONE, bits, out=bits)

            np.bitwise_or.reduce(bits, out = curr)
            np.logical_or(matches, key == curr, out=matches)
        return matches

    def countPairs(self, lst: List[int]) -> int:
        counts = Counter(lst)
        nums = np.array(list(counts.items()), dtype=np.int64)

        keys, bcds = Solution3267_CountAlmostEqualPairsIi_Approach1.process(nums[:,0])
        sort_idxs = keys.argsort()
        keys = keys[sort_idxs]
        bcds = bcds[sort_idxs]
        np.take(nums, sort_idxs, axis=0, out=nums)
        _, group_idxs = np.unique(keys, return_index=True)

        res = 0
        counts_col = nums[:,1]
        for i, r_idx in chain(enumerate(group_idxs[1:], 1), ((len(group_idxs), len(keys)),)):
            l_idx = group_idxs[i - 1]
            group_len = r_idx - l_idx
            if group_len < 2:
                continue
            group = bcds[l_idx:r_idx]
            l_idxs, r_idxs = np.triu_indices(group_len, 1, group_len)
            l_nums, r_nums = group[l_idxs], group[r_idxs]
            diffs = l_nums ^ r_nums
            np.add(DIGIT_BITS, diffs, out=diffs)
            np.bitwise_and(CARRY_BITS, diffs, out=diffs)
            diff_counts = np.bitwise_count(diffs)

            bools = diff_counts <= 3
            four_idxs = np.nonzero(diff_counts == 4)
            bools[four_idxs] = Solution3267_CountAlmostEqualPairsIi_Approach1.can_match(np.vstack((l_nums[four_idxs], r_nums[four_idxs])), diffs[four_idxs])

            match_idxs = bools.nonzero()
            cs = counts_col[l_idx:r_idx]
            res += np.sum(cs[l_idxs][match_idxs] * cs[r_idxs][match_idxs])

        return int(res + np.sum(counts_col * counts_col - counts_col >> 1))

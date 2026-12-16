import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_3321_find_x_sum_of_all_k_long_subarrays_ii/python'))

import pytest

from Solution3321_FindXSumOfAllKLongSubarraysIi_Approach2 import Solution3321_FindXSumOfAllKLongSubarraysIi_Approach2


def test_example1():
    assert Solution3321_FindXSumOfAllKLongSubarraysIi_Approach2().findXSum([1, 1, 2, 2, 3, 4, 2, 3], 6, 2) == [6, 10, 12]


def test_example2():
    assert Solution3321_FindXSumOfAllKLongSubarraysIi_Approach2().findXSum([3, 8, 7, 8, 7, 5], 2, 2) == [11, 15, 15, 15, 12]

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1755_closest_subsequence_sum/python'))

import pytest

from Solution1755_ClosestSubsequenceSum_Approach2 import Solution1755_ClosestSubsequenceSum_Approach2


def test_example1():
    assert Solution1755_ClosestSubsequenceSum_Approach2().minAbsDifference([5, -7, 3, 5], 6) == 0


def test_example2():
    assert Solution1755_ClosestSubsequenceSum_Approach2().minAbsDifference([7, -9, 15, -2], -5) == 1


def test_example3():
    assert Solution1755_ClosestSubsequenceSum_Approach2().minAbsDifference([1, 2, 3], -7) == 7

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1477_find_two_non_overlapping_sub_arrays_each_with_target_sum/python'))

import pytest

from Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach3 import Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach3


def test_example1():
    assert Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach3().minSumOfLengths([3, 2, 2, 4, 3], 3) == 2


def test_example2():
    assert Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach3().minSumOfLengths([7, 3, 4, 7], 7) == 2


def test_example3():
    assert Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach3().minSumOfLengths([4, 3, 2, 6, 2, 3, 4], 6) == -1

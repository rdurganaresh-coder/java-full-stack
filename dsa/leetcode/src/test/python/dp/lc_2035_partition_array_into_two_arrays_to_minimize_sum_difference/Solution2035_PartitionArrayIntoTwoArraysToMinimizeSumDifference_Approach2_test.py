import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2035_partition_array_into_two_arrays_to_minimize_sum_difference/python'))

import pytest

from Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference_Approach2 import Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference_Approach2


def test_example1():
    assert Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference_Approach2().minimumDifference([3, 9, 7, 3]) == 2


def test_example2():
    assert Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference_Approach2().minimumDifference([-36, 36]) == 72


def test_example3():
    assert Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference_Approach2().minimumDifference([2, -1, 0, 4, -2, -9]) == 0

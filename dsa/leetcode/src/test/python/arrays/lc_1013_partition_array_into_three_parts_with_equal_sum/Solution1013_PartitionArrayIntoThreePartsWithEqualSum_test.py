import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1013_partition_array_into_three_parts_with_equal_sum/python'))

import pytest

from Solution1013_PartitionArrayIntoThreePartsWithEqualSum import Solution1013_PartitionArrayIntoThreePartsWithEqualSum


def test_example1():
    assert Solution1013_PartitionArrayIntoThreePartsWithEqualSum().canThreePartsEqualSum([0, 2, 1, -6, 6, -7, 9, 1, 2, 0, 1]) == True


def test_example2():
    assert Solution1013_PartitionArrayIntoThreePartsWithEqualSum().canThreePartsEqualSum([0, 2, 1, -6, 6, 7, 9, -1, 2, 0, 1]) == False


def test_example3():
    assert Solution1013_PartitionArrayIntoThreePartsWithEqualSum().canThreePartsEqualSum([3, 3, 6, 5, -2, 2, 5, 1, -9, 4]) == True

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3566_partition_array_into_two_equal_product_subsets/python'))

import pytest

from Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach1 import Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach1


def test_example1():
    assert Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach1().checkEqualPartitions([3, 1, 6, 8, 4], 24) == True


def test_example2():
    assert Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach1().checkEqualPartitions([2, 5, 3, 7], 15) == False

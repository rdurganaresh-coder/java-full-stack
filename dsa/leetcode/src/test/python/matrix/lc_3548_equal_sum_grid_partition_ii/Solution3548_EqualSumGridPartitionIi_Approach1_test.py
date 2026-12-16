import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_3548_equal_sum_grid_partition_ii/python'))

import pytest

from Solution3548_EqualSumGridPartitionIi_Approach1 import Solution3548_EqualSumGridPartitionIi_Approach1


def test_example1():
    assert Solution3548_EqualSumGridPartitionIi_Approach1().canPartitionGrid([[1, 4], [2, 3]]) == True


def test_example2():
    assert Solution3548_EqualSumGridPartitionIi_Approach1().canPartitionGrid([[1, 2], [3, 4]]) == True


def test_example3():
    assert Solution3548_EqualSumGridPartitionIi_Approach1().canPartitionGrid([[1, 2, 4], [2, 3, 5]]) == False


def test_example4():
    assert Solution3548_EqualSumGridPartitionIi_Approach1().canPartitionGrid([[4, 1, 8], [3, 2, 6]]) == False

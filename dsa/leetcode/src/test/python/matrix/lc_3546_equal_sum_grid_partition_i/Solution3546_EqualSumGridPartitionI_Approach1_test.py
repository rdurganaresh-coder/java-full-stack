import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_3546_equal_sum_grid_partition_i/python'))

import pytest

from Solution3546_EqualSumGridPartitionI_Approach1 import Solution3546_EqualSumGridPartitionI_Approach1


def test_example1():
    assert Solution3546_EqualSumGridPartitionI_Approach1().canPartitionGrid([[1, 4], [2, 3]]) == True


def test_example2():
    assert Solution3546_EqualSumGridPartitionI_Approach1().canPartitionGrid([[1, 3], [2, 4]]) == False

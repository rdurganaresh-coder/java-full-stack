import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2294_partition_array_such_that_maximum_difference_is_k/python'))

import pytest

from Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach2 import Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach2


def test_example1():
    assert Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach2().partitionArray([3, 6, 1, 2, 5], 2) == 2


def test_example2():
    assert Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach2().partitionArray([1, 2, 3], 1) == 2


def test_example3():
    assert Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach2().partitionArray([2, 2, 4, 5], 0) == 3

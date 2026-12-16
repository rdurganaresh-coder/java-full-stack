import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1689_partitioning_into_minimum_number_of_deci_binary_numbers/python'))

import pytest

from Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach1 import Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach1


def test_example1():
    assert Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach1().minPartitions('32') == 3


def test_example2():
    assert Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach1().minPartitions('82734') == 8


def test_example3():
    assert Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach1().minPartitions('27346209830709182346') == 9

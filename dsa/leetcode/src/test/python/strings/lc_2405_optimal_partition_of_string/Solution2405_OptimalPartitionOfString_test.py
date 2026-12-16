import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2405_optimal_partition_of_string/python'))

import pytest

from Solution2405_OptimalPartitionOfString import Solution2405_OptimalPartitionOfString


def test_example1():
    assert Solution2405_OptimalPartitionOfString().partitionString('abacaba') == 4


def test_example2():
    assert Solution2405_OptimalPartitionOfString().partitionString('ssssss') == 6

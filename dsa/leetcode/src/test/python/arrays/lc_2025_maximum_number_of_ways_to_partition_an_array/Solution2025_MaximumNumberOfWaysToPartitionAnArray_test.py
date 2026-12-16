import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2025_maximum_number_of_ways_to_partition_an_array/python'))

import pytest

from Solution2025_MaximumNumberOfWaysToPartitionAnArray import Solution2025_MaximumNumberOfWaysToPartitionAnArray


def test_example1():
    assert Solution2025_MaximumNumberOfWaysToPartitionAnArray().waysToPartition([2, -1, 2], 3) == 1


def test_example2():
    assert Solution2025_MaximumNumberOfWaysToPartitionAnArray().waysToPartition([0, 0, 0], 1) == 2


def test_example3():
    assert Solution2025_MaximumNumberOfWaysToPartitionAnArray().waysToPartition([22, 4, -25, -20, -15, 15, -16, 7, 19, -10, 0, -13, -14], -33) == 4

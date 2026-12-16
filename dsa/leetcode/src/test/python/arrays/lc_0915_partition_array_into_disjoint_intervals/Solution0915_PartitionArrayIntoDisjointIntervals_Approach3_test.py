import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0915_partition_array_into_disjoint_intervals/python'))

import pytest

from Solution0915_PartitionArrayIntoDisjointIntervals_Approach3 import Solution0915_PartitionArrayIntoDisjointIntervals_Approach3


def test_example1():
    assert Solution0915_PartitionArrayIntoDisjointIntervals_Approach3().partitionDisjoint([5, 0, 3, 8, 6]) == 3


def test_example2():
    assert Solution0915_PartitionArrayIntoDisjointIntervals_Approach3().partitionDisjoint([1, 1, 1, 0, 6, 12]) == 4

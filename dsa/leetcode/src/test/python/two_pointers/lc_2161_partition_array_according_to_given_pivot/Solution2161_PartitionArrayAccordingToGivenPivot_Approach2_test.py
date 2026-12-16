import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2161_partition_array_according_to_given_pivot/python'))

import pytest

from Solution2161_PartitionArrayAccordingToGivenPivot_Approach2 import Solution2161_PartitionArrayAccordingToGivenPivot_Approach2


def test_example1():
    assert Solution2161_PartitionArrayAccordingToGivenPivot_Approach2().pivotArray([9, 12, 5, 10, 14, 3, 10], 10) == [9, 5, 3, 10, 10, 12, 14]


def test_example2():
    assert Solution2161_PartitionArrayAccordingToGivenPivot_Approach2().pivotArray([-3, 4, 3, 2], 2) == [-3, 2, 4, 3]

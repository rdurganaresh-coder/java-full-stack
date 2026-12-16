import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3538_merge_operations_for_minimum_travel_time/python'))

import pytest

from Solution3538_MergeOperationsForMinimumTravelTime_Approach3 import Solution3538_MergeOperationsForMinimumTravelTime_Approach3


def test_example1():
    assert Solution3538_MergeOperationsForMinimumTravelTime_Approach3().minTravelTime(10, 4, 1, [0, 3, 8, 10], [5, 8, 3, 6]) == 62


def test_example2():
    assert Solution3538_MergeOperationsForMinimumTravelTime_Approach3().minTravelTime(5, 5, 1, [0, 1, 2, 3, 5], [8, 3, 9, 3, 3]) == 34

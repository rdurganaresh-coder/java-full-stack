import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1851_minimum_interval_to_include_each_query/python'))

import pytest

from Solution1851_MinimumIntervalToIncludeEachQuery_Approach1 import Solution1851_MinimumIntervalToIncludeEachQuery_Approach1


def test_example1():
    assert Solution1851_MinimumIntervalToIncludeEachQuery_Approach1().minInterval([[1, 4], [2, 4], [3, 6], [4, 4]], [2, 3, 4, 5]) == [3, 3, 1, 4]


def test_example2():
    assert Solution1851_MinimumIntervalToIncludeEachQuery_Approach1().minInterval([[2, 3], [2, 5], [1, 8], [20, 25]], [2, 19, 5, 22]) == [2, -1, 4, 6]

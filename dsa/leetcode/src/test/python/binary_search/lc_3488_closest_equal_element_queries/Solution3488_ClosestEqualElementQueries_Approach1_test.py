import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_3488_closest_equal_element_queries/python'))

import pytest

from Solution3488_ClosestEqualElementQueries_Approach1 import Solution3488_ClosestEqualElementQueries_Approach1


def test_example1():
    assert Solution3488_ClosestEqualElementQueries_Approach1().solveQueries([1, 3, 1, 4, 1, 3, 2], [0, 3, 5]) == [2, -1, 3]


def test_example2():
    assert Solution3488_ClosestEqualElementQueries_Approach1().solveQueries([1, 2, 3, 4], [0, 1, 2, 3]) == [-1, -1, -1, -1]

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1631_path_with_minimum_effort/python'))

import pytest

from Solution1631_PathWithMinimumEffort_Approach1 import Solution1631_PathWithMinimumEffort_Approach1


def test_example1():
    assert Solution1631_PathWithMinimumEffort_Approach1().minimumEffortPath([[1, 2, 2], [3, 8, 2], [5, 3, 5]]) == 2


def test_example2():
    assert Solution1631_PathWithMinimumEffort_Approach1().minimumEffortPath([[1, 2, 3], [3, 8, 4], [5, 3, 5]]) == 1


def test_example3():
    assert Solution1631_PathWithMinimumEffort_Approach1().minimumEffortPath([[1, 2, 1, 1, 1], [1, 2, 1, 2, 1], [1, 2, 1, 2, 1], [1, 2, 1, 2, 1], [1, 1, 1, 2, 1]]) == 0

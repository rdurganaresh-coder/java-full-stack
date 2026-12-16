import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/linked_list/lc_2058_find_the_minimum_and_maximum_number_of_nodes_between_critical/python'))

import pytest

from Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints_Approach2 import Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints_Approach2


def test_example1():
    assert Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints_Approach2().nodesBetweenCriticalPoints([3, 1]) == [-1, -1]


def test_example2():
    assert Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints_Approach2().nodesBetweenCriticalPoints([5, 3, 1, 2, 5, 1, 2]) == [1, 3]


def test_example3():
    assert Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints_Approach2().nodesBetweenCriticalPoints([1, 3, 2, 2, 3, 2, 2, 2, 7]) == [3, 3]

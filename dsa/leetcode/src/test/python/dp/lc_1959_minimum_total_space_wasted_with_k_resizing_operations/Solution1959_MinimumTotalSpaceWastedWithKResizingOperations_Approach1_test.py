import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1959_minimum_total_space_wasted_with_k_resizing_operations/python'))

import pytest

from Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach1 import Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach1


def test_example1():
    assert Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach1().minSpaceWastedKResizing([10, 20], 0) == 10


def test_example2():
    assert Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach1().minSpaceWastedKResizing([10, 20, 30], 1) == 10


def test_example3():
    assert Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach1().minSpaceWastedKResizing([10, 20, 15, 30, 20], 2) == 15

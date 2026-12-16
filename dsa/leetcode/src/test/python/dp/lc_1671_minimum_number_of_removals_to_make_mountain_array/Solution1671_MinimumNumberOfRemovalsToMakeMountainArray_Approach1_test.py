import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1671_minimum_number_of_removals_to_make_mountain_array/python'))

import pytest

from Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach1 import Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach1


def test_example1():
    assert Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach1().minimumMountainRemovals([1, 3, 1]) == 0


def test_example2():
    assert Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach1().minimumMountainRemovals([2, 1, 1, 5, 6, 2, 3, 1]) == 3

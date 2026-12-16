import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2855_minimum_right_shifts_to_sort_the_array/python'))

import pytest

from Solution2855_MinimumRightShiftsToSortTheArray import Solution2855_MinimumRightShiftsToSortTheArray


def test_example1():
    assert Solution2855_MinimumRightShiftsToSortTheArray().minimumRightShifts([3, 4, 5, 1, 2]) == 2


def test_example2():
    assert Solution2855_MinimumRightShiftsToSortTheArray().minimumRightShifts([1, 3, 5]) == 0


def test_example3():
    assert Solution2855_MinimumRightShiftsToSortTheArray().minimumRightShifts([2, 1, 4]) == -1

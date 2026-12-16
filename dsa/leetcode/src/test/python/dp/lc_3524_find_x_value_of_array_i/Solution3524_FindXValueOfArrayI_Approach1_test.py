import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3524_find_x_value_of_array_i/python'))

import pytest

from Solution3524_FindXValueOfArrayI_Approach1 import Solution3524_FindXValueOfArrayI_Approach1


def test_example1():
    assert Solution3524_FindXValueOfArrayI_Approach1().resultArray([1, 2, 3, 4, 5], 3) == [9, 2, 4]


def test_example2():
    assert Solution3524_FindXValueOfArrayI_Approach1().resultArray([1, 2, 4, 8, 16, 32], 4) == [18, 1, 2, 0]


def test_example3():
    assert Solution3524_FindXValueOfArrayI_Approach1().resultArray([1, 1, 2, 1, 1], 2) == [9, 6]

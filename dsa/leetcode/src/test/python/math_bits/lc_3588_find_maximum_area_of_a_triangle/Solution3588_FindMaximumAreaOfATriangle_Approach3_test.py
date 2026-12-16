import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3588_find_maximum_area_of_a_triangle/python'))

import pytest

from Solution3588_FindMaximumAreaOfATriangle_Approach3 import Solution3588_FindMaximumAreaOfATriangle_Approach3


def test_example1():
    assert Solution3588_FindMaximumAreaOfATriangle_Approach3().maxArea([[1, 1], [1, 2], [3, 2], [3, 3]]) == 2


def test_example2():
    assert Solution3588_FindMaximumAreaOfATriangle_Approach3().maxArea([[1, 1], [2, 2], [3, 3]]) == -1

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0910_smallest_range_ii/python'))

import pytest

from Solution0910_SmallestRangeIi_Approach1 import Solution0910_SmallestRangeIi_Approach1


def test_example1():
    assert Solution0910_SmallestRangeIi_Approach1().smallestRangeII([1], 0) == 0


def test_example2():
    assert Solution0910_SmallestRangeIi_Approach1().smallestRangeII([0, 10], 2) == 6


def test_example3():
    assert Solution0910_SmallestRangeIi_Approach1().smallestRangeII([1, 3, 6], 3) == 3

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0598_range_addition_ii/python'))

import pytest

from Solution0598_RangeAdditionIi import Solution0598_RangeAdditionIi


def test_example1():
    assert Solution0598_RangeAdditionIi().maxCount(3, 3, [[2, 2], [3, 3]]) == 4


def test_example2():
    assert Solution0598_RangeAdditionIi().maxCount(3, 3, [[2, 2], [3, 3], [3, 3], [3, 3], [2, 2], [3, 3], [3, 3], [3, 3], [2, 2], [3, 3], [3, 3], [3, 3]]) == 4


def test_example3():
    assert Solution0598_RangeAdditionIi().maxCount(3, 3, []) == 9

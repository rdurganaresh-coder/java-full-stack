import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0927_three_equal_parts/python'))

import pytest

from Solution0927_ThreeEqualParts import Solution0927_ThreeEqualParts


def test_example1():
    assert Solution0927_ThreeEqualParts().threeEqualParts([1, 0, 1, 0, 1]) == [0, 3]


def test_example2():
    assert Solution0927_ThreeEqualParts().threeEqualParts([1, 1, 0, 1, 1]) == [-1, -1]


def test_example3():
    assert Solution0927_ThreeEqualParts().threeEqualParts([1, 1, 0, 0, 1]) == [0, 2]

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0908_smallest_range_i/python'))

import pytest

from Solution0908_SmallestRangeI_Approach3 import Solution0908_SmallestRangeI_Approach3


def test_example1():
    assert Solution0908_SmallestRangeI_Approach3().smallestRangeI([1], 0) == 0


def test_example2():
    assert Solution0908_SmallestRangeI_Approach3().smallestRangeI([0, 10], 2) == 6


def test_example3():
    assert Solution0908_SmallestRangeI_Approach3().smallestRangeI([1, 3, 6], 3) == 0

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0952_largest_component_size_by_common_factor/python'))

import pytest

from Solution0952_LargestComponentSizeByCommonFactor import Solution0952_LargestComponentSizeByCommonFactor


def test_example1():
    assert Solution0952_LargestComponentSizeByCommonFactor().largestComponentSize([4, 6, 15, 35]) == 4


def test_example2():
    assert Solution0952_LargestComponentSizeByCommonFactor().largestComponentSize([20, 50, 9, 63]) == 2


def test_example3():
    assert Solution0952_LargestComponentSizeByCommonFactor().largestComponentSize([2, 3, 6, 7, 4, 12, 21, 39]) == 8

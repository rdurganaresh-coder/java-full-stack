import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0978_longest_turbulent_subarray/python'))

import pytest

from Solution0978_LongestTurbulentSubarray_Approach3 import Solution0978_LongestTurbulentSubarray_Approach3


def test_example1():
    assert Solution0978_LongestTurbulentSubarray_Approach3().maxTurbulenceSize([9, 4, 2, 10, 7, 8, 8, 1, 9]) == 5


def test_example2():
    assert Solution0978_LongestTurbulentSubarray_Approach3().maxTurbulenceSize([4, 8, 12, 16]) == 2


def test_example3():
    assert Solution0978_LongestTurbulentSubarray_Approach3().maxTurbulenceSize([100]) == 1

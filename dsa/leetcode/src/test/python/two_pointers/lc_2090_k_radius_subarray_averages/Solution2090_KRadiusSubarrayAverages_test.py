import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2090_k_radius_subarray_averages/python'))

import pytest

from Solution2090_KRadiusSubarrayAverages import Solution2090_KRadiusSubarrayAverages


def test_example1():
    assert Solution2090_KRadiusSubarrayAverages().getAverages([7, 4, 3, 9, 1, 8, 5, 2, 6], 3) == [-1, -1, -1, 5, 4, 4, -1, -1, -1]


def test_example2():
    assert Solution2090_KRadiusSubarrayAverages().getAverages([100000], 0) == [100000]


def test_example3():
    assert Solution2090_KRadiusSubarrayAverages().getAverages([8], 100000) == [-1]

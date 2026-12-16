import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3489_zero_array_transformation_iv/python'))

import pytest

from Solution3489_ZeroArrayTransformationIv_Approach2 import Solution3489_ZeroArrayTransformationIv_Approach2


def test_example1():
    assert Solution3489_ZeroArrayTransformationIv_Approach2().minZeroArray([2, 0, 2], [[0, 2, 1], [0, 2, 1], [1, 1, 3]]) == 2


def test_example2():
    assert Solution3489_ZeroArrayTransformationIv_Approach2().minZeroArray([4, 3, 2, 1], [[1, 3, 2], [0, 2, 1]]) == -1


def test_example3():
    assert Solution3489_ZeroArrayTransformationIv_Approach2().minZeroArray([1, 2, 3, 2, 1], [[0, 1, 1], [1, 2, 1], [2, 3, 2], [3, 4, 1], [4, 4, 1]]) == 4


def test_example4():
    assert Solution3489_ZeroArrayTransformationIv_Approach2().minZeroArray([1, 2, 3, 2, 6], [[0, 1, 1], [0, 2, 1], [1, 4, 2], [4, 4, 4], [3, 4, 1], [4, 4, 5]]) == 4

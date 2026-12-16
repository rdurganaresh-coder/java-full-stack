import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_3362_zero_array_transformation_iii/python'))

import pytest

from Solution3362_ZeroArrayTransformationIii_Approach2 import Solution3362_ZeroArrayTransformationIii_Approach2


def test_example1():
    assert Solution3362_ZeroArrayTransformationIii_Approach2().maxRemoval([2, 0, 2], [[0, 2], [0, 2], [1, 1]]) == 1


def test_example2():
    assert Solution3362_ZeroArrayTransformationIii_Approach2().maxRemoval([1, 1, 1, 1], [[1, 3], [0, 2], [1, 3], [1, 2]]) == 2


def test_example3():
    assert Solution3362_ZeroArrayTransformationIii_Approach2().maxRemoval([1, 2, 3, 4], [[0, 3]]) == -1

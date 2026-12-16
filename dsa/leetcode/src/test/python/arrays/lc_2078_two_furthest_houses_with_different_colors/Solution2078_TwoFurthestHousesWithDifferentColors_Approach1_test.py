import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2078_two_furthest_houses_with_different_colors/python'))

import pytest

from Solution2078_TwoFurthestHousesWithDifferentColors_Approach1 import Solution2078_TwoFurthestHousesWithDifferentColors_Approach1


def test_example1():
    assert Solution2078_TwoFurthestHousesWithDifferentColors_Approach1().maxDistance([1, 1, 1, 6, 1, 1, 1]) == 3


def test_example2():
    assert Solution2078_TwoFurthestHousesWithDifferentColors_Approach1().maxDistance([1, 8, 3, 8, 3]) == 4


def test_example3():
    assert Solution2078_TwoFurthestHousesWithDifferentColors_Approach1().maxDistance([0, 1]) == 1

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1840_maximum_building_height/python'))

import pytest

from Solution1840_MaximumBuildingHeight_Approach2 import Solution1840_MaximumBuildingHeight_Approach2


def test_example1():
    assert Solution1840_MaximumBuildingHeight_Approach2().maxBuilding(5, [[2, 1], [4, 1]]) == 2


def test_example2():
    assert Solution1840_MaximumBuildingHeight_Approach2().maxBuilding(6, []) == 5


def test_example3():
    assert Solution1840_MaximumBuildingHeight_Approach2().maxBuilding(10, [[5, 3], [2, 5], [7, 4], [10, 3]]) == 5

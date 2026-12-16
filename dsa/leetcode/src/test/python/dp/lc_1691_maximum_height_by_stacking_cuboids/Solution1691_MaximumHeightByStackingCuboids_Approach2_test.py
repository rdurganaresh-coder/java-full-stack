import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1691_maximum_height_by_stacking_cuboids/python'))

import pytest

from Solution1691_MaximumHeightByStackingCuboids_Approach2 import Solution1691_MaximumHeightByStackingCuboids_Approach2


def test_example1():
    assert Solution1691_MaximumHeightByStackingCuboids_Approach2().maxHeight([[50, 45, 20], [95, 37, 53], [45, 23, 12]]) == 190


def test_example2():
    assert Solution1691_MaximumHeightByStackingCuboids_Approach2().maxHeight([[38, 25, 45], [76, 35, 3]]) == 76


def test_example3():
    assert Solution1691_MaximumHeightByStackingCuboids_Approach2().maxHeight([[7, 11, 17], [7, 17, 11], [11, 7, 17], [11, 17, 7], [17, 7, 11], [17, 11, 7]]) == 102

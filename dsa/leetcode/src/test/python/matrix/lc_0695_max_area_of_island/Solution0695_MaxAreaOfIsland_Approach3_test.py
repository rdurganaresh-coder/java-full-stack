import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0695_max_area_of_island/python'))

import pytest

from Solution0695_MaxAreaOfIsland_Approach3 import Solution0695_MaxAreaOfIsland_Approach3


def test_example1():
    assert Solution0695_MaxAreaOfIsland_Approach3().maxAreaOfIsland([[0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0], [0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0], [0, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0], [0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 0, 0], [0, 1, 0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 0], [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0], [0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0], [0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0]]) == 6


def test_example2():
    assert Solution0695_MaxAreaOfIsland_Approach3().maxAreaOfIsland([[0, 0, 0, 0, 0, 0, 0, 0]]) == 0

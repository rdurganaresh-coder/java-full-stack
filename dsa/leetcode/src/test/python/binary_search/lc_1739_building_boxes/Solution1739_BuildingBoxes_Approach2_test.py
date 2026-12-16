import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1739_building_boxes/python'))

import pytest

from Solution1739_BuildingBoxes_Approach2 import Solution1739_BuildingBoxes_Approach2


def test_example1():
    assert Solution1739_BuildingBoxes_Approach2().minimumBoxes(3) == 3


def test_example2():
    assert Solution1739_BuildingBoxes_Approach2().minimumBoxes(4) == 3


def test_example3():
    assert Solution1739_BuildingBoxes_Approach2().minimumBoxes(10) == 6

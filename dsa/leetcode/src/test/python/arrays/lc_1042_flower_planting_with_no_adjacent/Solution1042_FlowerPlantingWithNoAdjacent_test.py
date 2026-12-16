import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1042_flower_planting_with_no_adjacent/python'))

import pytest

from Solution1042_FlowerPlantingWithNoAdjacent import Solution1042_FlowerPlantingWithNoAdjacent


def test_example1():
    assert Solution1042_FlowerPlantingWithNoAdjacent().gardenNoAdj(3, [[1, 2], [2, 3], [3, 1]]) == [1, 2, 3]


def test_example2():
    assert Solution1042_FlowerPlantingWithNoAdjacent().gardenNoAdj(4, [[1, 2], [3, 4]]) == [1, 2, 1, 2]


def test_example3():
    assert Solution1042_FlowerPlantingWithNoAdjacent().gardenNoAdj(4, [[1, 2], [2, 3], [3, 4], [4, 1], [1, 3], [2, 4]]) == [1, 2, 3, 4]

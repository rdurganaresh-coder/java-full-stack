import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0463_island_perimeter/python'))

import pytest

from Solution0463_IslandPerimeter import Solution0463_IslandPerimeter


def test_example1():
    assert Solution0463_IslandPerimeter().islandPerimeter([[0, 1, 0, 0], [1, 1, 1, 0], [0, 1, 0, 0], [1, 1, 0, 0]]) == 16


def test_example2():
    assert Solution0463_IslandPerimeter().islandPerimeter([[1]]) == 4


def test_example3():
    assert Solution0463_IslandPerimeter().islandPerimeter([[1, 0]]) == 4

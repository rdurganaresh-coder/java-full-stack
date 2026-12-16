import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2742_painting_the_walls/python'))

import pytest

from Solution2742_PaintingTheWalls_Approach1 import Solution2742_PaintingTheWalls_Approach1


def test_example1():
    assert Solution2742_PaintingTheWalls_Approach1().paintWalls([1, 2, 3, 2], [1, 2, 3, 2]) == 3


def test_example2():
    assert Solution2742_PaintingTheWalls_Approach1().paintWalls([2, 3, 4, 2], [1, 1, 1, 1]) == 4

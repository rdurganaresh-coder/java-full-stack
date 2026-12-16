import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0554_brick_wall/python'))

import pytest

from Solution0554_BrickWall import Solution0554_BrickWall


def test_example1():
    assert Solution0554_BrickWall().leastBricks([[1, 2, 2, 1], [3, 1, 2], [1, 3, 2], [2, 4], [3, 1, 2], [1, 3, 1, 1]]) == 2


def test_example2():
    assert Solution0554_BrickWall().leastBricks([[1], [1], [1]]) == 3

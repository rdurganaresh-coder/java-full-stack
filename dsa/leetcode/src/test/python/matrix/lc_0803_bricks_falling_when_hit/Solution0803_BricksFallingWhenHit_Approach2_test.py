import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0803_bricks_falling_when_hit/python'))

import pytest

from Solution0803_BricksFallingWhenHit_Approach2 import Solution0803_BricksFallingWhenHit_Approach2


def test_example1():
    assert Solution0803_BricksFallingWhenHit_Approach2().hitBricks([[1, 0, 0, 0], [1, 1, 1, 0]], [[1, 0]]) == [2]


def test_example2():
    assert Solution0803_BricksFallingWhenHit_Approach2().hitBricks([[1, 0, 0, 0], [1, 1, 0, 0]], [[1, 1], [1, 0]]) == [0, 0]

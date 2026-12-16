import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1377_frog_position_after_t_seconds/python'))

import pytest

from Solution1377_FrogPositionAfterTSeconds_Approach1 import Solution1377_FrogPositionAfterTSeconds_Approach1


def test_example1():
    assert Solution1377_FrogPositionAfterTSeconds_Approach1().frogPosition(7, [[1, 2], [1, 3], [1, 7], [2, 4], [2, 6], [3, 5]], 2, 4) == pytest.approx(0.16666666666666666, abs=1e-5)


def test_example2():
    assert Solution1377_FrogPositionAfterTSeconds_Approach1().frogPosition(7, [[1, 2], [1, 3], [1, 7], [2, 4], [2, 6], [3, 5]], 1, 7) == pytest.approx(0.3333333333333333, abs=1e-5)

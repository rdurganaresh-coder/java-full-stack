import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0688_knight_probability_in_chessboard/python'))

import pytest

from Solution0688_KnightProbabilityInChessboard_Approach3 import Solution0688_KnightProbabilityInChessboard_Approach3


def test_example1():
    assert Solution0688_KnightProbabilityInChessboard_Approach3().knightProbability(3, 2, 0, 0) == pytest.approx(0.0625, abs=1e-5)


def test_example2():
    assert Solution0688_KnightProbabilityInChessboard_Approach3().knightProbability(1, 0, 0, 0) == pytest.approx(1.0, abs=1e-5)

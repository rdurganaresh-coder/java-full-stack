import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3454_separate_squares_ii/python'))

import pytest

from Solution3454_SeparateSquaresIi_Approach1 import Solution3454_SeparateSquaresIi_Approach1


def test_example1():
    assert Solution3454_SeparateSquaresIi_Approach1().separateSquares([[0, 0, 1], [2, 2, 1]]) == pytest.approx(1.0, abs=1e-5)


def test_example2():
    assert Solution3454_SeparateSquaresIi_Approach1().separateSquares([[0, 0, 2], [1, 1, 1]]) == pytest.approx(1.0, abs=1e-5)

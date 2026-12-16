import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_3453_separate_squares_i/python'))

import pytest

from Solution3453_SeparateSquaresI_Approach2 import Solution3453_SeparateSquaresI_Approach2


def test_example1():
    assert Solution3453_SeparateSquaresI_Approach2().separateSquares([[0, 0, 1], [2, 2, 1]]) == pytest.approx(1.0, abs=1e-5)


def test_example2():
    assert Solution3453_SeparateSquaresI_Approach2().separateSquares([[0, 0, 2], [1, 1, 1]]) == pytest.approx(1.16667, abs=1e-5)

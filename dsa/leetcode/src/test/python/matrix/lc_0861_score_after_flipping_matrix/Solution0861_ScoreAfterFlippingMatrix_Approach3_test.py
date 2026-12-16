import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0861_score_after_flipping_matrix/python'))

import pytest

from Solution0861_ScoreAfterFlippingMatrix_Approach3 import Solution0861_ScoreAfterFlippingMatrix_Approach3


def test_example1():
    assert Solution0861_ScoreAfterFlippingMatrix_Approach3().matrixScore([[0, 0, 1, 1], [1, 0, 1, 0], [1, 1, 0, 0]]) == 39


def test_example2():
    assert Solution0861_ScoreAfterFlippingMatrix_Approach3().matrixScore([[0]]) == 1

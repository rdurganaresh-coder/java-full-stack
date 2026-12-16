import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1886_determine_whether_matrix_can_be_obtained_by_rotation/python'))

import pytest

from Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach1 import Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach1


def test_example1():
    assert Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach1().findRotation([[0, 1], [1, 0]], [[1, 0], [0, 1]]) == True


def test_example2():
    assert Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach1().findRotation([[0, 1], [1, 1]], [[1, 0], [0, 1]]) == False


def test_example3():
    assert Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach1().findRotation([[0, 0, 0], [0, 1, 0], [1, 1, 1]], [[1, 1, 1], [0, 1, 0], [0, 0, 0]]) == True

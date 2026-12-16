import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0782_transform_to_chessboard/python'))

import pytest

from Solution0782_TransformToChessboard_Approach2 import Solution0782_TransformToChessboard_Approach2


def test_example1():
    assert Solution0782_TransformToChessboard_Approach2().movesToChessboard([[0, 1, 1, 0], [0, 1, 1, 0], [1, 0, 0, 1], [1, 0, 0, 1]]) == 2


def test_example2():
    assert Solution0782_TransformToChessboard_Approach2().movesToChessboard([[0, 1], [1, 0]]) == 0


def test_example3():
    assert Solution0782_TransformToChessboard_Approach2().movesToChessboard([[1, 0], [1, 0]]) == -1

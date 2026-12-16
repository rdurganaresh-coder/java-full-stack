import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1091_shortest_path_in_binary_matrix/python'))

import pytest

from Solution1091_ShortestPathInBinaryMatrix_Approach1 import Solution1091_ShortestPathInBinaryMatrix_Approach1


def test_example1():
    assert Solution1091_ShortestPathInBinaryMatrix_Approach1().shortestPathBinaryMatrix([[0, 1], [1, 0]]) == 2


def test_example2():
    assert Solution1091_ShortestPathInBinaryMatrix_Approach1().shortestPathBinaryMatrix([[0, 0, 0], [1, 1, 0], [1, 1, 0]]) == 4


def test_example3():
    assert Solution1091_ShortestPathInBinaryMatrix_Approach1().shortestPathBinaryMatrix([[1, 0, 0], [1, 1, 0], [1, 1, 0]]) == -1

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_1632_rank_transform_of_a_matrix/python'))

import pytest

from Solution1632_RankTransformOfAMatrix_Approach1 import Solution1632_RankTransformOfAMatrix_Approach1


def test_example1():
    assert Solution1632_RankTransformOfAMatrix_Approach1().matrixRankTransform([[1, 2], [3, 4]]) == [[1, 2], [2, 3]]


def test_example2():
    assert Solution1632_RankTransformOfAMatrix_Approach1().matrixRankTransform([[7, 7], [7, 7]]) == [[1, 1], [1, 1]]


def test_example3():
    assert Solution1632_RankTransformOfAMatrix_Approach1().matrixRankTransform([[20, -21, 14], [-19, 4, 19], [22, -47, 24], [-19, 4, 19]]) == [[4, 2, 3], [1, 3, 4], [5, 1, 6], [1, 3, 4]]

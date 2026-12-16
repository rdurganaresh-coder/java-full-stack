import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1039_minimum_score_triangulation_of_polygon/python'))

import pytest

from Solution1039_MinimumScoreTriangulationOfPolygon_Approach1 import Solution1039_MinimumScoreTriangulationOfPolygon_Approach1


def test_example1():
    assert Solution1039_MinimumScoreTriangulationOfPolygon_Approach1().minScoreTriangulation([1, 2, 3]) == 6


def test_example2():
    assert Solution1039_MinimumScoreTriangulationOfPolygon_Approach1().minScoreTriangulation([3, 7, 4, 5]) == 144


def test_example3():
    assert Solution1039_MinimumScoreTriangulationOfPolygon_Approach1().minScoreTriangulation([1, 3, 1, 4, 1, 5]) == 13

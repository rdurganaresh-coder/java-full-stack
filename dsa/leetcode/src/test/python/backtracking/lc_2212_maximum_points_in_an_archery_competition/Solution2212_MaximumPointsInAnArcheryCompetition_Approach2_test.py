import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_2212_maximum_points_in_an_archery_competition/python'))

import pytest

from Solution2212_MaximumPointsInAnArcheryCompetition_Approach2 import Solution2212_MaximumPointsInAnArcheryCompetition_Approach2


def test_example1():
    assert Solution2212_MaximumPointsInAnArcheryCompetition_Approach2().maximumBobPoints(9, [1, 1, 0, 1, 0, 0, 2, 1, 0, 1, 2, 0]) == [0, 0, 0, 0, 1, 1, 0, 0, 1, 2, 3, 1]


def test_example2():
    assert Solution2212_MaximumPointsInAnArcheryCompetition_Approach2().maximumBobPoints(3, [0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 2]) == [0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0]

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3225_maximum_score_from_grid_operations/python'))

import pytest

from Solution3225_MaximumScoreFromGridOperations_Approach1 import Solution3225_MaximumScoreFromGridOperations_Approach1


def test_example1():
    assert Solution3225_MaximumScoreFromGridOperations_Approach1().maximumScore([[0, 0, 0, 0, 0], [0, 0, 3, 0, 0], [0, 1, 0, 0, 0], [5, 0, 0, 3, 0], [0, 0, 0, 0, 2]]) == 11


def test_example2():
    assert Solution3225_MaximumScoreFromGridOperations_Approach1().maximumScore([[10, 9, 0, 0, 15], [7, 1, 0, 8, 0], [5, 20, 0, 11, 0], [0, 0, 0, 1, 2], [8, 12, 1, 10, 3]]) == 94

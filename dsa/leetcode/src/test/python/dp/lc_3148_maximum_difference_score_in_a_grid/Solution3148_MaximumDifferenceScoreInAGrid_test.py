import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3148_maximum_difference_score_in_a_grid/python'))

import pytest

from Solution3148_MaximumDifferenceScoreInAGrid import Solution3148_MaximumDifferenceScoreInAGrid


def test_example1():
    assert Solution3148_MaximumDifferenceScoreInAGrid().maxScore([[9, 5, 7, 3], [8, 9, 6, 1], [6, 7, 14, 3], [2, 5, 3, 1]]) == 9


def test_example2():
    assert Solution3148_MaximumDifferenceScoreInAGrid().maxScore([[4, 3, 2], [3, 2, 1]]) == -1

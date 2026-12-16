import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2786_visit_array_positions_to_maximize_score/python'))

import pytest

from Solution2786_VisitArrayPositionsToMaximizeScore import Solution2786_VisitArrayPositionsToMaximizeScore


def test_example1():
    assert Solution2786_VisitArrayPositionsToMaximizeScore().maxScore([2, 3, 6, 1, 9, 2], 5) == 13


def test_example2():
    assert Solution2786_VisitArrayPositionsToMaximizeScore().maxScore([2, 4, 6, 8], 3) == 20

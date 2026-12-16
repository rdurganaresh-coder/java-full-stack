import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1227_airplane_seat_assignment_probability/python'))

import pytest

from Solution1227_AirplaneSeatAssignmentProbability_Approach2 import Solution1227_AirplaneSeatAssignmentProbability_Approach2


def test_example1():
    assert Solution1227_AirplaneSeatAssignmentProbability_Approach2().nthPersonGetsNthSeat(1) == pytest.approx(1.0, abs=1e-5)


def test_example2():
    assert Solution1227_AirplaneSeatAssignmentProbability_Approach2().nthPersonGetsNthSeat(2) == pytest.approx(0.5, abs=1e-5)

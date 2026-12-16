import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1344_angle_between_hands_of_a_clock/python'))

import pytest

from Solution1344_AngleBetweenHandsOfAClock_Approach1 import Solution1344_AngleBetweenHandsOfAClock_Approach1


def test_example1():
    assert Solution1344_AngleBetweenHandsOfAClock_Approach1().angleClock(12, 30) == 165


def test_example2():
    assert Solution1344_AngleBetweenHandsOfAClock_Approach1().angleClock(3, 30) == 75


def test_example3():
    assert Solution1344_AngleBetweenHandsOfAClock_Approach1().angleClock(3, 15) == pytest.approx(7.5, abs=1e-5)

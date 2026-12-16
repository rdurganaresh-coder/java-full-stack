import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2409_count_days_spent_together/python'))

import pytest

from Solution2409_CountDaysSpentTogether_Approach1 import Solution2409_CountDaysSpentTogether_Approach1


def test_example1():
    assert Solution2409_CountDaysSpentTogether_Approach1().countDaysTogether('08-15', '08-18', '08-16', '08-19') == 3


def test_example2():
    assert Solution2409_CountDaysSpentTogether_Approach1().countDaysTogether('10-01', '10-31', '11-01', '12-31') == 0

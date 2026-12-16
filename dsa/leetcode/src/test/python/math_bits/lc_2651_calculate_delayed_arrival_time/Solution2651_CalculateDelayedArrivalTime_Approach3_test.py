import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2651_calculate_delayed_arrival_time/python'))

import pytest

from Solution2651_CalculateDelayedArrivalTime_Approach3 import Solution2651_CalculateDelayedArrivalTime_Approach3


def test_example1():
    assert Solution2651_CalculateDelayedArrivalTime_Approach3().findDelayedArrivalTime(15, 5) == 20


def test_example2():
    assert Solution2651_CalculateDelayedArrivalTime_Approach3().findDelayedArrivalTime(13, 11) == 0

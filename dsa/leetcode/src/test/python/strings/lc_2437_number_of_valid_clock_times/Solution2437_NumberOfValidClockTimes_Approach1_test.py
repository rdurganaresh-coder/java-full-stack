import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2437_number_of_valid_clock_times/python'))

import pytest

from Solution2437_NumberOfValidClockTimes_Approach1 import Solution2437_NumberOfValidClockTimes_Approach1


def test_example1():
    assert Solution2437_NumberOfValidClockTimes_Approach1().countTime('?5:00') == 2


def test_example2():
    assert Solution2437_NumberOfValidClockTimes_Approach1().countTime('0?:0?') == 100


def test_example3():
    assert Solution2437_NumberOfValidClockTimes_Approach1().countTime('??:??') == 1440

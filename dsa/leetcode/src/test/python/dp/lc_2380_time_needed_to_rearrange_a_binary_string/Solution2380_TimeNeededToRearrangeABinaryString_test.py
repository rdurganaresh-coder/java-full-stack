import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2380_time_needed_to_rearrange_a_binary_string/python'))

import pytest

from Solution2380_TimeNeededToRearrangeABinaryString import Solution2380_TimeNeededToRearrangeABinaryString


def test_example1():
    assert Solution2380_TimeNeededToRearrangeABinaryString().secondsToRemoveOccurrences('0110101') == 4


def test_example2():
    assert Solution2380_TimeNeededToRearrangeABinaryString().secondsToRemoveOccurrences('11100') == 0

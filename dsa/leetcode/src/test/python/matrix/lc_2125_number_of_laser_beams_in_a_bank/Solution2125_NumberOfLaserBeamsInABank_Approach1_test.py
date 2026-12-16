import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2125_number_of_laser_beams_in_a_bank/python'))

import pytest

from Solution2125_NumberOfLaserBeamsInABank_Approach1 import Solution2125_NumberOfLaserBeamsInABank_Approach1


def test_example1():
    assert Solution2125_NumberOfLaserBeamsInABank_Approach1().numberOfBeams(['011001', '000000', '010100', '001000']) == 8


def test_example2():
    assert Solution2125_NumberOfLaserBeamsInABank_Approach1().numberOfBeams(['000', '111', '000']) == 0

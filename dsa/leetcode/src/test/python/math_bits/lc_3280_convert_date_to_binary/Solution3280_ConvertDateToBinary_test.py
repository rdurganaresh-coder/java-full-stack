import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3280_convert_date_to_binary/python'))

import pytest

from Solution3280_ConvertDateToBinary import Solution3280_ConvertDateToBinary


def test_example1():
    assert Solution3280_ConvertDateToBinary().convertDateToBinary('2080-02-29') == '100000100000-10-11101'


def test_example2():
    assert Solution3280_ConvertDateToBinary().convertDateToBinary('1900-01-01') == '11101101100-1-1'

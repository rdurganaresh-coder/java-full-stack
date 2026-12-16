import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0405_convert_a_number_to_hexadecimal/python'))

import pytest

from Solution0405_ConvertANumberToHexadecimal import Solution0405_ConvertANumberToHexadecimal


def test_example1():
    assert Solution0405_ConvertANumberToHexadecimal().toHex(26) == '1a'


def test_example2():
    assert Solution0405_ConvertANumberToHexadecimal().toHex(-1) == 'ffffffff'

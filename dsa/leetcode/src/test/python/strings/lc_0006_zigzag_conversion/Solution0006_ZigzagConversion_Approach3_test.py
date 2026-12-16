import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0006_zigzag_conversion/python'))

import pytest

from Solution0006_ZigzagConversion_Approach3 import Solution0006_ZigzagConversion_Approach3


def test_example1():
    assert Solution0006_ZigzagConversion_Approach3().convert('PAYPALISHIRING', 3) == 'PAHNAPLSIIGYIR'


def test_example2():
    assert Solution0006_ZigzagConversion_Approach3().convert('PAYPALISHIRING', 4) == 'PINALSIGYAHRPI'


def test_example3():
    assert Solution0006_ZigzagConversion_Approach3().convert('A', 1) == 'A'

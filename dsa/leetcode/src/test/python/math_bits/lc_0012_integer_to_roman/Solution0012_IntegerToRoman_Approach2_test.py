import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0012_integer_to_roman/python'))

import pytest

from Solution0012_IntegerToRoman_Approach2 import Solution0012_IntegerToRoman_Approach2


def test_example1():
    assert Solution0012_IntegerToRoman_Approach2().intToRoman(3749) == 'MMMDCCXLIX'


def test_example2():
    assert Solution0012_IntegerToRoman_Approach2().intToRoman(58) == 'LVIII'


def test_example3():
    assert Solution0012_IntegerToRoman_Approach2().intToRoman(1994) == 'MCMXCIV'

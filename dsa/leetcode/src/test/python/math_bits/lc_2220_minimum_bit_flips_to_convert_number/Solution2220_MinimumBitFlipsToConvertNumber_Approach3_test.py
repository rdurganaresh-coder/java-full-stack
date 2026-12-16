import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2220_minimum_bit_flips_to_convert_number/python'))

import pytest

from Solution2220_MinimumBitFlipsToConvertNumber_Approach3 import Solution2220_MinimumBitFlipsToConvertNumber_Approach3


def test_example1():
    assert Solution2220_MinimumBitFlipsToConvertNumber_Approach3().minBitFlips(10, 7) == 3


def test_example2():
    assert Solution2220_MinimumBitFlipsToConvertNumber_Approach3().minBitFlips(3, 4) == 3

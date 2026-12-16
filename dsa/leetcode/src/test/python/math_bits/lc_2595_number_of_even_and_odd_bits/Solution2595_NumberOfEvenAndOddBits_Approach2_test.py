import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2595_number_of_even_and_odd_bits/python'))

import pytest

from Solution2595_NumberOfEvenAndOddBits_Approach2 import Solution2595_NumberOfEvenAndOddBits_Approach2


def test_example1():
    assert Solution2595_NumberOfEvenAndOddBits_Approach2().evenOddBit(50) == [1, 2]


def test_example2():
    assert Solution2595_NumberOfEvenAndOddBits_Approach2().evenOddBit(2) == [0, 1]

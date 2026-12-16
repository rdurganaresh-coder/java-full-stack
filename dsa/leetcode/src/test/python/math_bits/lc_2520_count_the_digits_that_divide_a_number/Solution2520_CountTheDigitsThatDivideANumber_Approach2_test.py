import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2520_count_the_digits_that_divide_a_number/python'))

import pytest

from Solution2520_CountTheDigitsThatDivideANumber_Approach2 import Solution2520_CountTheDigitsThatDivideANumber_Approach2


def test_example1():
    assert Solution2520_CountTheDigitsThatDivideANumber_Approach2().countDigits(7) == 1


def test_example2():
    assert Solution2520_CountTheDigitsThatDivideANumber_Approach2().countDigits(121) == 2


def test_example3():
    assert Solution2520_CountTheDigitsThatDivideANumber_Approach2().countDigits(1248) == 4

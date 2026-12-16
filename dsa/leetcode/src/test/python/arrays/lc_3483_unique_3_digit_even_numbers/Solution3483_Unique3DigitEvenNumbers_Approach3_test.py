import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3483_unique_3_digit_even_numbers/python'))

import pytest

from Solution3483_Unique3DigitEvenNumbers_Approach3 import Solution3483_Unique3DigitEvenNumbers_Approach3


def test_example1():
    assert Solution3483_Unique3DigitEvenNumbers_Approach3().totalNumbers([1, 2, 3, 4]) == 12


def test_example2():
    assert Solution3483_Unique3DigitEvenNumbers_Approach3().totalNumbers([0, 2, 2]) == 2


def test_example3():
    assert Solution3483_Unique3DigitEvenNumbers_Approach3().totalNumbers([6, 6, 6]) == 1


def test_example4():
    assert Solution3483_Unique3DigitEvenNumbers_Approach3().totalNumbers([1, 3, 5]) == 0

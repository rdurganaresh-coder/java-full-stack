import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3591_check_if_any_element_has_prime_frequency/python'))

import pytest

from Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1 import Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1


def test_example1():
    assert Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1().checkPrimeFrequency([1, 2, 3, 4, 5, 4]) == True


def test_example2():
    assert Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1().checkPrimeFrequency([1, 2, 3, 4, 5]) == False


def test_example3():
    assert Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1().checkPrimeFrequency([2, 2, 2, 4, 4]) == True

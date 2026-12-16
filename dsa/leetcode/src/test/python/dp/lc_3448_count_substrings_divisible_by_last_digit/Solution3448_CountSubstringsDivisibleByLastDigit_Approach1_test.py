import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3448_count_substrings_divisible_by_last_digit/python'))

import pytest

from Solution3448_CountSubstringsDivisibleByLastDigit_Approach1 import Solution3448_CountSubstringsDivisibleByLastDigit_Approach1


def test_example1():
    assert Solution3448_CountSubstringsDivisibleByLastDigit_Approach1().countSubstrings('12936') == 11


def test_example2():
    assert Solution3448_CountSubstringsDivisibleByLastDigit_Approach1().countSubstrings('5701283') == 18


def test_example3():
    assert Solution3448_CountSubstringsDivisibleByLastDigit_Approach1().countSubstrings('1010101010') == 25

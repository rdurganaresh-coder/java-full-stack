import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_2048_next_greater_numerically_balanced_number/python'))

import pytest

from Solution2048_NextGreaterNumericallyBalancedNumber_Approach3 import Solution2048_NextGreaterNumericallyBalancedNumber_Approach3


def test_example1():
    assert Solution2048_NextGreaterNumericallyBalancedNumber_Approach3().nextBeautifulNumber(1) == 22


def test_example2():
    assert Solution2048_NextGreaterNumericallyBalancedNumber_Approach3().nextBeautifulNumber(1000) == 1333


def test_example3():
    assert Solution2048_NextGreaterNumericallyBalancedNumber_Approach3().nextBeautifulNumber(3000) == 3133

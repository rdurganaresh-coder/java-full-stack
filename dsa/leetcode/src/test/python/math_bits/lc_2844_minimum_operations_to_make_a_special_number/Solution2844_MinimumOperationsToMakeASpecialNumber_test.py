import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2844_minimum_operations_to_make_a_special_number/python'))

import pytest

from Solution2844_MinimumOperationsToMakeASpecialNumber import Solution2844_MinimumOperationsToMakeASpecialNumber


def test_example1():
    assert Solution2844_MinimumOperationsToMakeASpecialNumber().minimumOperations('2245047') == 2


def test_example2():
    assert Solution2844_MinimumOperationsToMakeASpecialNumber().minimumOperations('2908305') == 3


def test_example3():
    assert Solution2844_MinimumOperationsToMakeASpecialNumber().minimumOperations('10') == 1

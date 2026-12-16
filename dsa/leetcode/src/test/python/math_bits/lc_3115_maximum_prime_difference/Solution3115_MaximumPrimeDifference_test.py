import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3115_maximum_prime_difference/python'))

import pytest

from Solution3115_MaximumPrimeDifference import Solution3115_MaximumPrimeDifference


def test_example1():
    assert Solution3115_MaximumPrimeDifference().maximumPrimeDifference([4, 2, 9, 5, 3]) == 3


def test_example2():
    assert Solution3115_MaximumPrimeDifference().maximumPrimeDifference([4, 8, 2, 8]) == 0

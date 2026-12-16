import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0421_maximum_xor_of_two_numbers_in_an_array/python'))

import pytest

from Solution0421_MaximumXorOfTwoNumbersInAnArray import Solution0421_MaximumXorOfTwoNumbersInAnArray


def test_example1():
    assert Solution0421_MaximumXorOfTwoNumbersInAnArray().findMaximumXOR([3, 10, 5, 25, 2, 8]) == 28


def test_example2():
    assert Solution0421_MaximumXorOfTwoNumbersInAnArray().findMaximumXOR([14, 70, 53, 83, 49, 91, 36, 80, 92, 51, 66, 70]) == 127

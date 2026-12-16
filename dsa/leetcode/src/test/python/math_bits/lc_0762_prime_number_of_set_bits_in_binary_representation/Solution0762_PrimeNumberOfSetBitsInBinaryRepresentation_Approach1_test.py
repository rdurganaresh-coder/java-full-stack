import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0762_prime_number_of_set_bits_in_binary_representation/python'))

import pytest

from Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach1 import Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach1


def test_example1():
    assert Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach1().countPrimeSetBits(6, 10) == 4


def test_example2():
    assert Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach1().countPrimeSetBits(10, 15) == 5

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2601_prime_subtraction_operation/python'))

import pytest

from Solution2601_PrimeSubtractionOperation_Approach3 import Solution2601_PrimeSubtractionOperation_Approach3


def test_example1():
    assert Solution2601_PrimeSubtractionOperation_Approach3().primeSubOperation([4, 9, 6, 10]) == True


def test_example2():
    assert Solution2601_PrimeSubtractionOperation_Approach3().primeSubOperation([6, 8, 11, 12]) == True


def test_example3():
    assert Solution2601_PrimeSubtractionOperation_Approach3().primeSubOperation([5, 8, 3]) == False

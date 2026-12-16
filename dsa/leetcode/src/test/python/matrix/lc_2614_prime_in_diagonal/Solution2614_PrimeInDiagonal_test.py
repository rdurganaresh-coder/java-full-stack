import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2614_prime_in_diagonal/python'))

import pytest

from Solution2614_PrimeInDiagonal import Solution2614_PrimeInDiagonal


def test_example1():
    assert Solution2614_PrimeInDiagonal().diagonalPrime([[1, 2, 3], [5, 6, 7], [9, 10, 11]]) == 11


def test_example2():
    assert Solution2614_PrimeInDiagonal().diagonalPrime([[1, 2, 3], [5, 17, 7], [9, 11, 10]]) == 17

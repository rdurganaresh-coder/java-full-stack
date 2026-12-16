import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1175_prime_arrangements/python'))

import pytest

from Solution1175_PrimeArrangements_Approach2 import Solution1175_PrimeArrangements_Approach2


def test_example1():
    assert Solution1175_PrimeArrangements_Approach2().numPrimeArrangements(5) == 12


def test_example2():
    assert Solution1175_PrimeArrangements_Approach2().numPrimeArrangements(100) == 682289015

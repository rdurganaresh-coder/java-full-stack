import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2961_double_modular_exponentiation/python'))

import pytest

from Solution2961_DoubleModularExponentiation import Solution2961_DoubleModularExponentiation


def test_example1():
    assert sorted(map(repr, Solution2961_DoubleModularExponentiation().getGoodIndices([[2, 3, 3, 10], [3, 3, 3, 1], [6, 1, 1, 4]], 2))) == sorted(map(repr, [0, 2]))


def test_example2():
    assert sorted(map(repr, Solution2961_DoubleModularExponentiation().getGoodIndices([[39, 3, 1000, 1000]], 17))) == sorted(map(repr, []))

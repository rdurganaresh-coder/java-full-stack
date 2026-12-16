import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2935_maximum_strong_pair_xor_ii/python'))

import pytest

from Solution2935_MaximumStrongPairXorIi import Solution2935_MaximumStrongPairXorIi


def test_example1():
    assert Solution2935_MaximumStrongPairXorIi().maximumStrongPairXor([1, 2, 3, 4, 5]) == 7


def test_example2():
    assert Solution2935_MaximumStrongPairXorIi().maximumStrongPairXor([10, 100]) == 0


def test_example3():
    assert Solution2935_MaximumStrongPairXorIi().maximumStrongPairXor([500, 520, 2500, 3000]) == 1020

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0461_hamming_distance/python'))

import pytest

from Solution0461_HammingDistance import Solution0461_HammingDistance


def test_example1():
    assert Solution0461_HammingDistance().hammingDistance(1, 4) == 2


def test_example2():
    assert Solution0461_HammingDistance().hammingDistance(3, 1) == 1

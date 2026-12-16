import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0338_counting_bits/python'))

import pytest

from Solution0338_CountingBits_Approach1 import Solution0338_CountingBits_Approach1


def test_example1():
    assert Solution0338_CountingBits_Approach1().countBits(2) == [0, 1, 1]


def test_example2():
    assert Solution0338_CountingBits_Approach1().countBits(5) == [0, 1, 1, 2, 1, 2]

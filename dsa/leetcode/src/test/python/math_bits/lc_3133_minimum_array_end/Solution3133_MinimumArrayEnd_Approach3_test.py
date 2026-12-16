import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3133_minimum_array_end/python'))

import pytest

from Solution3133_MinimumArrayEnd_Approach3 import Solution3133_MinimumArrayEnd_Approach3


def test_example1():
    assert Solution3133_MinimumArrayEnd_Approach3().minEnd(3, 4) == 6


def test_example2():
    assert Solution3133_MinimumArrayEnd_Approach3().minEnd(2, 7) == 15

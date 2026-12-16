import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2429_minimize_xor/python'))

import pytest

from Solution2429_MinimizeXor_Approach3 import Solution2429_MinimizeXor_Approach3


def test_example1():
    assert Solution2429_MinimizeXor_Approach3().minimizeXor(3, 5) == 3


def test_example2():
    assert Solution2429_MinimizeXor_Approach3().minimizeXor(1, 12) == 3

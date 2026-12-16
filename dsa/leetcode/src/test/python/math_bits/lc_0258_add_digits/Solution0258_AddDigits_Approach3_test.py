import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0258_add_digits/python'))

import pytest

from Solution0258_AddDigits_Approach3 import Solution0258_AddDigits_Approach3


def test_example1():
    assert Solution0258_AddDigits_Approach3().addDigits(38) == 2


def test_example2():
    assert Solution0258_AddDigits_Approach3().addDigits(0) == 0

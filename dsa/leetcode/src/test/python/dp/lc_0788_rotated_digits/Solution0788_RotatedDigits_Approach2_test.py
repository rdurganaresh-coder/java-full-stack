import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0788_rotated_digits/python'))

import pytest

from Solution0788_RotatedDigits_Approach2 import Solution0788_RotatedDigits_Approach2


def test_example1():
    assert Solution0788_RotatedDigits_Approach2().rotatedDigits(10) == 4


def test_example2():
    assert Solution0788_RotatedDigits_Approach2().rotatedDigits(1) == 0


def test_example3():
    assert Solution0788_RotatedDigits_Approach2().rotatedDigits(2) == 1

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3270_find_the_key_of_the_numbers/python'))

import pytest

from Solution3270_FindTheKeyOfTheNumbers import Solution3270_FindTheKeyOfTheNumbers


def test_example1():
    assert Solution3270_FindTheKeyOfTheNumbers().generateKey(1, 10, 1000) == 0


def test_example2():
    assert Solution3270_FindTheKeyOfTheNumbers().generateKey(987, 879, 798) == 777


def test_example3():
    assert Solution3270_FindTheKeyOfTheNumbers().generateKey(1, 2, 3) == 1

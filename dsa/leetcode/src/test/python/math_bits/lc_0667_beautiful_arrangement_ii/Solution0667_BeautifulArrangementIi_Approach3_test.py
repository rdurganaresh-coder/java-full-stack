import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0667_beautiful_arrangement_ii/python'))

import pytest

from Solution0667_BeautifulArrangementIi_Approach3 import Solution0667_BeautifulArrangementIi_Approach3


def test_example1():
    assert Solution0667_BeautifulArrangementIi_Approach3().constructArray(3, 1) == [1, 2, 3]


def test_example2():
    assert Solution0667_BeautifulArrangementIi_Approach3().constructArray(3, 2) == [1, 3, 2]

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0474_ones_and_zeroes/python'))

import pytest

from Solution0474_OnesAndZeroes_Approach3 import Solution0474_OnesAndZeroes_Approach3


def test_example1():
    assert Solution0474_OnesAndZeroes_Approach3().findMaxForm(['10', '0001', '111001', '1', '0'], 5, 3) == 4


def test_example2():
    assert Solution0474_OnesAndZeroes_Approach3().findMaxForm(['10', '0', '1'], 1, 1) == 2

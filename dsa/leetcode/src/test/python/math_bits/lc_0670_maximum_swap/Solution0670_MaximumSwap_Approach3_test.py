import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0670_maximum_swap/python'))

import pytest

from Solution0670_MaximumSwap_Approach3 import Solution0670_MaximumSwap_Approach3


def test_example1():
    assert Solution0670_MaximumSwap_Approach3().maximumSwap(2736) == 7236


def test_example2():
    assert Solution0670_MaximumSwap_Approach3().maximumSwap(9973) == 9973

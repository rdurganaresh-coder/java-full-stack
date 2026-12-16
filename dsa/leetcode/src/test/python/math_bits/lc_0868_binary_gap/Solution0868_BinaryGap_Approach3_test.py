import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0868_binary_gap/python'))

import pytest

from Solution0868_BinaryGap_Approach3 import Solution0868_BinaryGap_Approach3


def test_example1():
    assert Solution0868_BinaryGap_Approach3().binaryGap(22) == 2


def test_example2():
    assert Solution0868_BinaryGap_Approach3().binaryGap(8) == 0


def test_example3():
    assert Solution0868_BinaryGap_Approach3().binaryGap(5) == 2

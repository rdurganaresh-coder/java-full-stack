import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0190_reverse_bits/python'))

import pytest

from Solution0190_ReverseBits_Approach2 import Solution0190_ReverseBits_Approach2


def test_example1():
    assert Solution0190_ReverseBits_Approach2().reverseBits(43261596) == 964176192


def test_example2():
    assert Solution0190_ReverseBits_Approach2().reverseBits(2147483644) == 1073741822

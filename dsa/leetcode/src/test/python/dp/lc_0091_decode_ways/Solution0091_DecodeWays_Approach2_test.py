import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0091_decode_ways/python'))

import pytest

from Solution0091_DecodeWays_Approach2 import Solution0091_DecodeWays_Approach2


def test_example1():
    assert Solution0091_DecodeWays_Approach2().numDecodings('12') == 2


def test_example2():
    assert Solution0091_DecodeWays_Approach2().numDecodings('226') == 3


def test_example3():
    assert Solution0091_DecodeWays_Approach2().numDecodings('06') == 0

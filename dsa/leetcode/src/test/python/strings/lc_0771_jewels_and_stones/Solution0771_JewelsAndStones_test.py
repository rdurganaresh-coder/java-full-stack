import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0771_jewels_and_stones/python'))

import pytest

from Solution0771_JewelsAndStones import Solution0771_JewelsAndStones


def test_example1():
    assert Solution0771_JewelsAndStones().numJewelsInStones('aA', 'aAAbbbb') == 3


def test_example2():
    assert Solution0771_JewelsAndStones().numJewelsInStones('z', 'ZZ') == 0

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0875_koko_eating_bananas/python'))

import pytest

from Solution0875_KokoEatingBananas_Approach3 import Solution0875_KokoEatingBananas_Approach3


def test_example1():
    assert Solution0875_KokoEatingBananas_Approach3().minEatingSpeed([3, 6, 7, 11], 8) == 4


def test_example2():
    assert Solution0875_KokoEatingBananas_Approach3().minEatingSpeed([30, 11, 23, 4, 20], 5) == 30


def test_example3():
    assert Solution0875_KokoEatingBananas_Approach3().minEatingSpeed([30, 11, 23, 4, 20], 6) == 23

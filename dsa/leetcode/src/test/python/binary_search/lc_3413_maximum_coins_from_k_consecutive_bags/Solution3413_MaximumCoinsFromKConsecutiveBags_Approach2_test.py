import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_3413_maximum_coins_from_k_consecutive_bags/python'))

import pytest

from Solution3413_MaximumCoinsFromKConsecutiveBags_Approach2 import Solution3413_MaximumCoinsFromKConsecutiveBags_Approach2


def test_example1():
    assert Solution3413_MaximumCoinsFromKConsecutiveBags_Approach2().maximumCoins([[8, 10, 1], [1, 3, 2], [5, 6, 4]], 4) == 10


def test_example2():
    assert Solution3413_MaximumCoinsFromKConsecutiveBags_Approach2().maximumCoins([[1, 10, 3]], 2) == 6

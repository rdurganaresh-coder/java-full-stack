import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0440_k_th_smallest_in_lexicographical_order/python'))

import pytest

from Solution0440_KThSmallestInLexicographicalOrder_Approach1 import Solution0440_KThSmallestInLexicographicalOrder_Approach1


def test_example1():
    assert Solution0440_KThSmallestInLexicographicalOrder_Approach1().findKthNumber(13, 2) == 10


def test_example2():
    assert Solution0440_KThSmallestInLexicographicalOrder_Approach1().findKthNumber(1, 1) == 1

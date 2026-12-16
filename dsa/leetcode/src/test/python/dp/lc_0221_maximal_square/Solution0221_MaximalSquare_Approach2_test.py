import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0221_maximal_square/python'))

import pytest

from Solution0221_MaximalSquare_Approach2 import Solution0221_MaximalSquare_Approach2


def test_example1():
    assert Solution0221_MaximalSquare_Approach2().maximalSquare([['1', '0', '1', '0', '0'], ['1', '0', '1', '1', '1'], ['1', '1', '1', '1', '1'], ['1', '0', '0', '1', '0']]) == 4


def test_example2():
    assert Solution0221_MaximalSquare_Approach2().maximalSquare([['0', '1'], ['1', '0']]) == 1


def test_example3():
    assert Solution0221_MaximalSquare_Approach2().maximalSquare([['0']]) == 0

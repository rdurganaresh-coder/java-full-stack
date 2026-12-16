import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0367_valid_perfect_square/python'))

import pytest

from Solution0367_ValidPerfectSquare_Approach3 import Solution0367_ValidPerfectSquare_Approach3


def test_example1():
    assert Solution0367_ValidPerfectSquare_Approach3().isPerfectSquare(16) == True


def test_example2():
    assert Solution0367_ValidPerfectSquare_Approach3().isPerfectSquare(14) == False

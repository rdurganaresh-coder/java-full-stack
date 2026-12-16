import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0069_sqrt_x/python'))

import pytest

from Solution0069_SqrtX_Approach3 import Solution0069_SqrtX_Approach3


def test_example1():
    assert Solution0069_SqrtX_Approach3().mySqrt(4) == 2


def test_example2():
    assert Solution0069_SqrtX_Approach3().mySqrt(8) == 2

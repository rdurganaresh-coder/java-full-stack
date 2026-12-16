import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2843_count_symmetric_integers/python'))

import pytest

from Solution2843_CountSymmetricIntegers_Approach3 import Solution2843_CountSymmetricIntegers_Approach3


def test_example1():
    assert Solution2843_CountSymmetricIntegers_Approach3().countSymmetricIntegers(1, 100) == 9


def test_example2():
    assert Solution2843_CountSymmetricIntegers_Approach3().countSymmetricIntegers(1200, 1230) == 4

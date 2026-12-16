import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0396_rotate_function/python'))

import pytest

from Solution0396_RotateFunction_Approach1 import Solution0396_RotateFunction_Approach1


def test_example1():
    assert Solution0396_RotateFunction_Approach1().maxRotateFunction([4, 3, 2, 6]) == 26


def test_example2():
    assert Solution0396_RotateFunction_Approach1().maxRotateFunction([100]) == 0

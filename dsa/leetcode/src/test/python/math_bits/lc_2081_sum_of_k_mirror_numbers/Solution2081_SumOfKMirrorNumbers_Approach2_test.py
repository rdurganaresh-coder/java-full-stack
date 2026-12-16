import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2081_sum_of_k_mirror_numbers/python'))

import pytest

from Solution2081_SumOfKMirrorNumbers_Approach2 import Solution2081_SumOfKMirrorNumbers_Approach2


def test_example1():
    assert Solution2081_SumOfKMirrorNumbers_Approach2().kMirror(2, 5) == 25


def test_example2():
    assert Solution2081_SumOfKMirrorNumbers_Approach2().kMirror(3, 7) == 499


def test_example3():
    assert Solution2081_SumOfKMirrorNumbers_Approach2().kMirror(7, 17) == 20379000

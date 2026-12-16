import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1187_make_array_strictly_increasing/python'))

import pytest

from Solution1187_MakeArrayStrictlyIncreasing_Approach2 import Solution1187_MakeArrayStrictlyIncreasing_Approach2


def test_example1():
    assert Solution1187_MakeArrayStrictlyIncreasing_Approach2().makeArrayIncreasing([1, 5, 3, 6, 7], [1, 3, 2, 4]) == 1


def test_example2():
    assert Solution1187_MakeArrayStrictlyIncreasing_Approach2().makeArrayIncreasing([1, 5, 3, 6, 7], [4, 3, 1]) == 2


def test_example3():
    assert Solution1187_MakeArrayStrictlyIncreasing_Approach2().makeArrayIncreasing([1, 5, 3, 6, 7], [1, 6, 3, 3]) == -1

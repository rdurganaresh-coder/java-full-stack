import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0798_smallest_rotation_with_highest_score/python'))

import pytest

from Solution0798_SmallestRotationWithHighestScore_Approach2 import Solution0798_SmallestRotationWithHighestScore_Approach2


def test_example1():
    assert Solution0798_SmallestRotationWithHighestScore_Approach2().bestRotation([2, 3, 1, 4, 0]) == 3


def test_example2():
    assert Solution0798_SmallestRotationWithHighestScore_Approach2().bestRotation([1, 3, 0, 2, 4]) == 0

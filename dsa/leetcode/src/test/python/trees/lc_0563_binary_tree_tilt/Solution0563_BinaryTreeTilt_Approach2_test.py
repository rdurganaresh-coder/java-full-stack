import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0563_binary_tree_tilt/python'))

import pytest

from Solution0563_BinaryTreeTilt_Approach2 import Solution0563_BinaryTreeTilt_Approach2


def test_example1():
    assert Solution0563_BinaryTreeTilt_Approach2().findTilt([1, 2, 3]) == 1


def test_example2():
    assert Solution0563_BinaryTreeTilt_Approach2().findTilt([4, 2, 9, 3, 5, None, 7]) == 15


def test_example3():
    assert Solution0563_BinaryTreeTilt_Approach2().findTilt([21, 7, 14, 1, 1, 2, 2, 3, 3]) == 9

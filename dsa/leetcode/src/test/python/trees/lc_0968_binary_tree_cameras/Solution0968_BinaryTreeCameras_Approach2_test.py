import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0968_binary_tree_cameras/python'))

import pytest

from Solution0968_BinaryTreeCameras_Approach2 import Solution0968_BinaryTreeCameras_Approach2


def test_example1():
    assert Solution0968_BinaryTreeCameras_Approach2().minCameraCover([0, 0, None, 0, 0]) == 1


def test_example2():
    assert Solution0968_BinaryTreeCameras_Approach2().minCameraCover([0, 0, None, 0, None, 0, None, None, 0]) == 2

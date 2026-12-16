import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0112_path_sum/python'))

import pytest

from Solution0112_PathSum_Approach3 import Solution0112_PathSum_Approach3


def test_example1():
    assert Solution0112_PathSum_Approach3().hasPathSum([5, 4, 8, 11, None, 13, 4, 7, 2, None, None, None, 1], 22) == True


def test_example2():
    assert Solution0112_PathSum_Approach3().hasPathSum([1, 2, 3], 5) == False


def test_example3():
    assert Solution0112_PathSum_Approach3().hasPathSum([], 0) == False

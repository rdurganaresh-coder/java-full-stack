import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0823_binary_trees_with_factors/python'))

import pytest

from Solution0823_BinaryTreesWithFactors import Solution0823_BinaryTreesWithFactors


def test_example1():
    assert Solution0823_BinaryTreesWithFactors().numFactoredBinaryTrees([2, 4]) == 3


def test_example2():
    assert Solution0823_BinaryTreesWithFactors().numFactoredBinaryTrees([2, 4, 5, 10]) == 7

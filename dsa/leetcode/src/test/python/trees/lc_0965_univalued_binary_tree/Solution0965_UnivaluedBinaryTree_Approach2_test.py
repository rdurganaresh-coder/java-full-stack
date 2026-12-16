import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0965_univalued_binary_tree/python'))

import pytest

from Solution0965_UnivaluedBinaryTree_Approach2 import Solution0965_UnivaluedBinaryTree_Approach2


def test_example1():
    assert Solution0965_UnivaluedBinaryTree_Approach2().isUnivalTree([1, 1, 1, 1, 1, None, 1]) == True


def test_example2():
    assert Solution0965_UnivaluedBinaryTree_Approach2().isUnivalTree([2, 2, 2, 5, 2]) == False

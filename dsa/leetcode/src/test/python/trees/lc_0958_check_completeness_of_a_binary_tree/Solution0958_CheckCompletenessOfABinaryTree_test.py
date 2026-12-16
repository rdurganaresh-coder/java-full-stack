import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0958_check_completeness_of_a_binary_tree/python'))

import pytest

from Solution0958_CheckCompletenessOfABinaryTree import Solution0958_CheckCompletenessOfABinaryTree


def test_example1():
    assert Solution0958_CheckCompletenessOfABinaryTree().isCompleteTree([1, 2, 3, 4, 5, 6]) == True


def test_example2():
    assert Solution0958_CheckCompletenessOfABinaryTree().isCompleteTree([1, 2, 3, 4, 5, None, 7]) == False

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1391_check_if_there_is_a_valid_path_in_a_grid/python'))

import pytest

from Solution1391_CheckIfThereIsAValidPathInAGrid_Approach3 import Solution1391_CheckIfThereIsAValidPathInAGrid_Approach3


def test_example1():
    assert Solution1391_CheckIfThereIsAValidPathInAGrid_Approach3().hasValidPath([[2, 4, 3], [6, 5, 2]]) == True


def test_example2():
    assert Solution1391_CheckIfThereIsAValidPathInAGrid_Approach3().hasValidPath([[1, 2, 1], [1, 2, 1]]) == False


def test_example3():
    assert Solution1391_CheckIfThereIsAValidPathInAGrid_Approach3().hasValidPath([[1, 1, 2]]) == False

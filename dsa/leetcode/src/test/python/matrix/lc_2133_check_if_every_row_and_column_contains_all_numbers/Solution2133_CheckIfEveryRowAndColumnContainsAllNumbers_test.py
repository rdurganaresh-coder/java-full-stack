import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2133_check_if_every_row_and_column_contains_all_numbers/python'))

import pytest

from Solution2133_CheckIfEveryRowAndColumnContainsAllNumbers import Solution2133_CheckIfEveryRowAndColumnContainsAllNumbers


def test_example1():
    assert Solution2133_CheckIfEveryRowAndColumnContainsAllNumbers().checkValid([[1, 2, 3], [3, 1, 2], [2, 3, 1]]) == True


def test_example2():
    assert Solution2133_CheckIfEveryRowAndColumnContainsAllNumbers().checkValid([[1, 1, 1], [1, 2, 3], [1, 2, 3]]) == False

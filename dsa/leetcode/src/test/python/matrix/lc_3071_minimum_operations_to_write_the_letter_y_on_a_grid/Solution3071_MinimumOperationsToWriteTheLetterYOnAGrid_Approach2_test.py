import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_3071_minimum_operations_to_write_the_letter_y_on_a_grid/python'))

import pytest

from Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid_Approach2 import Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid_Approach2


def test_example1():
    assert Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid_Approach2().minimumOperationsToWriteY([[1, 2, 2], [1, 1, 0], [0, 1, 0]]) == 3


def test_example2():
    assert Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid_Approach2().minimumOperationsToWriteY([[0, 1, 0, 1, 0], [2, 1, 0, 1, 2], [2, 2, 2, 0, 1], [2, 2, 2, 2, 2], [2, 1, 2, 2, 2]]) == 12

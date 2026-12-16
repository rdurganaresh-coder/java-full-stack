import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3228_maximum_number_of_operations_to_move_ones_to_the_end/python'))

import pytest

from Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach3 import Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach3


def test_example1():
    assert Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach3().maxOperations('1001101') == 4


def test_example2():
    assert Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach3().maxOperations('00111') == 0

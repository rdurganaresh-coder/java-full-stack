import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1020_number_of_enclaves/python'))

import pytest

from Solution1020_NumberOfEnclaves import Solution1020_NumberOfEnclaves


def test_example1():
    assert Solution1020_NumberOfEnclaves().numEnclaves([[0, 0, 0, 0], [1, 0, 1, 0], [0, 1, 1, 0], [0, 0, 0, 0]]) == 3


def test_example2():
    assert Solution1020_NumberOfEnclaves().numEnclaves([[0, 1, 1, 0], [0, 0, 1, 0], [0, 0, 1, 0], [0, 0, 0, 0]]) == 0

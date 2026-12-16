import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0057_insert_interval/python'))

import pytest

from Solution0057_InsertInterval_Approach3 import Solution0057_InsertInterval_Approach3


def test_example1():
    assert Solution0057_InsertInterval_Approach3().insert([[1, 3], [6, 9]], [2, 5]) == [[1, 5], [6, 9]]


def test_example2():
    assert Solution0057_InsertInterval_Approach3().insert([[1, 2], [3, 5], [6, 7], [8, 10], [12, 16]], [4, 8]) == [[1, 2], [3, 10], [12, 16]]

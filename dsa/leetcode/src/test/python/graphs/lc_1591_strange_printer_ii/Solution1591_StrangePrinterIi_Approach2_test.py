import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_1591_strange_printer_ii/python'))

import pytest

from Solution1591_StrangePrinterIi_Approach2 import Solution1591_StrangePrinterIi_Approach2


def test_example1():
    assert Solution1591_StrangePrinterIi_Approach2().isPrintable([[1, 1, 1, 1], [1, 2, 2, 1], [1, 2, 2, 1], [1, 1, 1, 1]]) == True


def test_example2():
    assert Solution1591_StrangePrinterIi_Approach2().isPrintable([[1, 1, 1, 1], [1, 1, 3, 3], [1, 1, 3, 4], [5, 5, 1, 4]]) == True


def test_example3():
    assert Solution1591_StrangePrinterIi_Approach2().isPrintable([[1, 2, 1], [2, 1, 2], [1, 2, 1]]) == False

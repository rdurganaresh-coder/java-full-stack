import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2194_cells_in_a_range_on_an_excel_sheet/python'))

import pytest

from Solution2194_CellsInARangeOnAnExcelSheet import Solution2194_CellsInARangeOnAnExcelSheet


def test_example1():
    assert Solution2194_CellsInARangeOnAnExcelSheet().cellsInRange('K1:L2') == ['K1', 'K2', 'L1', 'L2']


def test_example2():
    assert Solution2194_CellsInARangeOnAnExcelSheet().cellsInRange('A1:F1') == ['A1', 'B1', 'C1', 'D1', 'E1', 'F1']

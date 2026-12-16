import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0168_excel_sheet_column_title/python'))

import pytest

from Solution0168_ExcelSheetColumnTitle_Approach3 import Solution0168_ExcelSheetColumnTitle_Approach3


def test_example1():
    assert Solution0168_ExcelSheetColumnTitle_Approach3().convertToTitle(1) == 'A'


def test_example2():
    assert Solution0168_ExcelSheetColumnTitle_Approach3().convertToTitle(28) == 'AB'


def test_example3():
    assert Solution0168_ExcelSheetColumnTitle_Approach3().convertToTitle(701) == 'ZY'

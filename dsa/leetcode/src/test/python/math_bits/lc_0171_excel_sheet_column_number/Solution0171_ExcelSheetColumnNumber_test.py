import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0171_excel_sheet_column_number/python'))

import pytest

from Solution0171_ExcelSheetColumnNumber import Solution0171_ExcelSheetColumnNumber


def test_example1():
    assert Solution0171_ExcelSheetColumnNumber().titleToNumber('A') == 1


def test_example2():
    assert Solution0171_ExcelSheetColumnNumber().titleToNumber('AB') == 28


def test_example3():
    assert Solution0171_ExcelSheetColumnNumber().titleToNumber('ZY') == 701

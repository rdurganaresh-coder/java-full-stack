import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0664_strange_printer/python'))

import pytest

from Solution0664_StrangePrinter_Approach3 import Solution0664_StrangePrinter_Approach3


def test_example1():
    assert Solution0664_StrangePrinter_Approach3().strangePrinter('aaabbb') == 2


def test_example2():
    assert Solution0664_StrangePrinter_Approach3().strangePrinter('aba') == 2

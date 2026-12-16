import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0937_reorder_data_in_log_files/python'))

import pytest

from Solution0937_ReorderDataInLogFiles_Approach2 import Solution0937_ReorderDataInLogFiles_Approach2


def test_example1():
    assert Solution0937_ReorderDataInLogFiles_Approach2().reorderLogFiles(['dig1 8 1 5 1', 'let1 art can', 'dig2 3 6', 'let2 own kit dig', 'let3 art zero']) == ['let1 art can', 'let3 art zero', 'let2 own kit dig', 'dig1 8 1 5 1', 'dig2 3 6']


def test_example2():
    assert Solution0937_ReorderDataInLogFiles_Approach2().reorderLogFiles(['a1 9 2 3 1', 'g1 act car', 'zo4 4 7', 'ab1 off key dog', 'a8 act zoo']) == ['g1 act car', 'a8 act zoo', 'ab1 off key dog', 'a1 9 2 3 1', 'zo4 4 7']

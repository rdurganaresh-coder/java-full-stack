import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0442_find_all_duplicates_in_an_array/python'))

import pytest

from Solution0442_FindAllDuplicatesInAnArray_Approach2 import Solution0442_FindAllDuplicatesInAnArray_Approach2


def test_example1():
    assert Solution0442_FindAllDuplicatesInAnArray_Approach2().findDuplicates([4, 3, 2, 7, 8, 2, 3, 1]) == [2, 3]


def test_example2():
    assert Solution0442_FindAllDuplicatesInAnArray_Approach2().findDuplicates([1, 1, 2]) == [1]


def test_example3():
    assert Solution0442_FindAllDuplicatesInAnArray_Approach2().findDuplicates([1]) == []

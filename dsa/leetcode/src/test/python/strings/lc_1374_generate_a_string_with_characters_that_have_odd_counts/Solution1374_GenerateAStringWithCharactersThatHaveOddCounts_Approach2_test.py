import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1374_generate_a_string_with_characters_that_have_odd_counts/python'))

import pytest

from Solution1374_GenerateAStringWithCharactersThatHaveOddCounts_Approach2 import Solution1374_GenerateAStringWithCharactersThatHaveOddCounts_Approach2


def test_example1():
    assert Solution1374_GenerateAStringWithCharactersThatHaveOddCounts_Approach2().generateTheString(4) == 'pppz'


def test_example2():
    assert Solution1374_GenerateAStringWithCharactersThatHaveOddCounts_Approach2().generateTheString(2) == 'xy'


def test_example3():
    assert Solution1374_GenerateAStringWithCharactersThatHaveOddCounts_Approach2().generateTheString(7) == 'holasss'

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1668_maximum_repeating_substring/python'))

import pytest

from Solution1668_MaximumRepeatingSubstring_Approach1 import Solution1668_MaximumRepeatingSubstring_Approach1


def test_example1():
    assert Solution1668_MaximumRepeatingSubstring_Approach1().maxRepeating('ababc', 'ab') == 2


def test_example2():
    assert Solution1668_MaximumRepeatingSubstring_Approach1().maxRepeating('ababc', 'ba') == 1


def test_example3():
    assert Solution1668_MaximumRepeatingSubstring_Approach1().maxRepeating('ababc', 'ac') == 0

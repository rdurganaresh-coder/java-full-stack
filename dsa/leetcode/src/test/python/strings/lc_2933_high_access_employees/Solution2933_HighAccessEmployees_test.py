import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2933_high_access_employees/python'))

import pytest

from Solution2933_HighAccessEmployees import Solution2933_HighAccessEmployees


def test_example1():
    assert sorted(map(repr, Solution2933_HighAccessEmployees().findHighAccessEmployees([['a', '0549'], ['b', '0457'], ['a', '0532'], ['a', '0621'], ['b', '0540']]))) == sorted(map(repr, ['a']))


def test_example2():
    assert sorted(map(repr, Solution2933_HighAccessEmployees().findHighAccessEmployees([['d', '0002'], ['c', '0808'], ['c', '0829'], ['e', '0215'], ['d', '1508'], ['d', '1444'], ['d', '1410'], ['c', '0809']]))) == sorted(map(repr, ['c', 'd']))


def test_example3():
    assert sorted(map(repr, Solution2933_HighAccessEmployees().findHighAccessEmployees([['cd', '1025'], ['ab', '1025'], ['cd', '1046'], ['cd', '1055'], ['ab', '1124'], ['ab', '1120']]))) == sorted(map(repr, ['ab', 'cd']))

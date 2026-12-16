import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1138_alphabet_board_path/python'))

import pytest

from Solution1138_AlphabetBoardPath import Solution1138_AlphabetBoardPath


def test_example1():
    assert Solution1138_AlphabetBoardPath().alphabetBoardPath('leet') == 'DDR!UURRR!!DDD!'


def test_example2():
    assert Solution1138_AlphabetBoardPath().alphabetBoardPath('code') == 'RR!DDRR!UUL!R!'

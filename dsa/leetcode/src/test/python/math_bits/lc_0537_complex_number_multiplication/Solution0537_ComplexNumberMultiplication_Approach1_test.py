import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0537_complex_number_multiplication/python'))

import pytest

from Solution0537_ComplexNumberMultiplication_Approach1 import Solution0537_ComplexNumberMultiplication_Approach1


def test_example1():
    assert Solution0537_ComplexNumberMultiplication_Approach1().complexNumberMultiply('1+1i', '1+1i') == '0+2i'


def test_example2():
    assert Solution0537_ComplexNumberMultiplication_Approach1().complexNumberMultiply('1+-1i', '1+-1i') == '0+-2i'

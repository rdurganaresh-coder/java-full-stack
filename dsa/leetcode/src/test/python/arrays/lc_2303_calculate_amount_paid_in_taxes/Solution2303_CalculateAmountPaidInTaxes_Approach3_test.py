import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2303_calculate_amount_paid_in_taxes/python'))

import pytest

from Solution2303_CalculateAmountPaidInTaxes_Approach3 import Solution2303_CalculateAmountPaidInTaxes_Approach3


def test_example1():
    assert Solution2303_CalculateAmountPaidInTaxes_Approach3().calculateTax([[3, 50], [7, 10], [12, 25]], 10) == pytest.approx(2.65, abs=1e-5)


def test_example2():
    assert Solution2303_CalculateAmountPaidInTaxes_Approach3().calculateTax([[1, 0], [4, 25], [5, 50]], 2) == pytest.approx(0.25, abs=1e-5)


def test_example3():
    assert Solution2303_CalculateAmountPaidInTaxes_Approach3().calculateTax([[2, 50]], 0) == pytest.approx(0.0, abs=1e-5)

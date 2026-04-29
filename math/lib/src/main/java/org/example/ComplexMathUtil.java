package org.example;

import com.google.common.math.BigDecimalMath;
import org.apache.commons.math3.complex.Complex;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ComplexMathUtil {

    public static Complex fromBigDecimal(BigDecimal realPart, double imaginaryPart) {
        double realPartDouble = BigDecimalMath.roundToDouble(realPart, RoundingMode.DOWN);
        return new Complex(realPartDouble, imaginaryPart);
    }
}

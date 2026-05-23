package Util;

import java.text.DecimalFormat;

public class FormatUtil {
	private static final DecimalFormat df = new DecimalFormat("#,###");

	public static String formatCurrency(double value) {
		return "$ " + df.format(value);
	}
}

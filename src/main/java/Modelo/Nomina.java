package Modelo;

import java.util.Locale;

public class Nomina extends Empleado {

	public double getAuxilioTransporte() {
		if (getSalarioBasico() <= 3501810) {
			return ((249095 / 30.0) * getDias());
		}
		return 0;
	}

	public double getSalud() {
		return Double.parseDouble(String.format(Locale.US, "%.2f", (calcularSalario() * 0.04)));
	}

	public double getPension() {
		return Double.parseDouble(String.format(Locale.US, "%.2f", (calcularSalario() * 0.04)));
	}

	public double calcularSalario() {
		return Double.parseDouble(String.format(Locale.US, "%.2f", (getSalarioBasico() / 30) * (double) getDias()));
	}
}

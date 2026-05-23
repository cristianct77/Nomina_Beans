package Service;

import Modelo.Nomina;

public class NominaService {

	public double calcularSalario(Nomina nomina) {
		return nomina.calcularSalario();
	}

	public double calcularAuxilio(Nomina nomina) {
		return nomina.getAuxilioTransporte();
	}

	public double calcularSalud(Nomina nomina) {
		return nomina.getSalud();
	}

	public double calcularPension(Nomina nomina) {
		return nomina.getPension();
	}

	public double calcularTotal(Nomina nomina) {
		return calcularSalario(nomina) + calcularAuxilio(nomina) - calcularSalud(nomina) - calcularPension(nomina);
	}
}

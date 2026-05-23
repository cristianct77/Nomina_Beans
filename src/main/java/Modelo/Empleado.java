package Modelo;

public class Empleado extends Persona {

	private Double salarioBasico;
	private int dias;

	public Empleado() {
	}

	public Double getSalarioBasico() {
		return salarioBasico;
	}

	public int getDias() {
		return dias;
	}

	public void setSalarioBasico(Double salarioBasico) {
		this.salarioBasico = salarioBasico;
	}

	public void setDias(int dias) {
		this.dias = dias;
	}
}

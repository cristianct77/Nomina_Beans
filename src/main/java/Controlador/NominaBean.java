package Controlador;

import Modelo.Nomina;
import Repository.EmpleadoRepository;
import Service.NominaService;
import Util.FormatUtil;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import java.io.IOException;
import java.io.Serializable;

@Named("nominaBean")
@RequestScoped
public class NominaBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private String nombre;
	private String id;
	private Double salarioBasico;
	private int dias;

	private Nomina objetoModelo = new Nomina();
	private NominaService service = new NominaService();
	private EmpleadoRepository repository = new EmpleadoRepository();

	// Método que procesa y navega a resultado.xhtml
	public String calcular() {
		objetoModelo.setNombre(nombre);
		objetoModelo.setId(id);
		objetoModelo.setSalarioBasico(salarioBasico);
		objetoModelo.setDias(dias);

		try {
			repository.guardarEmpleado(objetoModelo);
		} catch (IOException e) {
			e.printStackTrace();
		}

		return "resultado";
	}

	// Métodos de negocio expuestos a la vista
	public double getSalario() {
		return service.calcularSalario(objetoModelo);
	}

	public double getAuxilio() {
		return service.calcularAuxilio(objetoModelo);
	}

	public double getSalud() {
		return service.calcularSalud(objetoModelo);
	}

	public double getPension() {
		return service.calcularPension(objetoModelo);
	}

	public double getTotal() {
		return service.calcularTotal(objetoModelo);
	}

	// Métodos formateados con FormatUtil
	public String getSalarioFormateado() {
		return FormatUtil.formatCurrency(getSalario());
	}

	public String getAuxilioFormateado() {
		return FormatUtil.formatCurrency(getAuxilio());
	}

	public String getSaludFormateado() {
		return FormatUtil.formatCurrency(getSalud());
	}

	public String getPensionFormateado() {
		return FormatUtil.formatCurrency(getPension());
	}

	public String getTotalFormateado() {
		return FormatUtil.formatCurrency(getTotal());
	}

	// Nuevo método para salario básico formateado
	public String getSalarioBasicoFormateado() {
		return FormatUtil.formatCurrency(objetoModelo.getSalarioBasico());
	}

	// Getters y Setters
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Double getSalarioBasico() {
		return salarioBasico;
	}

	public void setSalarioBasico(Double salarioBasico) {
		this.salarioBasico = salarioBasico;
	}

	public int getDias() {
		return dias;
	}

	public void setDias(int dias) {
		this.dias = dias;
	}

	public Nomina getObjetoModelo() {
		return objetoModelo;
	}
}

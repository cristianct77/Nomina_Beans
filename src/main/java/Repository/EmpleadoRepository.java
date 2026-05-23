package Repository;

import Modelo.Empleado;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoRepository {

	private static final String FILE_PATH = "empleados.json";
	private ObjectMapper mapper = new ObjectMapper();

	public void guardarEmpleado(Empleado empleado) throws IOException {
		List<Empleado> empleados = listarEmpleados();
		empleados.add(empleado);
		mapper.writeValue(new File(FILE_PATH), empleados);
	}

	public List<Empleado> listarEmpleados() throws IOException {
		File file = new File(FILE_PATH);
		if (!file.exists()) {
			return new ArrayList<>();
		}
		return mapper.readValue(file, mapper.getTypeFactory().constructCollectionType(List.class, Empleado.class));
	}
}

package tests.ple;

import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import ejercicio2.Datos2;
import us.lsi.gurobi.GurobiLp;
import us.lsi.gurobi.GurobiSolution;
import us.lsi.solve.AuxGrammar;

public class TestsE2 {

	public static void main(String[] args) throws IOException {
		Locale.setDefault(Locale.of("es", "ES"));
		for (Integer i : List.of(1,2,3)) {
			Datos2.iniDatos("datos_entrada/ejercicio2/DatosEntrada"+i+".txt");
			AuxGrammar.generate(Datos2.class,"modelos/Ejercicio2.lsi","lp/Ejercicio2-"+i+".lp");
			
			Optional<GurobiSolution> solution = GurobiLp.gurobi("lp/Ejercicio2-"+i+".lp");
			if (solution.isPresent()) {
				System.out.println(solution.get().toString((s,d)->d>0.));
			} else {
				System.out.println("\n\n*****Modelo sin solución****");
			}
		
		}
	}

}

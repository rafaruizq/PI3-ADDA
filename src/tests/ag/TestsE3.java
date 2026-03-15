package tests.ag;

import java.util.List;

import ejercicio3.Cromosoma3;
import us.lsi.ag.agchromosomes.AlgoritmoAG;
import us.lsi.ag.agstopping.StoppingConditionFactory;

public class TestsE3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AlgoritmoAG.POPULATION_SIZE = 500;  // aumentar si no se obtiene un optimo
		StoppingConditionFactory.NUM_GENERATIONS = 1000; // aumentar si no se obtiene un optim
		AlgoritmoAG.ELITISM_RATE  = 0.30;
		AlgoritmoAG.CROSSOVER_RATE = 0.8;
		AlgoritmoAG.MUTATION_RATE = 0.7;
		
		List.of(1,2,3).forEach(i -> { // indique los tests a realizar
			var cr = new Cromosoma3("datos_entrada/ejercicio3/DatosEntrada"+i+".txt");
			var ag = AlgoritmoAG.of(cr);
			ag.ejecuta();
			
			System.out.println("================================");
			System.out.println(ag.bestSolution());
			System.out.println("================================");
		});
	}

}

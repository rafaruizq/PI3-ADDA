package tests.ag;

import java.util.List;

import ejercicio4.Cromosoma4;
import us.lsi.ag.agchromosomes.AlgoritmoAG;
import us.lsi.ag.agstopping.StoppingConditionFactory;

public class TestsE4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AlgoritmoAG.ELITISM_RATE  = 0.005;
		AlgoritmoAG.CROSSOVER_RATE = 0.9;
		AlgoritmoAG.MUTATION_RATE = 0.6;

		AlgoritmoAG.POPULATION_SIZE = 1200;
		StoppingConditionFactory.NUM_GENERATIONS = 500;
		
		List.of(1,2,3).forEach(i -> {
			var cr = new Cromosoma4("datos_entrada/ejercicio4/DatosEntrada"+i+".txt");
			var ag = AlgoritmoAG.of(cr);
			ag.ejecuta();
		
			System.out.println("================================");
			System.out.println(ag.bestSolution());
			System.out.println("================================");
		});
		
	}

}

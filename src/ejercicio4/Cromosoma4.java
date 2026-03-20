package ejercicio4;

import java.util.List;

import us.lsi.ag.AuxiliaryAg;
import us.lsi.ag.PermutationData;
import us.lsi.ag.agchromosomes.Chromosomes.ChromosomeType;

public class Cromosoma4 implements PermutationData<Solucion4>{

	public Cromosoma4(String fichero) {
		Datos4.iniDatos(fichero);
	}
	
	@Override
	public Integer size() {
		return Datos4.N;
	}
	
	@Override
	public Solucion4 solution(List<Integer> cr) {
		return Solucion4.create(cr);
	}

	@Override
	public ChromosomeType type() {
		return ChromosomeType.Permutation;
	}
	
	@Override
	public Double fitnessFunction(List<Integer> cr) {
		int n = cr.size();
		double esfuerzo = 0., tiempo = 0., monumentosCons = 0., nonExisEdges = 0.;
		for (int i = 0; i < n-1; i++) {
			int v1 = cr.get(i);
			int v2 = cr.get((i+1)%n);
			
			if (Datos4.esfuerzo(v1,v2) < 1000) esfuerzo += Datos4.esfuerzo(v1,v2);
			else nonExisEdges += 1;
			
			tiempo += Datos4.tiempo(v1,v2);
			if (Datos4.sonMonumentos(v1,v2)) monumentosCons += 1;
		}
		double d1 = AuxiliaryAg.distanceToLeZero(tiempo - Datos4.maxTime);
		double d2 = AuxiliaryAg.distanceToGeZero(monumentosCons - 1);
		double d3 = AuxiliaryAg.distanceToEqZero(nonExisEdges);
		return - esfuerzo - 100000*(d1 + d2 + d3);
	}
}

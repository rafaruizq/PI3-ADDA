package ejercicio1;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import us.lsi.ag.AuxiliaryAg;
import us.lsi.ag.BinaryData;
import us.lsi.ag.agchromosomes.Chromosomes.ChromosomeType;
import us.lsi.common.Set2;
import us.lsi.math.Math2;

public class Cromosoma1 implements BinaryData<Solucion1> {
	public Cromosoma1(String file) {
		//TODO 
		Datos1.iniDatos(file);
	}

	@Override
	public ChromosomeType type() {
		// TODO Cromosoma de tipo binario
		return ChromosomeType.Binary;
	}
	
	@Override
	public Integer size() {
		// TODO Tantos genes como candidatos
		return Datos1.getNumCandidatos();
	}

	@Override
	public Double fitnessFunction(List<Integer> value) {
		// TODO Implementar segun el modelo
		Double rating = 0., costs = 0., incomp = 0., err = 0.;
		Set<String> qlt = new HashSet<>();
		for (int i = 0; i < size() ; i++) {
			if (value.get(i) > 0) {
				rating += Datos1.getValoracion(i);
				costs += Datos1.getSueldoMin(i);
				qlt.addAll(Datos1.getCualidades(i));
				for (int j = i + 1 ; j < value.size() ; j++) {
					if (value.get(j) > 0 && Datos1.getSonIncompatibles(i, j)) incomp += 10;
				}
			}
		}
		err += AuxiliaryAg.distanceToLeZero(costs - Datos1.getPresupuestoMax());
		err += AuxiliaryAg.distanceToEqZero((double) qlt.size() - Datos1.getNumCualidades());
		err += AuxiliaryAg.distanceToLeZero(incomp); 
		return rating -100000*err;
	}

	@Override
	public Solucion1 solution(List<Integer> value) {
		return Solucion1.create(value);
	}

}
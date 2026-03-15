package ejercicio3;

import java.util.List;

import us.lsi.ag.AuxiliaryAg;
import us.lsi.ag.RangeIntegerData;
import us.lsi.ag.agchromosomes.Chromosomes.ChromosomeType;

public class Cromosoma3 implements RangeIntegerData<Solucion3>{

	public Cromosoma3 (String linea) {
		Datos3.iniDatos(linea);
	}
	
	@Override
	public Integer size() {
		return Datos3.getNumElementos();
	}	
	
	@Override
	public Integer min(Integer i) {
		// Valores de 0 .. numContenedores-1 son contenedores reales.
		// El valor numContenedores se interpreta como "no colocado".
		return 0;
	}
	
	@Override
	public Integer max(Integer i) {
		// max es exclusivo: permitimos 0..numContenedores y numContenedores representa "no colocado"
		return Datos3.getNumContenedores() + 1;
	}
	
	@Override
	public Solucion3 solution(List<Integer> ls) {
		return Solucion3.create(ls);
	}	
	
	@Override
	public ChromosomeType type() {
		return ChromosomeType.RangeInteger;
	}
	
	@Override
	public Double fitnessFunction(List<Integer> ls) {
		int nCont = Datos3.getNumContenedores();
		int[] totalCapacity = new int[nCont];
		double incomp = 0.;
		for (int i = 0 ; i<ls.size() ; i++) {
			int v = ls.get(i);
			// Solo procesar si el elemento está colocado en un contenedor real
			if (v < nCont) {
				totalCapacity[v] += Datos3.getTamElemento(i);
				if (Datos3.getNoPuedeUbicarse(i, v)) incomp += 1;
			}
		}
		int fullContainers = 0;
		double notFullOrOversized = 0.;
		for (int i = 0 ; i<nCont ; i++) {
			if (totalCapacity[i] == Datos3.getTamContenedor(i)) fullContainers += 1;
			else notFullOrOversized += 1;
		}
		double d1 = AuxiliaryAg.distanceToEqZero(incomp);
		double d2 = AuxiliaryAg.distanceToEqZero(notFullOrOversized);
		return fullContainers - 10000*(d1 + d2);
	}
}
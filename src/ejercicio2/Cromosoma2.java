package ejercicio2;

import java.util.List;

import us.lsi.ag.AuxiliaryAg;
import us.lsi.ag.RangeIntegerData;
import us.lsi.ag.agchromosomes.Chromosomes.ChromosomeType;

public class Cromosoma2 implements RangeIntegerData<Solucion2> {

	public Cromosoma2(String linea) {
		Datos2.iniDatos(linea);
	}

	@Override
	public Integer size() {
		return Datos2.getNumProductos();
	}	
	
	@Override
	public Integer min(Integer i) {
		return 0;
	}
	
	@Override
	public Integer max(Integer i) {
		return Datos2.getUnidsSemanaProd(i);
	}

	@Override
	public Solucion2 solution(List<Integer> ls) {
		return Solucion2.create(ls);
	}
	
	@Override
	public ChromosomeType type() {
		return ChromosomeType.RangeInteger;
	}
	
	@Override
	public Double fitnessFunction(List<Integer> ls) {
		double revenue = 0., Tprod = 0., Telab = 0., err = 0.;
		for (int i = 0; i < ls.size(); i++) {
			int cant = ls.get(i);
			revenue += Datos2.getPrecioProd(i) * cant;
			Tprod += Datos2.getTiempoProdProd(i) * cant;
			Telab += Datos2.getTiempoElabProd(i) * cant;
			if (cant > Datos2.getUnidsSemanaProd(i)) err += 1;
		}
		double d1 = AuxiliaryAg.distanceToLeZero(Tprod - Datos2.getTiempoProdTotal());
		double d2 = AuxiliaryAg.distanceToLeZero(Telab - Datos2.getTiempoElabTotal());
		double d3 = AuxiliaryAg.distanceToEqZero(err);
		return revenue - 10000*(d1 + d2 + d3);
	}
}

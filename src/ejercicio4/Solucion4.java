package ejercicio4;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import us.lsi.common.List2;

public class Solucion4 {

    public static Solucion4 create(List<Integer> ls) {
        return new Solucion4(ls);
    }

    private String camino, txt;
    private Double totalTime, totalEffort;
    private Double avgTime, avgEffort, monCons;

    private Solucion4(List<Integer> ls) {
    	txt = "";
         List<Integer> aux = List2.addLast(ls, ls.getFirst());
        
    	camino = aux.stream().map(i -> Datos4.getVertex(i)+"")
        	.collect(Collectors.joining(" ->\n\t", "Recorrido:\n\t", ""));
        	int n = ls.size();
        totalTime = IntStream.range(0, n).mapToDouble(i -> Datos4.tiempo(ls.get(i), ls.get((i+1)%n))).sum(); // TODO tiempo total empleado
        avgTime = totalTime / Datos4.N;
        
        totalEffort = IntStream.range(0, n).mapToDouble(i -> Datos4.esfuerzo(ls.get(i), ls.get((i+1)%n))).sum(); // TODO esfuerzo total empleado
        avgEffort = totalEffort / Datos4.N;
        
        monCons = (double) IntStream.range(0, n).filter(i -> Datos4.sonMonumentos(ls.get(i), ls.get((i+1)%n))).count(); // TODO Nº de lugares con monumento consecutivos a otro con monumento
     }

	@Override
    public String toString() {
    	String s1 = String.format("\nTiempos (total/medio/maximo): %.1f / %.1f / %.1f", totalTime, avgTime, Datos4.maxTime);
    	String s2 = String.format("\nEsfuerzos (total/medio): %.1f / %.1f", totalEffort, avgEffort);
    	String s3 = String.format("\nNº de lugares con monumento consecutivos a otro con monumento: %d", monCons.intValue());
        return txt+camino+s1+s2+s3;
    }

}

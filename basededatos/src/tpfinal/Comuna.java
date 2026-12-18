package tpfinal;

import java.util.ArrayList;

public class Comuna {
	
	private String numerocomuna;
    private String nombreComuna;
    private int cantBarrios; 
    private ArrayList<Barrio> barrios = new ArrayList<>();
    
    public Comuna(String numeroComuna, String nombrecomuna) {
    	this.numerocomuna = numeroComuna;
    	this.nombreComuna =nombrecomuna;
	}

	public boolean esDeAtencionPrioritaria() {
    	int barriosPrioritarios=0;
    	for(Barrio p : barrios){
    		if(p.tieneCriticidad()) {
    			barriosPrioritarios++;
    		}
    	}
    	return (cantBarrios*0.5) <= barriosPrioritarios;
    }
	
	public int getCantidadBarriosCriticos() {
		int cantidad = 0;
		
		for(Barrio b : barrios) {
			
			if(b.tieneCriticidad()) {
				cantidad++;
			}
		}
		
		return cantidad;
	}

	public String getNumerocomuna() {
		return numerocomuna;
	}

	public void setNumerocomuna(String numerocomuna) {
		this.numerocomuna = numerocomuna;
	}

	public int getCantBarrios() {
		return cantBarrios;
	}

	public void setCantBarrios(int cantBarrios) {
		this.cantBarrios = cantBarrios;
	}

	public String getNombreComuna() {
		return nombreComuna;
	}

	public void setNombreComuna(String nombreComuna) {
		this.nombreComuna = nombreComuna;
	}

	public ArrayList<Barrio> getBarrios() {
		return this.barrios;
	}

	public int getCantidadBarrio() {
		return cantBarrios;
	}
}

package revisaociclo2;

public class circulo extends formasgeometricas {
	
	public double raio;
	
	circulo(double raioC){
		super("Circulo");
		this.raio = raioC;
	}
	
	public double calcularArea() {
		return(Math.PI*Math.pow(raio, 2));
	}
	
	public double calcularPerimetro() {
		return(2*Math.PI * raio);
	}
	

}

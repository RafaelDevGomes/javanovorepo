package revisaociclo2;

public abstract class formasgeometricas {
	
	protected String nomeForma;
	
	formasgeometricas(String nome){
	this.nomeForma = nome;
	}
	
	public double calcularArea() {
		
	}
	
	public double calcularPerimetro() {
		
	}
	
	public void exibirInfo() {
		System.out.println("Forma: " + this.nomeForma);
		System.out.println("Area: " + this.calcularArea());
		System.out.println("Perimetro: " + this.calcularPerimetro());
	}
	
	public static void main(String[] args) {
		
	}

}

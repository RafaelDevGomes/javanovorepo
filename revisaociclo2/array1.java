package revisaociclo2;
import java.util.*;

public class array1 {
	
	public static void main(String[] args) {
		ArrayList<String> palavras = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		
		String texto;
		
		do{
			System.out.println("Entre com uma palavra: ");
			texto = sc.nextLine(); // le numero
			if(texto.toUpperCase().equals("S"))
			break;
			
			palavras.add(texto);
			
		} while (true);
	    
		palavras.remove("java");
		System.out.println(palavras);
		
		palavras.set(0, "rafael");
		System.out.println(palavras);
		
		System.out.println("Limpando a lista..");
		palavras.clear();
		System.out.println(palavras);
		
	} 

}

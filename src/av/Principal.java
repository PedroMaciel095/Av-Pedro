package av;

public class Principal {

	public static void main(String[] args) {

		Ferrari f1 = new Ferrari();

		
		System.out.println("Ferrari 1 está : ");
		System.out.println();
		
		f1.ligar();
		System.out.println("--------1---------");
		f1.desligar();
		System.out.println("--------2---------");
		f1.manobrar();
		System.out.println("--------3---------");
		f1.engatar();
		System.out.println("--------4---------");
		f1.acelerar();
		System.out.println("--------5---------");
		f1.frear();

	}

}

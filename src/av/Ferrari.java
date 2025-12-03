package av;

public class Ferrari implements Veiculo{

	@Override
	public void ligar() {
		System.out.println("Ligando Ferrari");
	}

	@Override
	public void desligar() {
		System.out.println("Ferrari Desligando");
	}

	@Override
	public void manobrar() {
		System.out.println("Manobrando Ferrari");
	}

	@Override
	public void engatar() {
		System.out.println("Ferrari esta Engatando");
	}

	@Override
	public void acelerar() {
		System.out.println("Acelerando Ferrari");
	}

	@Override
	public void frear() {
		System.out.println("Ferrari esta Freando");
	}
}

package industria;

public class App {

	public static void main(String[] args) {
		MaquinaCorte maquinaCorte = new MaquinaCorte();
		
		maquinaCorte.setNomeMaquina("Traomontina turbo 2.0");
		maquinaCorte.setSetor("Corte");
		maquinaCorte.setStatus("Desligada");
		maquinaCorte.setTipoCorte("Serra");
		
		maquinaCorte.exibirDados();
		
		MaquinaSolda maquinaSolda = new MaquinaSolda();
		
		maquinaSolda.setNomeMaquina("Soldagem 4.0");
		maquinaSolda.setSetor("Soldagem");
		maquinaSolda.setStatus("Disponível");
		maquinaSolda.setTipoSolda("Eletro revertido");
		
		maquinaSolda.exibirDados();
		// TODO Auto-generated method stub

	}

}

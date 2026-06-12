package industria;

public class MaquinaSolda extends Maquina {
	private String tipoSolda;

	public String getTipoSolda() {
		return tipoSolda;
	}

	public void setTipoSolda(String tipoSolda) {
		if (tipoSolda != null && !tipoSolda.trim().isEmpty()) {
			
			this.tipoSolda = tipoSolda;
		} else {
			System.out.println("Tipo de solda inválido!");
		}
	}
	
	@Override
	public void exibirDados() {
		System.out.println("-------Máquina de solda--------\n");
		super.exibirDados();
		System.out.println("Tipo de solda: "+ tipoSolda);
	}
	
	

}

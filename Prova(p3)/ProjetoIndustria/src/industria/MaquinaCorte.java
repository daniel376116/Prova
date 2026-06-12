package industria;

public class MaquinaCorte extends Maquina {
	private String tipoCorte;

	public String getTipoCorte() {
		return tipoCorte;
	}

	public void setTipoCorte(String tipoCorte) {
		if (tipoCorte != null && !tipoCorte.trim().isEmpty()) {
			
			this.tipoCorte = tipoCorte;
		} else {
			System.out.println("Tipo de corte inválido!");
		}
	}
	
	@Override
	public void exibirDados() {
		System.out.println("-------Máquina de corte--------\n");
		super.exibirDados();
		System.out.println("Tipo do corte: "+ tipoCorte+"\n\n");
	}
	
	

}

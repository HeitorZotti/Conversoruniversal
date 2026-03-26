package Conversores;

public class ConversorGenerico {
	private double valorEntrada;
	private double valorSaida;
	private String unidadeOrigem;
	private String unidadeDestino;
	private String dataHora;
	
	public double getValorEntrada() {
		return valorEntrada;
	}

	public void setValorEntrada(double valorEntrada) {
		this.valorEntrada = valorEntrada;
	}

	public double getValorSaida() {
		return valorSaida;
	}

	public void setValorSaida(double valorSaida) {
		this.valorSaida = valorSaida;
	}

	public String getUnidadeOrigem() {
		return unidadeOrigem;
	}

	public void setUnidadeOrigem(String unidadeOrigem) {
		this.unidadeOrigem = unidadeOrigem;
	}

	public String getUnidadeDestino() {
		return unidadeDestino;
	}

	public void setUnidadeDestino(String unidadeDestino) {
		this.unidadeDestino = unidadeDestino;
	}

	public String getDataHora() {
		return dataHora;
	}

	public void setDataHora(String dataHora) {
		this.dataHora = dataHora;
	}

	
	public ConversorGenerico() {
	}

	public ConversorGenerico(double valorEntrada, String unidadeOrigem, String unidadeDestino, String dataHora) {
	    this.valorEntrada = valorEntrada;
	    this.unidadeOrigem = unidadeOrigem;
	    this.unidadeDestino = unidadeDestino;
	    this.dataHora = dataHora;
	}
	public void calcularConversao() {
	    System.out.println("Método genérico");
	}
}

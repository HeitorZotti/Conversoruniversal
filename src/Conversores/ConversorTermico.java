package Conversores;

public class ConversorTermico extends ConversorGenerico {
	public ConversorTermico() {
	    super();
	}

	public ConversorTermico(double valorEntrada, String unidadeOrigem, String unidadeDestino, String dataHora) {
	    super(valorEntrada, unidadeOrigem, unidadeDestino, dataHora);
	}
	@Override
	public void calcularConversao() {

	    double resultado = 0;

	    if (getUnidadeOrigem().equals("C") && getUnidadeDestino().equals("F")) {
	        resultado = (getValorEntrada() * 9/5) + 32;
	    } else if (getUnidadeOrigem().equals("C") && getUnidadeDestino().equals("K")) {
	        resultado = getValorEntrada() + 273.15;
	    } else if (getUnidadeOrigem().equals("F") && getUnidadeDestino().equals("C")) {
	        resultado = (getValorEntrada() - 32) * 5/9;
	    } else {
	        resultado = getUnidadeOrigem().equals("K") && getUnidadeDestino().equals("F")
	                ? (getValorEntrada() - 273.15) * 9/5 + 3 : 0;
	    }
	    
	    setValorSaida(resultado);
	}
}

package Conversores;

public class ConversorEnergetico extends ConversorGenerico {
	public ConversorEnergetico() {
	    super();
	}

	public ConversorEnergetico(double valorEntrada, String unidadeOrigem, String unidadeDestino, String dataHora) {
	    super(valorEntrada, unidadeOrigem, unidadeDestino, dataHora);
	}
	@Override
	public void calcularConversao() {

	    double resultado = 0;

	    if (getUnidadeOrigem().equals("J") && getUnidadeDestino().equals("CAL")) {
	        resultado = getValorEntrada() / 4.184;
	    } else if (getUnidadeOrigem().equals("CAL") && getUnidadeDestino().equals("J")) {
	        resultado = getValorEntrada() * 4.184;
	    } else if (getUnidadeOrigem().equals("J") && getUnidadeDestino().equals("V")) {
	        double cargaPadrao = 1; 
	        resultado = getValorEntrada() / cargaPadrao;
	    } else {
	        resultado = getUnidadeOrigem().equals("V") && getUnidadeDestino().equals("CAL")
	        ? (getValorEntrada() * 1) / 4.184 : 0;
	    }

	    setValorSaida(resultado);
	}
}

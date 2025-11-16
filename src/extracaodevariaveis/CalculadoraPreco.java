package extracaodevariaveis;

/**
 * EXERCÍCIO: Extração de Variáveis
 * 
 * PROBLEMA: A expressão no return é complexa e difícil de entender.
 * 
 * TAREFA: Extraia partes da expressão em variáveis com nomes descritivos.
 * 
 * DICA: Variáveis extraídas tornam o código mais legível e facilitam a depuração.
 */
public class CalculadoraPreco {

    public static final double taxaimposto = 5.0;

    public double calcularPrecoFinal(double precoBase, int quantidade, double taxaImposto) {
        double subTotal = precoBase * quantidade;
        double calculoImposto = subTotal * (1 + taxaImposto);
        double calculoDesconto = subTotal * 0.1;
        return calculoImposto - calculoDesconto + taxaimposto;
    }
    
    public boolean podeAplicarDesconto(double preco, int quantidade, boolean clienteVIP) {
        boolean comparaPrecoQte = preco > 100 && quantidade > 5;
        boolean comparaVipPreco = clienteVIP && preco > 50;
        return comparaPrecoQte || comparaVipPreco;
    }
}


import edu.br.imepac.Orcamento;
import edu.br.imepac.model.OrcamentoProxy;

import java.math.BigDecimal;

public static void main(String[] args) {

    Orcamento orcamento = new Orcamento(new BigDecimal("200"), new BigDecimal("0"));

    System.out.println("Primeira chamada (demora 2s)...");
    System.out.println("Desconto = " + orcamento.getDescontoOrcamento());

    System.out.println("Segunda chamada (demora 2s novamente)...");
    System.out.println("Desconto = " + orcamento.getDescontoOrcamento());

    // Agora usando o Proxy
    OrcamentoProxy proxy = new OrcamentoProxy(null, orcamento);

    System.out.println("\n--- Agora com Proxy ---");

    System.out.println("Primeira chamada (2s)...");
    System.out.println("Desconto = " + proxy.getDescontoOrcamento());

    System.out.println("Segunda chamada (instantânea)...");
    System.out.println("Desconto = " + proxy.getDescontoOrcamento());
}

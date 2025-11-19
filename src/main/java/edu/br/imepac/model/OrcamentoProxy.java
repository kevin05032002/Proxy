package edu.br.imepac.model;

import edu.br.imepac.Orcamento;

import java.math.BigDecimal;

public class OrcamentoProxy extends Orcamento {

    // valor que ficará no proxy (cache)
    private BigDecimal descontoOrcamento;

    // objeto original
    private Orcamento orcamento;

    // construtor
    public OrcamentoProxy(BigDecimal descontoOrcamento, Orcamento orcamento) {
        this.descontoOrcamento = descontoOrcamento;
        this.orcamento = orcamento;
    }

    // sobrescrevendo com cache
    @Override
    public BigDecimal getDescontoOrcamento() {
        if (descontoOrcamento == null) {
            this.descontoOrcamento = orcamento.getDescontoOrcamento();
        }
        return this.descontoOrcamento;
    }
}

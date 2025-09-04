package model;

import enums.FormaPgto;
import enums.FormaContrato;
import java.time.LocalDateTime;

public class Venda {
    private LocalDateTime dataVenda;
    private double valorVenda;
    private FormaContrato formaContrato;
    private FormaPgto formaPgto;
    private Cliente cliente;
    private Vendedor vendedor;
    private Veiculo veiculo;

    public LocalDateTime getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(LocalDateTime dataVenda) {
        this.dataVenda = dataVenda;
    }

    public double getValorVenda() {
        return valorVenda;
    }

    public void setValorVenda(double valorVenda) {
        this.valorVenda = valorVenda;
    }
    
    public FormaContrato getFormaContrato() {
        return formaContrato;
    }

    public void setFormaContrato(FormaContrato formaContrato) {
        this.formaContrato = formaContrato;
    }

    public FormaPgto getFormaPgto() {
        return formaPgto;
    }

    public void setFormaPgto(FormaPgto formaPgto) {
        this.formaPgto = formaPgto;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Vendedor getVendedor() {
        return vendedor;
    }

    public void setVendedor(Vendedor vendedor) {
        this.vendedor = vendedor;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }
    
                @Override
    public String toString() {
        return "cliente: " +valorVenda + "\nValor da Venda: " + valorVenda + "\nForma do Contrato: "+ valorVenda + "\nForma de Pagamento: " + valorVenda+ "\nCliente: "+valorVenda;
    }
}

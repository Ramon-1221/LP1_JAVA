package org.example;

public class cliente {
    private String nomeCliente = "Zilma";
    private Integer idadeCliente = 68;
    private String horaCliente = "10h30";

    private String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    private Integer getIdadeCliente() {
        return idadeCliente;
    }

    public void setIdadeCliente(Integer idadeCliente) {
        this.idadeCliente = idadeCliente;
    }

    private String getHoraCliente() {
        return horaCliente;
    }

    public void setHoraCliente(String horaCliente) {
        this.horaCliente = horaCliente;
    }

    public String sentar() {
        return "Zilma chegou ao salão e sentou na cadeira";
    }
    public String esperar() {
        return "Zilma esperou por 1h até a finalização do corte";
    }
    public String pagar() {
        return "Zilma pagou R$300 pelo corte";
    }

}

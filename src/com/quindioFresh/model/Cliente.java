package com.quindioFresh.model;

public class Cliente {
    private String nombreCliente;
    private String emailCliente;
    private String telefonoCliente;

    public Cliente(String nombreCliente, String emailCliente, String telefonoCliente) {
        this.nombreCliente = nombreCliente;
        this.emailCliente = emailCliente;
        this.telefonoCliente = telefonoCliente;
    }

    //Metodos GET
    public String getNombreCliente(){
        return nombreCliente;
    }

    public String getEmailCliente(){
        return emailCliente;
    }

    public String getTelefonoCliente(){
        return telefonoCliente;
    }

    //Metodos SET

    public void setNombreCliente(String nombreCliente){
        this.nombreCliente = nombreCliente;
    }

    public void setEmailCliente(String emailCliente){
        this.emailCliente = emailCliente;
    }

    public void setTelefonoCliente(String telefonoCliente){
        this.telefonoCliente = telefonoCliente;
    }

    @Override
    public String toString(){
        return nombreCliente + " - " + emailCliente + " - " + telefonoCliente;
    }

}

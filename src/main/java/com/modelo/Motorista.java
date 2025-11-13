
package com.modelo;


public class Motorista {
    private String nome;
    private String codigo;
    private String cnh; 
    private String setor;

    public Motorista() {
        nome = "";
        codigo = "";
        cnh = "";
        setor = "";
    }

    public Motorista(String nome, String codigo, String cnh, String setor) {
        this.nome = nome;
        this.codigo = codigo;
        this.cnh = cnh;
        this.setor = setor;
    }

    @Override
    public String toString() {
        return nome + "-" + cnh;
    }
    
    
    
    public String getNome(){return nome;}
    
    public void setNome(String nome){this.nome = nome;}
    
    public String getCodigo(){return codigo;}
    
    public void setCodigo(String codigo){this.codigo = codigo;}
    
    public String getCnh(){return cnh;}
    
    public void setCnh(String cnh){this.cnh = cnh;}
    
    public String getSetor(){return setor;}
    
    public void setSetor(String setor){ this.setor = setor;}
}

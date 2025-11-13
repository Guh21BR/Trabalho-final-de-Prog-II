/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.modelo;

import java.time.LocalDate;


public class Registro {
    private Motorista motorista;
    private Veiculo veiculo;
    private LocalDate retirada; 
    private LocalDate devolucao;

    public Registro() {
    }

    public Registro(Motorista motorista, Veiculo veiculo, LocalDate retirada, LocalDate devolucao) {
        this.motorista = motorista;
        this.veiculo = veiculo;
        this.retirada = retirada;
        this.devolucao = devolucao;
    }
    
    

    public Motorista getMotorista() {
        return motorista;
    }

    public void setMotorista(Motorista motorista) {
        this.motorista = motorista;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }

    public LocalDate getRetirada() {
        return retirada;
    }

    public void setRetirada(LocalDate retirada) {
        this.retirada = retirada;
    }

    public LocalDate getDevolucao() {
        return devolucao;
    }

    public void setDevolucao(LocalDate devolucao) {
        this.devolucao = devolucao;
    }
    
    
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aluguel_de_carro;

import com.dao.Dao;
import com.modelo.Motorista;
import com.modelo.Registro;
import com.modelo.Veiculo;
import java.io.IOException;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;


public class Tela_Registro {
    private Dao<Veiculo> daoVeiculo;
    
    private Dao<Motorista> daoMotorista;
    
    private Dao<Registro> daoRegistro;
    
    @FXML
    private ComboBox<Veiculo> veiculo;
    @FXML
    private ComboBox<Motorista> motorista;
    @FXML
    private DatePicker retirada;
    @FXML
    private DatePicker devolucao;
   
    
    @FXML
    public void initialize(){
        daoRegistro = new Dao<>(Registro.class);
        daoVeiculo = new Dao<>(Veiculo.class);
        daoMotorista = new Dao<>(Motorista.class);
        
        veiculo.setItems(FXCollections.observableArrayList(daoVeiculo.listarTodos()));
        motorista.setItems(FXCollections.observableArrayList(daoMotorista.listarTodos()));
        

    }
    
    @FXML
    public void gravar(){
    try{ 
        if (motorista.getValue()== null || veiculo.getValue() == null || retirada.getValue() == null || devolucao.getValue() == null){
           alerta("Preencha o campo !");
           return; 
            }
        Registro registro = new Registro(
                motorista.getValue(),
                veiculo.getValue(),
                retirada.getValue(),
                devolucao.getValue());
        
                daoRegistro.inserir(registro);
                mostrar_acerto("Cadastrado com sucesso !");
                limpar();
       }catch(Exception e){
           System.out.println("Erro ao retirar o veículo " + e.getMessage());
           e.printStackTrace();
       }
    }
    
    @FXML
    public void limpar(){
        veiculo.setValue(null);
        motorista.setValue(null);
        retirada.setValue(null);
        devolucao.setValue(null);
    }
    
    @FXML
    public void voltar() throws IOException{
        App.setRoot("menu");
    }
    
    public void alerta(String mensagem){
        Alert alert = new Alert (Alert.AlertType.ERROR);
           alert.setHeaderText(null);
           alert.setContentText(mensagem);
           alert.show();
    }
    
    public void mostrar_acerto(String mensagem){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.show();
    }
    
}

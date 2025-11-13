/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aluguel_de_carro;

import com.dao.Dao;
import com.modelo.Veiculo;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;

/**
 *
 * @author GustavoAgostinho
 */
public class Tela_Veiculo {
    Dao<Veiculo> dao;
    
    @FXML
    private TextField marca;
    @FXML
    private TextField modelo;
    @FXML
    private TextField placa;
    
    
    public void initialize(){
        dao = new Dao(Veiculo.class);
    }
    
    public void cadastrar(){
       try{ 
        if (marca.getText().isEmpty() || modelo.getText().isEmpty() || placa.getText().isEmpty()){
           alerta("Preencha o campo !");
           return; 
            }
        Veiculo veiculo = new Veiculo(
                marca.getText(),
                modelo.getText(),
                placa.getText());
        
       String placalocal = placa.getText();
       Veiculo local = dao.buscarPorChave("placa", placalocal);
       if(local != null && veiculo.getPlaca().equals(placalocal)){
           alerta("Já existe essa placa !");
           return;
       }
       
       dao.inserir(veiculo);
       mostrar_acerto("Veículo cadastrado com sucesso");
       limpar();
       
       }catch(Exception e){
           alerta("Erro ao cadastrar o veículo:" + e.getMessage());
           e.printStackTrace();
       }
     }
    
    public void limpar(){
        marca.clear();
        modelo.clear();
        placa.clear();
                
    }
    
    @FXML
    public void voltar() throws IOException{
        App.setRoot("menu");
    }
    
    public void alerta(String mensagem){
        Alert alert = new Alert (AlertType.ERROR);
           alert.setHeaderText(null);
           alert.setContentText(mensagem);
           alert.show();
    }
    
    public void mostrar_acerto(String mensagem){
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.show();
    }
    
}

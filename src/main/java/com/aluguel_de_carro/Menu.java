/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aluguel_de_carro;

import java.io.IOException;
import javafx.fxml.FXML;

/**
 *
 * @author GustavoAgostinho
 */
public class Menu {
    
    @FXML
    private void cadastro_motorista() throws IOException{
        App.setRoot("tela_motorista");
    }
    
    @FXML
    private void cadastro_veiculo() throws IOException{
        App.setRoot("tela_veiculo");
    }
    
    @FXML
    private void cadastro_usuario() throws IOException{
        App.setRoot("tela_usuario");
    }
    
    @FXML
    private void retirar_veiculo() throws IOException{
        App.setRoot("tela_registro");
    }
    
    @FXML
    private void tabela_historico() throws IOException{
        App.setRoot("tela_historico");
    }
    
    @FXML
    public void voltar() throws IOException{
        App.setRoot("tela_login");
    }
    
    @FXML
    public void historico_usuario() throws IOException{
        App.setRoot("historico_usuario");
    }
    
    @FXML
    public void historico_motorista() throws IOException{
        App.setRoot("historico_motorista");
    }
    
    @FXML
    public void historico_veiculos() throws IOException{
        App.setRoot("historico_veiculos");
    }
}

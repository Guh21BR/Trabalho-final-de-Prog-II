/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aluguel_de_carro;

import com.dao.Dao;
import com.modelo.Usuario;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

/**
 *
 * @author GustavoAgostinho
 */
public class Tela_Usuario {
    Dao<Usuario> dao;
    
    @FXML
    private TextField codigo;
    @FXML
    private TextField nome;
    @FXML
    private TextField login;
    @FXML
    private TextField senha;
    
    public void initialize(){
        dao = new Dao(Usuario.class);
    }
    
    public void cadastrar(){
      try{ 
        if (nome.getText().isEmpty() || codigo.getText().isEmpty() || login.getText().isEmpty()){
                alerta("Preencha o campo !");
           return; 
            }
        Usuario usuario = new Usuario(
                codigo.getText(),
                nome.getText(),
                login.getText(),
                senha.getText());
        
            String nomelocal = nome.getText();
            String codigolocal = codigo.getText();
            String loginlocal = login.getText();
            Usuario local = dao.buscarPorChave("nome", nomelocal);
            Usuario local2 = dao.buscarPorChave("codigo", codigolocal);
            Usuario local3 = dao.buscarPorChave("login", loginlocal);
            if(local != null && usuario.getNome().equals(nomelocal)){
                    alerta("Já existe esse nome !");
                    return;
                 }
            else if(local2 != null && usuario.getCodigo().equals(codigolocal)){
                    alerta("Já existe esse código !");
                    return;
                 }
            else if(local3 != null && usuario.getLogin().equals(loginlocal)){
                    alerta("Já existe esse login !");
                    return;
                 }
        
        dao.inserir(usuario);
        limpar();        
      }catch(Exception e){
        alerta("Erro ao cadastrar o veíuculo:" + e.getMessage());
           e.printStackTrace();
      }         
                
    }
    
    public void limpar(){
        codigo.clear();
        nome.clear();
        login.clear();
        senha.clear();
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

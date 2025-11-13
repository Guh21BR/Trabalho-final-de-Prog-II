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

public class Login {
    Dao<Usuario> daoLogin; 
    
    @FXML
    private TextField login;
    
    @FXML
    private TextField senha;
    
    
    public void initialize(){
        daoLogin = new Dao<>(Usuario.class);
    }
    
    public void entrar(){
      try{  
          if (login.getText().isEmpty() || senha.getText().isEmpty()){
                alerta("Preencha o campo para entrar no sistema !");
           return; 
            }
          
            String loginlocal = login.getText();
            String senhalocal = senha.getText();
          
            Usuario usuario = daoLogin.buscarPorChave("login", loginlocal);
    
       
            if (usuario != null && usuario.getSenha().equals(senhalocal))
            {
                menu();
            }
            else{
                alerta("Usuário não cadastrado !");
            }
           
      }catch(Exception e){
          alerta("Não foi possível entrar no sistema !" + e.getMessage());
      }
    }
    
      
    public void limpar(){
        login.clear();
        senha.clear();
    }
    
    public void alerta(String mensagem){
        Alert alert = new Alert (Alert.AlertType.ERROR);
           alert.setHeaderText(null);
           alert.setContentText(mensagem);
           alert.show();
    }
    
    public void menu() throws IOException{
        App.setRoot("menu");
    }
}

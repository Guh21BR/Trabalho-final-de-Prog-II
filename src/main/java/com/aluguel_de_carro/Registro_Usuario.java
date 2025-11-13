/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aluguel_de_carro;

import com.dao.Dao;
import com.modelo.Usuario;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

/**
 *
 * @author GustavoAgostinho
 */
public class Registro_Usuario {
    Dao<Usuario> daoUsuario;
    
    List<Usuario> usuario;
    
    @FXML
    private TableView<Usuario> tabelaUsuario; 
    
    
    
    @FXML
    private TableColumn<Usuario, String> colunaNome;
    
    @FXML
    private TableColumn<Usuario, String> colunaCodigo;
    
    @FXML
    private TableColumn<Usuario, String> colunaLogin;
    
    public void initialize(){
        daoUsuario = new Dao<>(Usuario.class);
        usuario = new ArrayList();
        usuario = daoUsuario.listarTodos();
        
        colunaNome.setCellValueFactory(u ->{
        return new SimpleStringProperty(u.getValue().getNome());
                        });
        
        colunaCodigo.setCellValueFactory(c ->{
        return new SimpleStringProperty(c.getValue().getCodigo());
                        });
        
        colunaLogin.setCellValueFactory(l ->{
        return new SimpleStringProperty(l.getValue().getLogin());
                        });
        
        tabelaUsuario.setItems(FXCollections.observableArrayList(usuario));
    }
    
    
    
    @FXML
    public void voltar() throws IOException{
        App.setRoot("menu");
    }
}

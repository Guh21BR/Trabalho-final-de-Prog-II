/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aluguel_de_carro;

import com.dao.Dao;
import com.modelo.Motorista;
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
public class Registro_Motorista {
    Dao<Motorista> daoMotorista;
    
    List<Motorista> motorista;
    
    @FXML
    private TableView<Motorista> tabelaMotorista; 
    
    @FXML
    private TableColumn<Motorista, String> colunaNome;
    
    @FXML
    private TableColumn<Motorista, String> colunaCodigo;
    
    @FXML
    private TableColumn<Motorista, String> colunaCnh;
    
    @FXML
    private TableColumn<Motorista, String> colunaSetor;
    
    
    
    public void initialize(){
        daoMotorista = new Dao<>(Motorista.class);
        motorista = new ArrayList();
        motorista = daoMotorista.listarTodos();
        
        colunaNome.setCellValueFactory(u ->{
        return new SimpleStringProperty(u.getValue().getNome());
                        });
        
        colunaCodigo.setCellValueFactory(c ->{
        return new SimpleStringProperty(c.getValue().getCodigo());
                        });
        
        colunaCnh.setCellValueFactory(l ->{
        return new SimpleStringProperty(l.getValue().getCnh());
                        });
        
        colunaSetor.setCellValueFactory(l ->{
        return new SimpleStringProperty(l.getValue().getSetor());
                        });
        
        
        tabelaMotorista.setItems(FXCollections.observableArrayList(motorista));
    }
    
    
    
    @FXML
    public void voltar() throws IOException{
        App.setRoot("menu");
    }
}

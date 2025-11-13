/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aluguel_de_carro;

import com.dao.Dao;
import com.modelo.Veiculo;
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
public class Registro_Veiculos {
    Dao<Veiculo> daoVeiculo;
    
    List<Veiculo> veiculo;
    
    @FXML
    private TableView<Veiculo> tabelaVeiculo; 
    
    @FXML
    private TableColumn<Veiculo, String> colunaMarca;
    
    @FXML
    private TableColumn<Veiculo, String> colunaModelo;
    
    @FXML
    private TableColumn<Veiculo, String> colunaPlaca;
    
    
    public void initialize(){
        daoVeiculo = new Dao<>(Veiculo.class);
        veiculo = new ArrayList();
        veiculo = daoVeiculo.listarTodos();
        
        colunaMarca.setCellValueFactory(u ->{
        return new SimpleStringProperty(u.getValue().getMarca());
                        });
        
        colunaModelo.setCellValueFactory(l ->{
        return new SimpleStringProperty(l.getValue().getModelo());
                        });
        
        colunaPlaca.setCellValueFactory(l ->{
        return new SimpleStringProperty(l.getValue().getPlaca());
                        });
        
        
        tabelaVeiculo.setItems(FXCollections.observableArrayList(veiculo));
    }
    
    
    
    @FXML
    public void voltar() throws IOException{
        App.setRoot("menu");
    }
}

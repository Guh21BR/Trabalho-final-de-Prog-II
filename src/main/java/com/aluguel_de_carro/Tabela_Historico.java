/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aluguel_de_carro;

import com.dao.Dao;
import com.modelo.Registro;
import com.modelo.Veiculo;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

/**
 *
 * @author GustavoAgostinho
 */
public class Tabela_Historico {
    
    private Dao<Veiculo> daoVeiculo;

    private Dao<Registro> daoRegistro;
    
    private List<Registro> registros;
    
    @FXML
    private TableView<Registro> tabelaRegistro; 
    
    @FXML
    private ComboBox<Veiculo> veiculo; 
    
    @FXML
    private TableColumn<Registro, String> colunaNome;
    @FXML
    private TableColumn<Registro, String> colunaCNH;
    @FXML
    private TableColumn<Registro, String> colunaVeiculo;
    @FXML
    private TableColumn<Registro, String> colunaPlaca;
    @FXML
    private TableColumn<Registro, LocalDate> colunaRetirada;
    @FXML
    private TableColumn<Registro, LocalDate> colunaDevolucao;
    
    @FXML
    public void initialize(){
        daoRegistro = new Dao<>(Registro.class);
        registros = new ArrayList();
        registros = daoRegistro.listarTodos();
        daoVeiculo = new Dao<>(Veiculo.class);
        
        veiculo.setItems(FXCollections.observableArrayList(daoVeiculo.listarTodos()));
    
        colunaNome.setCellValueFactory(n ->{
        return new SimpleStringProperty(n.getValue().getMotorista().getNome());
                                                });
        
        colunaCNH.setCellValueFactory(c ->{
            return new SimpleStringProperty(c.getValue().getMotorista().getCnh());
        });
        
        colunaVeiculo.setCellValueFactory(v ->{
            return new SimpleStringProperty(v.getValue().getVeiculo().getModelo());
        });
        
        colunaPlaca.setCellValueFactory(p ->{
            return new SimpleStringProperty(p.getValue().getVeiculo().getPlaca());
        });
        
        colunaRetirada.setCellValueFactory(r ->{
            return new SimpleObjectProperty(r.getValue().getRetirada());
                    });
        colunaDevolucao.setCellValueFactory( d-> {
            return new SimpleObjectProperty(d.getValue().getDevolucao());
        });
        
        tabelaRegistro.setItems(FXCollections.observableArrayList(registros));
        
    }
    
    @FXML
    public void atualizar(){
        registros = daoRegistro.filtrar("veiculo.placa", veiculo.getValue().getPlaca());
        tabelaRegistro.setItems(FXCollections.observableArrayList(registros));
    }
    
    @FXML
    public void voltar() throws IOException{
        App.setRoot("menu");
    }
}

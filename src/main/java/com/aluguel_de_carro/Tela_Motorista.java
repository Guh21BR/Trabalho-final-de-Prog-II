
package com.aluguel_de_carro;

import com.dao.Dao;
import com.modelo.Motorista;
import com.modelo.Veiculo;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;



public class Tela_Motorista {
    Dao<Motorista> dao;
    
    @FXML
    private TextField nome;
    @FXML
    private TextField codigo;
    @FXML
    private TextField cnh;
    @FXML
    private TextField setor;
    
    @FXML
    public void initialize(){
        dao = new Dao(Motorista.class);
    }
    
    @FXML
    public void cadastrar(){
        try{
           if (nome.getText().isEmpty() || codigo.getText().isEmpty() || cnh.getText().isEmpty()){
                alerta("Preencha o campo !");
           return; 
            }
            Motorista motorista = new Motorista(
                            nome.getText(),
                            codigo.getText(),
                            cnh.getText(),
                            setor.getText());
            
            String nomelocal = nome.getText();
            String codigolocal = codigo.getText();
            String cnhlocal = cnh.getText();
            Motorista local = dao.buscarPorChave("nome", nomelocal);
            Motorista local2 = dao.buscarPorChave("codigo", codigolocal);
            Motorista local3 = dao.buscarPorChave("cnh", cnhlocal);
            if(local != null && motorista.getNome().equals(nomelocal)){
                    alerta("Já existe esse nome !");
                    return;
                 }
            else if(local2 != null && motorista.getCodigo().equals(codigolocal)){
                    alerta("Já existe esse código !");
                    return;
                 }
            else if(local3 != null && motorista.getCnh().equals(cnhlocal)){
                    alerta("Já existe essa cnh !");
                    return;
                 }
                            
            dao.inserir(motorista);
            mostrar_acerto("Cadastrado com sucesso !");
            limpar();
        }catch(Exception e){
             alerta("Erro ao cadastrar o veíuculo:" + e.getMessage());
             e.printStackTrace();
        }
        
    }
    
    @FXML
    public void limpar(){
        nome.clear();
        codigo.clear();
        cnh.clear();
        setor.clear();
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

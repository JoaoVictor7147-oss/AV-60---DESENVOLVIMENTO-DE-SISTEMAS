package gui;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class viewcontroller {

	@FXML
	private Circle azul;
	@FXML
	private Circle amarelo;
	@FXML
	private Circle preto;
	@FXML
	private Circle vermei;
	@FXML
	private double azulx;
	@FXML
	private double amarelox;
	@FXML
	private double pretox;
	@FXML
	private double vermeix;
	@FXML
	private double azuly;
	@FXML	
	private double amareloy;
	@FXML
	private double pretoy;
	@FXML
	private double vermeiy;


	@FXML
	public void OnRightDirectionazul(ActionEvent e) {
		azul.setCenterX(azulx += 10);
	}
	@FXML
	public void OnRightDirectionamarelo(ActionEvent e) {
		amarelo.setCenterX(amarelox += 10);
	}
	@FXML
	public void OnRightDirectionpreto(ActionEvent e) {
		preto.setCenterX(pretox += 10);
	}
	@FXML
	public void OnRightDirectionvermei(ActionEvent e) {
		vermei.setCenterX(vermeix += 10);
	}

	@FXML
	public void OnLeftDirectionazul(ActionEvent e) {
		azul.setCenterX(azulx -= 10);
	}

	@FXML
	public void OnLeftDirectionamarelo(ActionEvent e) {
		amarelo.setCenterX(amarelox -= 10);
	}

	@FXML
	public void OnLeftDirectionpreto(ActionEvent e) {
		preto.setCenterX(pretox -= 10);
	}
	@FXML
	public void OnLeftDirectionvermei(ActionEvent e) {
		vermei.setCenterX (vermeix -= 10);
	}
	@FXML
	public void OnUpDirectionazul(ActionEvent e) {
		azul.setCenterY(azuly -= 10);
	}
	@FXML
	public void OnUpDirectionamarelo(ActionEvent e) {
		amarelo.setCenterY(amareloy -= 10);
	}
	@FXML
	public void OnUpDirectionpreto(ActionEvent e) {
		preto.setCenterY(pretoy -= 10);
	}
	@FXML
	public void OnUpDirectionvermei(ActionEvent e) {
		vermei.setCenterY(vermeiy -= 10);
	}
	@FXML
	public void OnDownDirectionazul(ActionEvent e) {
		azul.setCenterY(azuly += 10);
	}
	@FXML
	public void OnDownDirectionamarelo(ActionEvent e) {
		amarelo.setCenterY(amareloy += 10);
	}
	@FXML
	public void OnDownDirectionpreto(ActionEvent e) {
		preto.setCenterY(pretoy += 10);
	}
	@FXML
	public void OnDownDirectionvermei(ActionEvent e) {
		vermei.setCenterY(vermeiy += 10);
	}
	
	
	
	@FXML
	public void switchScene1(ActionEvent e) throws IOException {
		Parent parent = FXMLLoader.load(getClass().getResource("view1.fxml"));
		Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
		Scene scene = new Scene(parent);
		stage.setScene(scene);
		stage.show();
	}

	@FXML
	public void switchScene2(ActionEvent e) throws IOException {
		Parent parent = FXMLLoader.load(getClass().getResource("view2.fxml"));
		Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
		Scene scene = new Scene(parent);
		stage.setScene(scene);
		stage.show();
	}
	@FXML
	public void switchScene3(ActionEvent e) throws IOException {
		Parent parent = FXMLLoader.load(getClass().getResource("view3.fxml"));
		Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
		Scene scene = new Scene(parent);
		stage.setScene(scene);
		stage.show();
	}
	@FXML
	public void switchScene4(ActionEvent e) throws IOException {
		Parent parent = FXMLLoader.load(getClass().getResource("view4.fxml"));
		Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
		Scene scene = new Scene(parent);
		stage.setScene(scene);
		stage.show();
	}
}


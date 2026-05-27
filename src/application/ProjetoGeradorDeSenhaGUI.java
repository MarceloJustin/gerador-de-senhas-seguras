package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ProjetoGeradorDeSenhaGUI extends Application {

	@Override
	public void start(Stage palco) {
		palco.setTitle("Gerador de Senhas");

		Label etiquetaTamanhoDaSenha = new Label("Tamanho da Senha");
		TextField campoTamanhoSenha = new TextField();
		campoTamanhoSenha.setText("8"); // Sugestão tamanho de senha

		Label etiquetaSenhaGerada = new Label("Senha Gerada: ");
		TextField campoSenhaGerada = new TextField();
		campoSenhaGerada.setEditable(false);
		campoSenhaGerada.setStyle("-fx-text-fill: cyan; -fx-background-color: black;");

		Button botaoGerarSenha = new Button("Gerar Senha");
		botaoGerarSenha.setOnAction(e -> {
			int tamanhoSenha = Integer.parseInt(campoTamanhoSenha.getText()); // Pega o tamanho desejado
			String senha = ProjetoGeradorDeSenhas.gerarSenha(tamanhoSenha); // Gera a senha
			campoSenhaGerada.setText(senha);
		});
		
		VBox layout = new VBox(10, etiquetaTamanhoDaSenha, campoTamanhoSenha, botaoGerarSenha, etiquetaSenhaGerada, campoSenhaGerada);
		layout.setSpacing(10); // Configura espaçamento entre os componentes
		layout.setPadding(new Insets(10)); // Adicona uma espaçamento de 10 pixels em todas as bordas
		layout.setAlignment(Pos.CENTER);
		
		Scene cena = new Scene(layout, 300, 200);
		palco.setScene(cena);
		palco.show();
	}
	
	public static void main(String [] args) {
		launch(args);
	}
}

package com.kraemer.solid;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.kraemer.solid.dip.NotificacaoMensagem;
import com.kraemer.solid.isp.Impressao;
import com.kraemer.solid.lsp.Cachorro;
import com.kraemer.solid.lsp.Gato;
import com.kraemer.solid.lsp.SonsAnimais;
import com.kraemer.solid.ocp.CalculadoraDesconto;
import com.kraemer.solid.ocp.DescontoComum;
import com.kraemer.solid.ocp.DescontoVIP;
import com.kraemer.solid.srp.Usuario;
import com.kraemer.solid.srp.UsuarioRepository;

@SpringBootApplication
public class SolidApplication {

	public static void main(String[] args) {
		SpringApplication.run(SolidApplication.class, args);
		// salvarUsuarioSRP();
		// calcularDescontoOCP();
		// fazerSomLSP();
	    // imprimirISP(); 
		notificarDIP();
	}

	public static void salvarUsuarioSRP() {
		Usuario user = new Usuario("Lais", "lais@gmail.com");

		UsuarioRepository usuarioRepository = new UsuarioRepository();
		usuarioRepository.salvar(user);
	}

	public static void calcularDescontoOCP() {

		var calculadora = new CalculadoraDesconto();
		var valor = 200.00;

		System.out.println(calculadora.calcular(new DescontoComum(), valor));
		System.out.println(calculadora.calcular(new DescontoVIP(), valor));
	}

	public static void fazerSomLSP() {
		var sonsAnimais = new SonsAnimais();
		var animal = new Gato(); 
		sonsAnimais.fazerSons(animal);
	}

	public static void imprimirISP() {
		var impressao = new Impressao();
		impressao.printarTiposImpressoras();
	}

	public static void notificarDIP() {
		var notificacaoMensagem = new NotificacaoMensagem();
		notificacaoMensagem.enviarMensagem();
	}	

}

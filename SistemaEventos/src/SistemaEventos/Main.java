package SistemaEventos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Sistema sistema = new Sistema();
		
		int opcao;
		
		System.out.println("===Sistema de Eventos ===");
		
		// Cadastro de usuário
		System.out.println("Digite seu nome:");
	    String nome = sc.nextLine();
	    System.out.println("Bem-vindo, " + nome + "!");
	    
	    do {
	    	System.out.println("\n===== Menu ====");
	    	System.out.println("1 - Cadastrar evento");
	    	System.out.println("2 - Listar eventos");
	    	System.out.println("3 - ver status dos eventos");
	    	System.out.println("4 - Sair");
	    	
	    	opcao = sc.nextInt();
	    	sc.nextLine(); // limpar buffer
	    	switch (opcao){
	    	    // CADASTRAR EVENTO
	    	case 1:
	    		Evento novo = new Evento();
	    		System.out.println("Título do evento:");
	    		novo.titulo = sc.nextLine();
	    		System.out.println("Tipo (Workshop, Treinamento, etc)");
	    		novo.tipo= sc.nextLine();
	    		System.out.println("Local:");
                novo.local = sc.nextLine();
                DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
                System.out.println("horario: (dd/MM/yyyy HH:mm):");
                novo.horario = LocalDateTime.parse(sc.nextLine(),formato);
                System.out.println("organizador:");
                novo.organizador = sc.nextLine();
        
                sistema.eventos.add(novo);
                System.out.println("Evento cadastrado!");
                break;

            // LISTAR EVENTOS
            case 2:
                System.out.println("\n--- Lista de eventos ---");

                for (Evento e : sistema.eventos) {
                    System.out.println("Título: " + e.titulo);
                    System.out.println("Tipo: " + e.tipo);
                    System.out.println("Local: " + e.local);
                    System.out.println("horario: " + e.horario);
                    System.out.println("organizador: " + e.organizador);
                    System.out.println("----------------------");
                }
                break;

            // VER STATUS (Item importante da atividade)
            case 3:
                System.out.println("\n--- Status dos eventos ---");
                sistema.verificarEventos();
                break;

            case 4:
                System.out.println("Saindo do sistema...");
                break;

            default:
                System.out.println("Opção inválida");
        }

    } while (opcao != 4);

    sc.close();
	}
}
	    		
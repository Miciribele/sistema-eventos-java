package SistemaEventos;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Sistema {
	
	ArrayList<Evento> eventos = new ArrayList<>();
	
	public void verificarEventos() {
	
		LocalDateTime agora = LocalDateTime.now();
		
		for (Evento e : eventos) {
			
			if(e.horario.isBefore(agora)) {
				System.out.println("Já aconteceu: "+ e.titulo);
				
			} else { 
				System.out.println("Vai acontecer: "+ e.titulo);
			}
		}
		
	}
	

}

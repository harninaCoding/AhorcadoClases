package Cuarta;

public class Principal {
	public static void main(String[] args) {
		Enigma enigma = new Enigma();
		Acierto aciertos = new Acierto();
		Ahorcado ahorcado = new Ahorcado();

		enigma.sortearEnigma();
		aciertos.iniciarAciertos(enigma);
		boolean ganador = false;
		do {
			ahorcado.pedirLetra();
			if (!aciertos.comprobarLetra(enigma, ahorcado.getLetra())) {
				ahorcado.sumarFallos();
			}
			ganador = aciertos.comprobarGanador();
			aciertos.mostrarAciertos();
		} while (!ganador && ahorcado.comprobarPerdedor());
		if (ganador)
			System.out.println("enhorabuena");
		else
			System.out.println("lo siento has perdido");
	}
}

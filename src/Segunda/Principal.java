package Segunda;

public class Principal {
	public static void main(String[] args) {
		Palabra enigma = new Palabra();
		Palabra aciertos = new Palabra();
		Ahorcado ahorcado = new Ahorcado();

		enigma.sortearEnigma();
		aciertos.iniciarAciertos(enigma);
		boolean ganador = false;
		do {
			char letra = ahorcado.pedirLetra();
			if (!enigma.comprobarLetra(enigma, aciertos, letra)) {
				ahorcado.fallos = ahorcado.sumarFallos(ahorcado.fallos);
			}
			ganador = aciertos.comprobarGanador(aciertos);
			aciertos.mostrarAciertos(aciertos);
		} while (!ganador && ahorcado.comprobarPerdedor(ahorcado.fallos));
		if (ganador)
			System.out.println("enhorabuena");
		else
			System.out.println("lo siento has perdido");
	}
}

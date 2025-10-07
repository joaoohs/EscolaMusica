public class EscolaMusica {
    public static void main(String[] args) {
        System.out.println("Iniciar a Orquestra");

        InstrumentoMusical[] banda = new InstrumentoMusical[4];

        banda[0] = new ViolaoExercicio("Violão Clássico", "madeira", 6);
        banda[1] = new PianoExercicio("Piano de Cauda", "Madeira e Metal", 88);
        banda[2] = new BateriaExercicio("Bateria Acústica", "Madeira e Metal", 5);
        banda[3] = new SaxofoneExercicio("Saxofone", "Latão", "Alto");

        EscolaMusica escola = new EscolaMusica();

        escola.apresentar(banda);
        System.out.println();
        escola.contarInstrumentosPorTipo(banda);
    }

    public void apresentar(InstrumentoMusical[] banda) {
        System.out.println("A Orquestra vai começar");
        System.out.println("Afinação dos Instrumentos");

        for (InstrumentoMusical instrumento : banda) {
            instrumento.afinar();
        }
        System.out.println();

        System.out.println("Instrumentos começaram a tocar");
        for (InstrumentoMusical instrumento : banda) {
            instrumento.tocar();
        }
        System.out.println();
    }

    public void contarInstrumentosPorTipo(InstrumentoMusical[] instrumentos) {
        System.out.println("Estatítica da orquestra");

        int violoes = 0, pianos = 0, baterias = 0, saxofones = 0, outros = 0;

        for (InstrumentoMusical instrumento : instrumentos) {
            if (instrumento instanceof ViolaoExercicio) {
                violoes++;
            } else if (instrumento instanceof PianoExercicio) {
                pianos++;
            } else if (instrumento instanceof BateriaExercicio) {
                baterias++;
            } else if (instrumento instanceof SaxofoneExercicio) {
                saxofones++;
            } else {
                outros++;
            }
        }


        System.out.println("Total de instrumentos: " + instrumentos.length);
        System.out.println("Violões: " + violoes);
        System.out.println("Pianos: " + pianos);
        System.out.println("Baterias: " + baterias);
        System.out.println("Saxofones: " + saxofones);
        System.out.println("Outros" + outros);

    }
}
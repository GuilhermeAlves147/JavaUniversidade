package universidade.prova;

public class ProvaAV3UCB extends ProvaFinalUniversidade {

    public ProvaAV3UCB(ProvaUniversidade prova) {
        super(prova);
    }

    @Override
    public boolean habilitadoRealizarProva() {

        return true;
    }

    public void substituirMenorNota(double novaNota) {

        if (prova.n1 < prova.n2) {
            prova.n1 = novaNota;
        } else {
            prova.n2 = novaNota;
        }
        double menor = Math.min(prova.n1, prova.n2);
        double soma = prova.n1 + prova.n2 + prova.n3;
        prova.media = (soma - menor) / 2;

        System.out.println("Nova media UCB: " + prova.media);
    }
}

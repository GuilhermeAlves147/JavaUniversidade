package universidade.prova;

public class ProvaFinalFafifo extends ProvaFinalUniversidade{

    public ProvaFinalFafifo(ProvaUniversidade prova) {
        super(prova);
    }
    @Override
    public boolean habilitadoRealizarProva(){
        return !prova.aprovado();
    }
    public void adicionarAV3(double notaAV3) {

        prova.n3 = notaAV3;

        prova.media = ((prova.n1 * prova.p1) + (prova.n2 * prova.p2) + (prova.n3 * prova.p3)) / (prova.p1 + prova.p2 + prova.p3);

        System.out.println("Nova media FAFIFO: " + prova.media);
    }
}

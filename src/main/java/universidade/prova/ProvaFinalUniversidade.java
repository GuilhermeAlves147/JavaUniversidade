package universidade.prova;

public abstract class ProvaFinalUniversidade {

    protected Double notaFinal;
    protected int pesoFinal;
    protected boolean realizou;
    protected ProvaUniversidade prova;

    public ProvaFinalUniversidade(ProvaUniversidade prova) {
        this.prova = prova;
    }

    public abstract boolean habilitadoRealizarProva();
}

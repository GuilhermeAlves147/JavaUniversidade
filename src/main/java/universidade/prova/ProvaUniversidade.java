package universidade.prova;

public abstract class ProvaUniversidade {
    protected Double n1,n2,n3,media,mediamin;
    protected int p1,p2,p3;
    protected boolean feito;

    public ProvaUniversidade(Double n1, Double n2, Double n3, Double mediamin, int p1, int p2, int p3, boolean feito){
        this.n1 = n1;
        this.n2 = n2;
        this.n3 = n3;
        this.mediamin=mediamin;
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
        this.feito = feito;
    }
    public Double getMedia() {
        return media;
    }

    public abstract void calcularMedia();

    public abstract ProvaFinalUniversidade getProvaFinalUniversidade();

    public boolean aprovado() {
        return media >= mediamin;
    }
}

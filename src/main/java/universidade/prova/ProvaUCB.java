package universidade.prova;

public class ProvaUCB extends ProvaUniversidade{
    public ProvaUCB(Double n1,Double n2,Double n3,Double mediamin,int p1,int p2,int p3,boolean feito){
        super(n1, n2, n3, 7.0,1,1,1,feito);
    }

    @Override
    public void calcularMedia() {
        media = (n1+n2+n3)/3;
        System.out.println(" UCB ");
        System.out.println("media: "+media);
    }

    @Override
    public ProvaFinalUniversidade getProvaFinalUniversidade() {
        return new ProvaAV3UCB(this);
    }
}

package universidade.prova;

public class ProvaFafifo extends ProvaUniversidade{
    public ProvaFafifo(Double n1,Double n2,Double n3,Double mediamin,int p1,int p2,int p3,boolean feito){
        super(n1, n2, n3, 6.0,1,1,3,feito);
    }

    @Override
    public void calcularMedia() {
        media = ((n1*p1)+(n2*p2)+(n3*p3))/(p1+p2+p3);
        System.out.println(" FAFIFO ");
        System.out.println("Media: " + media);
    }

    @Override
    public ProvaFinalUniversidade getProvaFinalUniversidade() {
        return new ProvaFinalFafifo(this);
    }
}

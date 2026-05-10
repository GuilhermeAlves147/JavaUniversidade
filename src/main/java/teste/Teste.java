package teste;

import universidade.prova.ProvaAV3UCB;
import universidade.prova.ProvaFafifo;
import universidade.prova.ProvaFinalFafifo;
import universidade.prova.ProvaUCB;

public class Teste {
    public static void main(String[] args) {
        ProvaUCB ucb = new ProvaUCB(6.0,6.0,5.6,7.0,1,1,1,false);
        ProvaFafifo fa = new ProvaFafifo(6.0,6.0,5.6,6.0,1,1,3,false);

        ucb.calcularMedia();
        System.out.println("");

        fa.calcularMedia();
        System.out.println("");

        if(ucb.aprovado()){
            System.out.println("UCB aprovado");
        }else{
            System.out.println("UCB nao aprovado");
        }

        if(fa.aprovado()){
            System.out.println("FAFIFO aprovado");
        }else{
            System.out.println("FAFIFO nao aprovado");
        }

        ProvaAV3UCB av3 = (ProvaAV3UCB) ucb.getProvaFinalUniversidade();
        av3.substituirMenorNota(10);

        System.out.println("Media final UCB: " + ucb.getMedia());

        System.out.println("");

        if(ucb.aprovado()){
            System.out.println("UCB aprovado");
        }else{
            System.out.println("UCB nao aprovado");
        }

        ProvaFinalFafifo finalFa = (ProvaFinalFafifo) fa.getProvaFinalUniversidade();
        if(finalFa.habilitadoRealizarProva()){
            finalFa.adicionarAV3(10);
        }else{
            System.out.println("Não pode fazer a prova 3");
        }

        System.out.println("");

        if(fa.aprovado()){
            System.out.println("FAFIFO aprovado");
        }else{
            System.out.println("FAFIFO nao aprovado");
        }
    }
}
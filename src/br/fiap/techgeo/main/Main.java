package br.fiap.techgeo.main;

import br.fiap.techgeo.forma.Cilindro;
import br.fiap.techgeo.forma.Circulo;
import br.fiap.techgeo.forma.Forma;
import br.fiap.techgeo.forma.Volume;
import br.fiap.techgeo.ponto.Ponto;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
//        Ponto ponto;
//        //Cilindro
//        ponto = new Ponto(2,3);
//        Cilindro cilindro = new Cilindro(8,2, ponto);
//        System.out.println("Área = "+ cilindro.calcularArea());
//        System.out.println("Volume = "+ cilindro.calcularVolume());
//
//        //Circulo
//        ponto = new Ponto(-4,7);
//        Circulo circulo = new Circulo(10,ponto);
//        System.out.println("Área = " + circulo.calcularArea());

        ArrayList<Forma> lista = new ArrayList<>();
        lista.add(new Cilindro(2,2,new Ponto(2,2)));
        lista.add(new Circulo(3,new Ponto(0,0)));
        lista.add(new Cilindro(4,5,new Ponto(6,2)));
        lista.add(new Circulo(0.75,new Ponto(1,0)));

        //impressão dos dados
        for (Forma forma : lista){
            System.out.println(forma);
            System.out.println();
        }

        //impressão das áreas
        System.out.println("Área:");
        for (Forma forma : lista){
            System.out.println(forma.calcularArea());
        }

        //impressão do volume
        System.out.println();
        System.out.println("Volume:");
        for (Forma forma : lista){
            if (forma instanceof Volume){
                System.out.println(((Volume) forma).calcularVolume());
            }
        }


    }
}

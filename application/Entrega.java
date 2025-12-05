package application;

import entities.EntregaEntity;
import java.util.*;

public class Entrega {
    public static void main(String[] args) {
        String adress;
        String vehicle;
        String type;
        int weigth;
        int n;
        Scanner sc = new Scanner(System.in);

        System.out.println("Bem-vindo ao CarecaEntregas, quantas entregas você gostaria de instanciar?");
        n = sc.nextInt();
        sc.nextLine();

        EntregaEntity[] vect = new EntregaEntity[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Vamos lá, digite o endreço da entrega: ");
            adress = sc.nextLine();
            if (adress.length() < 10) {
                System.out.println("Digite um endereço válido, (mínimo 10 caracteres");
                adress = sc.nextLine();
            }
            System.out.println("Digite agora o tipo de objeto que vai ser entregue ");
            type = sc.nextLine();
            
            
            do {
                System.out.println("Qual o peso do(s) objeto(s): (máximo 40kgs) ");
                weigth = sc.nextInt();
            
                
            } while (weigth >= 40);

            sc.nextLine();
            System.out.println("Selecione o tipo de veículo (moto/carro)");
            vehicle = sc.nextLine();

            if (!vehicle.equals("carro") && !vehicle.equals("moto")) {
                System.out.println("Digite um veículo disponível: `moto` ou `carro`");
                vehicle = sc.nextLine();
            }

            vect[i] = new EntregaEntity(adress, vehicle, type, weigth);
            System.out.println("Entrega na fila...");
            vect[i].getDelivery();

        }
        sc.close();

    }
}

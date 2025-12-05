package application;

import java.util.*;
import entities.CardapioEntity;

public class Cardapio {
    public static void main(String[] args) {

        String restaurant;
        int itemsQtd;
        String cooking;
        int n;

        Scanner sc = new Scanner(System.in);

        System.out.println(
                "Olá, somos um serviço de design e impressão de cardápios, por favor, nos informe quantos cardápios, os nomes dos restaurantes, a quantidade de itens que cada cardápio vai conter e o tipo de culinária do restaurante:    ");
        System.out.println("Digite a quantidade de cardápios: ");

        n = sc.nextInt();
        sc.nextLine();
        CardapioEntity[] vect = new CardapioEntity[n];


        for (int i = 1; i < n; i++) {
            System.out.println("Digite o nome do restaurante:");
            restaurant = sc.nextLine();
            System.out.println("Digite a quantidade de itens:");
            itemsQtd = sc.nextInt();
            if (itemsQtd < 5) {
                System.out.println("Nós só trabalhamos com cardápios a partir de 5 itens");
                return;
            }
            sc.nextLine();
            System.out.println("Digite o tipo de culinária");
            cooking = sc.nextLine();
            vect[i] = new CardapioEntity(restaurant, itemsQtd, cooking);
            System.out.println("Cardápio enviado, " + (n - i) + " cardápios restantes");
            
        }

        for (int i = 0; i < n; i++) {
            vect[i].getInfo();
        }
        sc.close();
    }
}

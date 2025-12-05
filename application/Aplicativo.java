package application;

import entities.AplicativoEntity;
import java.util.*;

public class Aplicativo {
    public static void main(String[] args) {

        String name;
        String version;

        Scanner sc = new Scanner(System.in);

        AplicativoEntity aplicativo1 = new AplicativoEntity();
        AplicativoEntity aplicativo2 = new AplicativoEntity();
        AplicativoEntity aplicativo3 = new AplicativoEntity();
        AplicativoEntity aplicativo4 = new AplicativoEntity();
        AplicativoEntity aplicativo5 = new AplicativoEntity();

        System.out.println(
                "Olá, bem vindo ao AppHub, você deve criar 5 nomes de aplicativos para que nossa IA possa te ajudar no desenvolvimento");
        System.out.println("Nome do aplicativo 1: ");
        name = sc.nextLine();
        aplicativo1.setName(name);
        System.out.println("Versão do aplicativo 1: (Ex.: 1.0.2, 1.11.2...)");
        version = sc.nextLine();
        aplicativo1.setVersion(version);

        System.out.println("Nome do aplicativo 2: ");
        name = sc.nextLine();
        aplicativo2.setName(name);
        System.out.println("Versão do aplicativo 2: (Ex.: 1.0.2, 1.11.2...)");
        version = sc.nextLine();
        aplicativo2.setVersion(version);

        System.out.println("Nome do aplicativo 3: ");
        name = sc.nextLine();
        aplicativo3.setName(name);
        System.out.println("Versão do aplicativo 3: (Ex.: 1.0.2, 1.11.2...)");
        version = sc.nextLine();
        aplicativo3.setVersion(version);

        System.out.println("Nome do aplicativo 4: ");
        name = sc.nextLine();
        aplicativo4.setName(name);
        System.out.println("Versão do aplicativo 4: (Ex.: 1.0.2, 1.11.2...)");
        version = sc.nextLine();
        aplicativo4.setVersion(version);

        System.out.println("Nome do aplicativo 5: ");
        name = sc.nextLine();
        aplicativo5.setName(name);
        System.out.println("Versão do aplicativo 5: (Ex.: 1.0.2, 1.11.2...)");
        version = sc.nextLine();
        aplicativo5.setVersion(version);

        System.out.println("Muito bem, aí vai as suas escolhas, confira: ");
        aplicativo1.getInfo();
        aplicativo2.getInfo();
        aplicativo3.getInfo();
        aplicativo4.getInfo();
        aplicativo5.getInfo();

        sc.close();
    }
}

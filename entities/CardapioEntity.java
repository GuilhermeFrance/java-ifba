package entities;

public class CardapioEntity {
    String restaurant;
    int itemsQtd;
    String cooking;

    public CardapioEntity(String restaurant, int itemsQtd, String cooking){
        this.restaurant = restaurant;
        this.itemsQtd = itemsQtd;
        this.cooking = cooking;
    }

    public void setItemsQtd(int newQtd){
        this.itemsQtd = newQtd;
    }

    public void addOneQtd(){
        this.itemsQtd++;
    }

    public void getInfo(){
        System.out.println("--------------------------------------------------");
        System.out.println("Informações sobre o cardápio a ser impresso: ");
        System.out.println("Nome do restaurante: " + this.restaurant);
        System.out.println("Quantidade de itens aproximadamente ou exatamente: " + this.itemsQtd);
        System.out.println("Tipo de culinária para tematização do cardápio: " + this.cooking);
        System.out.println("--------------------------------------------------");
    }

}

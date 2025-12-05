package entities;


public class EntregaEntity {
    String adress;
    String type;
    String vehicle;
    int weigth;

    public EntregaEntity(){}

    public EntregaEntity(String adress, String type, String vehicle, int weigth){
        this.adress = adress;
        this.type = type;
        this.vehicle = vehicle;
        this.weigth = weigth;
    }

    public void cancelDelivery(){
        this.adress = null;
        this.type = null;
        this.vehicle = null;
        this.weigth = 0;
        System.out.println("Entrega cancelada!");
    }

    public void changeAdress(String newAdress){
        System.out.println("Digite o novo endereço ");
        this.adress = newAdress;
    }

    public void setVehicle(String newVehicle){
        System.out.println("Troca de veículo com sucesso!");
        this.vehicle = newVehicle;
    }

    public void getDelivery(){
        System.out.println("------------------------------------------");
        System.out.println("Endereço: " + this.adress);
        System.out.println("Tipo: " + this.type);
        System.out.println("Veículo: " + this.vehicle);
        System.out.println("Peso: " + this.weigth);
        System.out.println("------------------------------------------");
    }

}

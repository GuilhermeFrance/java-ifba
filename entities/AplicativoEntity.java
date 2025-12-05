package entities;

public class AplicativoEntity {
    String name;
    String version;

    public void setName(String newName){
        this.name = newName;
    }

    public void setVersion(String newVersion){
        this.version = newVersion;
    }

    public void getInfo(){
        System.out.println("App name: " + this.name);
        System.out.println("Version: " + this.version);
    }

}

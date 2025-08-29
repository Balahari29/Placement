public class ListVehicle {
    public static void main(String[] args) {
        Owner owner = new Owner("Fourwheeler", "TN7207", "Toyota Camry", 2020, "Yorichi", 99361052234L);
        owner.display();
        System.out.println();
        owner.setType("Sedan");
        owner.setNo("TN7208");
        owner.display();
    }
}
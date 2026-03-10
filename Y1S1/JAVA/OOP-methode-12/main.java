class roleFrontend {
  int id = 123;
  String name = "Kipli";
  int age = 35;
  String address = "Perum Griya Persada" + " Cikampek";
}

class roleBackend {
  int id;
  String name;
  int age;
  String address;
}

public class main {

  public static void main(String[] args) {
    roleFrontend data1 = new roleFrontend();
    roleBackend data2 = new roleBackend();
    data2.id = 221;
    data2.name = "Supri";
    data2.age = 43;
    data2.address = "Perum Griya Mutiara, Cikampek"; 

    // Fadil, you can edit herek!!

    System.out.println("\nid: " + data1.id);
    System.out.println("Nama: " + data1.name);
    System.out.println("Usia: " + data1.age + " tahun");
    System.out.println("Alamat: " + data1.address);

    System.out.println("\nid: " + data2.id);
    System.out.println("Nama: " + data2.name);
    System.out.println("Usia: " + data2.age + " tahun");
    System.out.println("Alamat: " + data2.address);
  }
}
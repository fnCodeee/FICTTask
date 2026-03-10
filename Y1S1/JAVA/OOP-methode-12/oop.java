class cars {
  String name;
  int hp;

  public cars(String name, int hp) {
    this.name = name;
    this.hp = hp;
  }
}

public class oop {
  public static void main(String[] args) {
    cars data1 = new cars("Adventador", 1200);
    cars data2 = new cars("Supra MK5", 680);
    cars data3 = new cars("GT-R Nismo", 550);
    cars data4 = new cars("GT-R R34", 580);
    cars data5 = new cars("Supra GTR", 5500);

    cars[] AllDatas= {data1, data2, data3, data4, data5};

    for (cars cars : AllDatas) {
      System.out.println("\nName: " + cars.name);
      System.out.println("HP: " + cars.hp);
    }
    System.out.println("");
  }
}

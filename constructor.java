class Constructor {
    String name;
    int age;
    String phone;

    Constructor(String n, int a, String p) {
        name = n;
        age = a;
        phone = p;
    }

    void showInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Phone: " + phone);
    }
}

public class Main {
    public static void main(String[] args) {
        Constructor c1 = new Constructor("Awal Hossain", 20, "01909897605");
        c1.showInfo();
    }
}
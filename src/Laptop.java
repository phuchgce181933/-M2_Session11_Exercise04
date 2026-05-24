public class Laptop extends Device implements Connectable, Chargeable {

    public Laptop(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println(name + " (Laptop) đang bật");
    }

    @Override
    public void turnOff() {
        System.out.println(name + " (Laptop) đang tắt");
    }

    @Override
    public void connectWifi() {
        System.out.println(name + " kết nối Wifi");
    }

    @Override
    public void charge() {
        System.out.println(name + " đang sạc pin");
    }
}
public class SmartPhone extends Device implements Connectable, Chargeable {

    public SmartPhone(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println(name + " (SmartPhone) đang bật");
    }

    @Override
    public void turnOff() {
        System.out.println(name + " (SmartPhone) đang tắt");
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
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Device[] devices = new Device[] {
                new SmartPhone(1, "iPhone"),
                new Laptop(2, "Dell XPS"),
                new Television(3, "Samsung TV")
        };

        for (Device d : devices) {
            System.out.println("==============");

            d.turnOn();

            if (d instanceof Connectable) {
                ((Connectable) d).connectWifi();
            }

            if (d instanceof Chargeable) {
                ((Chargeable) d).charge();
            }

            d.turnOff();
        }
    }
}
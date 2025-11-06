interface Button {
    void paint();
}
interface Checkbox {
    void check();
}

class LightButton implements Button {
    public void paint() { System.out.println("Light Button Created"); }
}
class LightCheckbox implements Checkbox {
    public void check() { System.out.println("Light Checkbox Selected"); }
}

class DarkButton implements Button {
    public void paint() { System.out.println("Dark Button Created"); }
}
class DarkCheckbox implements Checkbox {
    public void check() { System.out.println("Dark Checkbox Selected"); }
}

interface UIFactory {
    Button createButton();
    Checkbox createCheckbox();
}

class LightThemeFactory implements UIFactory {
    public Button createButton() { return new LightButton(); }
    public Checkbox createCheckbox() { return new LightCheckbox(); }
}

class DarkThemeFactory implements UIFactory {
    public Button createButton() { return new DarkButton(); }
    public Checkbox createCheckbox() { return new DarkCheckbox(); }
}

public class AbstractFactoryDemo {
    public static void main(String[] args) {
        String theme = "dark";
        UIFactory factory = theme.equalsIgnoreCase("light") ?
                new LightThemeFactory() : new DarkThemeFactory();

        Button btn = factory.createButton();
        Checkbox chk = factory.createCheckbox();

        btn.paint();
        chk.check();
    }
}

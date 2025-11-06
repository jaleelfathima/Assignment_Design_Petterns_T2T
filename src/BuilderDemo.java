class Computer {
    private String CPU;
    private int RAM;
    private int storage;
    private String graphicsCard;

    private Computer(Builder builder) {
        this.CPU = builder.CPU;
        this.RAM = builder.RAM;
        this.storage = builder.storage;
        this.graphicsCard = builder.graphicsCard;
    }

    public static class Builder {
        private String CPU;
        private int RAM;
        private int storage;
        private String graphicsCard;

        public Builder setCPU(String CPU) { this.CPU = CPU; return this; }
        public Builder setRAM(int RAM) { this.RAM = RAM; return this; }
        public Builder setStorage(int storage) { this.storage = storage; return this; }
        public Builder setGraphicsCard(String graphicsCard) { this.graphicsCard = graphicsCard; return this; }

        public Computer build() {
            return new Computer(this);
        }
    }

    public void showSpecs() {
        System.out.println("CPU: " + CPU + ", RAM: " + RAM + "GB, Storage: "
                + storage + "GB, GPU: " + graphicsCard);
    }
}

public class BuilderDemo {
    public static void main(String[] args) {
        Computer gamingPC = new Computer.Builder()
                .setCPU("Intel i9").setRAM(32).setStorage(2000).setGraphicsCard("RTX 4080")
                .build();

        Computer officePC = new Computer.Builder()
                .setCPU("Intel i5").setRAM(16).setStorage(512).setGraphicsCard("Integrated")
                .build();

        gamingPC.showSpecs();
        officePC.showSpecs();
    }
}

class Chain {
    Chain display() {
        System.out.println("Hello");
        return this;
    }

    public static void main(String[] args) {
        new Chain().display().display();
    }
}
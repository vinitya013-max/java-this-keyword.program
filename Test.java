class Test {
    void show(Test t) {
        System.out.println("Method called");
    }

    void call() {
        show(this);
    }

    public static void main(String[] args) {
        Test t = new Test();
        t.call();
    }
}
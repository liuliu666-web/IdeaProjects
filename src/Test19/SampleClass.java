package Test19;
class SampleClass {
    private String name;
    private int age;
    public static final String TYPE = "SAMPLE";

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private void privateMethod() {
        System.out.println("私有方法");
    }

    public static void staticMethod() {
        System.out.println("静态方法");
    }
}
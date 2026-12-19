public class HeritageDemo {
    public static void main(String[] args) {
        Animal a = new Chat();
        a.parle();
        System.out.println(new Chat() == new Chat());
        System.out.println(new Chat().toString().contains("@"));
        System.out.println(new Chat().toString());
        System.out.println(new Chat().equals(new Chat()));
    }
}
class Animal { void parle() { System.out.println("..."); } }
class Chat extends Animal {
    @Override void parle() { System.out.println("Miaou"); }
}

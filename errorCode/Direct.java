package errorCode;

public class Direct {
    public static void main(String[] args) {
    Member m = new Member();
    m.name = "佐藤";
    m.age = -30;
    System.out.println(m.name + " " + m.age);
  }
}
// エラーを消すいちばん手早い方法は public に変えること
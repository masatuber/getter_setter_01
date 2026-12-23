package getter_setter;

public class Basic {
  public static void main(String[] args) {

    Member m = new Member();
    m.setName("佐藤");
    m.setAge(30);
    
    System.out.println( m.getName() +" " + m.getAge() + "歳");
  }
}

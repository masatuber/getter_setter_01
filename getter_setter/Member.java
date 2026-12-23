package getter_setter;

public class Member {
  private String name;
  private int age;

// getterで値を返す
public String getName() {
  return name;
}

// setter で値を受け取ってフィールドに入れる
public void setName(String name) {
  this.name = name;
}

// getterで値を返す
public int getAge() {
  return age;
}

public void setAge(int age) {
  this.age = age;
}


}

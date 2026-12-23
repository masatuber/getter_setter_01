## Java getter/setterの書き方｜カプセル化とprivate

getter/setterとは、privateにしたフィールドの値を、外から読み取る（getter）・書き換える（setter）ためのpublicメソッド

フィールドを private で隠し、決まったメソッドだけを入り口にする考え方をカプセル化と呼ぶ。

booleanでの命名規則

```text
  フィールド               ゲッター              セッター
private boolean done;	    isDone()	        setDone(boolean done)

private Boolean archived;	  getArchived()	  setArchived(Boolean archived)
```

[参考にした記事](https://www.r-jc.jp/news-blog/2669/java-getter-setter%E3%81%AE%E6%9B%B8%E3%81%8D%E6%96%B9%E3%82%AB%E3%83%97%E3%82%BB%E3%83%AB%E5%8C%96%E3%81%A8private/)

### まずはコンパイルエラーを再現する（privateに直接アクセスする）

エラーなくすにはpublic に変えることですが、意図しない値も代入可能

```java
package error;

public class Member {
  String name;
  int age;
}

package error;

public class Direct {
    public static void main(String[] args) {
    Member m = new Member();
    m.name = "佐藤";
    m.age = -30;
    System.out.println(m.name + " " + m.age);
  }
}
```
フィールドがpublicだと、どのクラスのどの行からでも自由に書き換えられるため、「値がおかしい」と気づいたときに原因の行を探す範囲が広くなります。

### ゲッターセッターでのアクセスについて

```java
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

package getter_setter;

public class Basic {
  public static void main(String[] args) {

    Member m = new Member();
    m.setName("佐藤");
    m.setAge(30);
    
    System.out.println( m.getName() +" " + m.getAge() + "歳");
  }
}

```
publicフィールドと動きは同じですが、値の出入り口がメソッドになったことで、後からチェックや変換を足せるようになります

setterでつまずきやすいのが this. の付け忘れです。

setterでは必ず this.name = name; と書く、と覚えておくのが確実。

getter/setterの名前には、JavaBeansと呼ばれる慣習のルールがあります。多くのライブラリやフレームワークは、この名前を手がかりに「このクラスにはどんな項目（プロパティ）があるか」を判断します。